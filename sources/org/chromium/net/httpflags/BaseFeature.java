package org.chromium.net.httpflags;

import com.google.protobuf.w;
import com.google.protobuf.y;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.chromium.net.httpflags.BaseFeatureOverrides;
import org.chromium.net.httpflags.ResolvedFlags;

/* loaded from: classes14.dex */
public final class BaseFeature {
    public static final String FLAG_PREFIX = "ChromiumBaseFeature_";
    public static final String PARAM_DELIMITER = "_PARAM_";

    /* renamed from: org.chromium.net.httpflags.BaseFeature$1 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type;

        static {
            int[] iArr = new int[ResolvedFlags.Value.Type.values().length];
            $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type = iArr;
            try {
                iArr[ResolvedFlags.Value.Type.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type[ResolvedFlags.Value.Type.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type[ResolvedFlags.Value.Type.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type[ResolvedFlags.Value.Type.STRING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type[ResolvedFlags.Value.Type.BYTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final class ParsedFlagName {
        public String featureName;
        public String paramName;

        private ParsedFlagName() {
        }

        public /* synthetic */ ParsedFlagName(a aVar) {
            this();
        }
    }

    private BaseFeature() {
    }

    private static void applyOverride(String str, ResolvedFlags.Value value, Map<String, BaseFeatureOverrides.FeatureState.Builder> map) {
        ParsedFlagName flagName = parseFlagName(str);
        if (flagName == null) {
            return;
        }
        BaseFeatureOverrides.FeatureState.Builder builderNewBuilder = map.get(flagName.featureName);
        if (builderNewBuilder == null) {
            builderNewBuilder = BaseFeatureOverrides.FeatureState.newBuilder();
            map.put(flagName.featureName, builderNewBuilder);
        }
        String str2 = flagName.paramName;
        if (str2 == null) {
            applyStateOverride(value, builderNewBuilder);
        } else {
            applyParamOverride(str2, value, builderNewBuilder);
        }
    }

    private static void applyParamOverride(String str, ResolvedFlags.Value value, BaseFeatureOverrides.FeatureState.Builder builder) {
        w wVar;
        y bytesValue;
        ResolvedFlags.Value.Type type = value.getType();
        int i16 = AnonymousClass1.$SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type[type.ordinal()];
        if (i16 == 1) {
            String str2 = value.getBoolValue() ? "true" : "false";
            Charset charset = StandardCharsets.UTF_8;
            y yVar = y.f27328e;
            wVar = new w(str2.getBytes(charset));
        } else if (i16 == 2) {
            String string = Long.toString(value.getIntValue(), 10);
            Charset charset2 = StandardCharsets.UTF_8;
            y yVar2 = y.f27328e;
            wVar = new w(string.getBytes(charset2));
        } else if (i16 == 3) {
            String string2 = Float.toString(value.getFloatValue());
            Charset charset3 = StandardCharsets.UTF_8;
            y yVar3 = y.f27328e;
            wVar = new w(string2.getBytes(charset3));
        } else {
            if (i16 != 4) {
                if (i16 == 5) {
                    bytesValue = value.getBytesValue();
                    builder.putParams(str, bytesValue);
                } else {
                    throw new UnsupportedOperationException("Unsupported HTTP flag value type for base::Feature param `" + str + "`: " + type);
                }
            }
            String stringValue = value.getStringValue();
            Charset charset4 = StandardCharsets.UTF_8;
            y yVar4 = y.f27328e;
            wVar = new w(stringValue.getBytes(charset4));
        }
        bytesValue = wVar;
        builder.putParams(str, bytesValue);
    }

    private static void applyStateOverride(ResolvedFlags.Value value, BaseFeatureOverrides.FeatureState.Builder builder) {
        ResolvedFlags.Value.Type type = value.getType();
        if (type == ResolvedFlags.Value.Type.BOOL) {
            builder.setEnabled(value.getBoolValue());
            return;
        }
        throw new IllegalArgumentException("HTTP flag has type " + type + ", but only boolean flags are supported as base::Feature overrides");
    }

    public static BaseFeatureOverrides getOverrides(ResolvedFlags resolvedFlags) {
        HashMap map = new HashMap();
        for (Map.Entry<String, ResolvedFlags.Value> entry : resolvedFlags.flags().entrySet()) {
            try {
                applyOverride(entry.getKey(), entry.getValue(), map);
            } catch (RuntimeException e16) {
                throw new IllegalArgumentException("Could not parse HTTP flag `" + entry.getKey() + "` as a base::Feature override", e16);
            }
        }
        BaseFeatureOverrides.Builder builderNewBuilder = BaseFeatureOverrides.newBuilder();
        for (Map.Entry entry2 : map.entrySet()) {
            builderNewBuilder.putFeatureStates((String) entry2.getKey(), (BaseFeatureOverrides.FeatureState) ((BaseFeatureOverrides.FeatureState.Builder) entry2.getValue()).build());
        }
        return (BaseFeatureOverrides) builderNewBuilder.build();
    }

    private static ParsedFlagName parseFlagName(String str) {
        if (!str.startsWith(FLAG_PREFIX)) {
            return null;
        }
        String strSubstring = str.substring(20);
        ParsedFlagName parsedFlagName = new ParsedFlagName();
        int iIndexOf = strSubstring.indexOf(PARAM_DELIMITER);
        if (iIndexOf < 0) {
            parsedFlagName.featureName = strSubstring;
        } else {
            parsedFlagName.featureName = strSubstring.substring(0, iIndexOf);
            parsedFlagName.paramName = strSubstring.substring(iIndexOf + 7);
        }
        return parsedFlagName;
    }
}
