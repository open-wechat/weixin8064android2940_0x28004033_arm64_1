package com.google.android.gms.common.server;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DeviceProperties;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class BaseApi {

    public static abstract class BaseApiaryOptions<DerivedClassType extends BaseApiaryOptions<DerivedClassType>> {
        private String zzvv;
        private final ArrayList<String> zzvt = new ArrayList<>();
        private final HashMap<String, String> zzvu = new HashMap<>();
        private final BaseApiaryOptions<DerivedClassType>.Collector zzvw = new Collector();

        public final class Collector {
            private boolean zzvx;
            private boolean zzvy;
            private int zzvz;
            private StringBuilder zzwa = new StringBuilder();

            public Collector() {
            }

            private final void append(String str) {
                StringBuilder sb6;
                String str2;
                if (!this.zzvx) {
                    if (this.zzvy) {
                        this.zzvy = false;
                        sb6 = this.zzwa;
                        str2 = "/";
                    }
                    this.zzwa.append(str);
                }
                this.zzvx = false;
                sb6 = this.zzwa;
                str2 = ",";
                sb6.append(str2);
                this.zzwa.append(str);
            }

            public final void addPiece(String str) {
                append(str);
                this.zzvy = true;
            }

            public final void beginSubCollection(String str) {
                append(str);
                this.zzwa.append("(");
                this.zzvz++;
            }

            public final void endSubCollection() {
                this.zzwa.append(")");
                int i16 = this.zzvz - 1;
                this.zzvz = i16;
                if (i16 != 0) {
                    this.zzvx = true;
                    return;
                }
                BaseApiaryOptions.this.addField(this.zzwa.toString());
                this.zzwa.setLength(0);
                this.zzvx = false;
                this.zzvy = false;
            }

            public final void finishPiece(String str) {
                append(str);
                if (this.zzvz != 0) {
                    this.zzvx = true;
                } else {
                    BaseApiaryOptions.this.addField(this.zzwa.toString());
                    this.zzwa.setLength(0);
                }
            }
        }

        private static String zzcy() {
            return String.valueOf(!DeviceProperties.isUserBuild());
        }

        public final DerivedClassType addField(String str) {
            this.zzvt.add(str);
            return this;
        }

        @Deprecated
        public final String appendParametersToUrl(String str) {
            String strAppend = BaseApi.append(str, "prettyPrint", zzcy());
            if (this.zzvv != null) {
                strAppend = BaseApi.append(strAppend, "trace", getTrace());
            }
            return !this.zzvt.isEmpty() ? BaseApi.append(strAppend, "fields", TextUtils.join(",", getFields().toArray())) : strAppend;
        }

        public final DerivedClassType buildFrom(BaseApiaryOptions<?> baseApiaryOptions) {
            String str = baseApiaryOptions.zzvv;
            if (str != null) {
                this.zzvv = str;
            }
            if (!baseApiaryOptions.zzvt.isEmpty()) {
                this.zzvt.clear();
                this.zzvt.addAll(baseApiaryOptions.zzvt);
            }
            return this;
        }

        public final BaseApiaryOptions<DerivedClassType>.Collector getCollector() {
            return this.zzvw;
        }

        public final List<String> getFields() {
            return this.zzvt;
        }

        public final Map<String, String> getHeaders() {
            return this.zzvu;
        }

        public final String getTrace() {
            return this.zzvv;
        }

        public final DerivedClassType setEtag(String str) {
            return (DerivedClassType) setHeader("ETag", str);
        }

        public final DerivedClassType setHeader(String str, String str2) {
            this.zzvu.put(str, str2);
            return this;
        }

        public final DerivedClassType setTraceByLdap(String str) {
            String strValueOf = String.valueOf(str);
            this.zzvv = strValueOf.length() != 0 ? "email:".concat(strValueOf) : new String("email:");
            return this;
        }

        public final DerivedClassType setTraceByToken(String str) {
            String strValueOf = String.valueOf(str);
            this.zzvv = strValueOf.length() != 0 ? "token:".concat(strValueOf) : new String("token:");
            return this;
        }

        public void appendParametersToUrl(StringBuilder sb6) {
            BaseApi.append(sb6, "prettyPrint", zzcy());
            if (this.zzvv != null) {
                BaseApi.append(sb6, "trace", getTrace());
            }
            if (this.zzvt.isEmpty()) {
                return;
            }
            BaseApi.append(sb6, "fields", TextUtils.join(",", getFields().toArray()));
        }
    }

    public static class FieldCollection<Parent> {
        private final BaseApiaryOptions<?>.Collector zzvw;
        private final Parent zzwc;

        public FieldCollection(Parent parent, BaseApiaryOptions<?>.Collector collector) {
            this.zzwc = parent == null ? (Parent) this : parent;
            this.zzvw = collector;
        }

        public BaseApiaryOptions<?>.Collector getCollector() {
            return this.zzvw;
        }

        public Parent getParent() {
            return this.zzwc;
        }
    }

    @Deprecated
    public static String append(String str, String str2, String str3) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(str.indexOf("?") != -1 ? '&' : '?');
        sb6.append(str2);
        sb6.append('=');
        sb6.append(str3);
        return sb6.toString();
    }

    public static String enc(String str) {
        Preconditions.checkNotNull(str, "Encoding a null parameter!");
        return Uri.encode(str);
    }

    public static void append(StringBuilder sb6, String str, String str2) {
        sb6.append(sb6.indexOf("?") != -1 ? '&' : '?');
        sb6.append(str);
        sb6.append('=');
        sb6.append(str2);
    }

    public static List<String> enc(List<String> list) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i16 = 0; i16 < size; i16++) {
            arrayList.add(enc(list.get(i16)));
        }
        return arrayList;
    }
}
