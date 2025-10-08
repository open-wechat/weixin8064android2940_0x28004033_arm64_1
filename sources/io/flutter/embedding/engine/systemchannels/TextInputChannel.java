package io.flutter.embedding.engine.systemchannels;

import android.os.Bundle;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import io.flutter.Log;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.plugin.common.JSONMethodCodec;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.editing.TextEditingDelta;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class TextInputChannel {
    private static final String TAG = "TextInputChannel";
    public final MethodChannel channel;
    final MethodChannel.MethodCallHandler parsingMethodHandler;
    private TextInputMethodHandler textInputMethodHandler;

    /* renamed from: io.flutter.embedding.engine.systemchannels.TextInputChannel$1 */
    public class AnonymousClass1 implements MethodChannel.MethodCallHandler {
        public AnonymousClass1() {
        }

        @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
        public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
            Object obj;
            int i16;
            Bundle bundle;
            if (TextInputChannel.this.textInputMethodHandler == null) {
            }
            String str = methodCall.method;
            obj = methodCall.arguments;
            Log.v(TextInputChannel.TAG, "Received '" + str + "' message.");
            str.getClass();
            switch (str) {
                case "TextInput.setPlatformViewClient":
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        TextInputChannel.this.textInputMethodHandler.setPlatformViewClient(jSONObject.getInt("platformViewId"), jSONObject.optBoolean("usesVirtualDisplay", false));
                        result.success(null);
                        break;
                    } catch (JSONException e16) {
                        result.error("error", e16.getMessage(), null);
                        return;
                    }
                case "TextInput.setEditingState":
                    try {
                        TextInputChannel.this.textInputMethodHandler.setEditingState(TextEditState.fromJson((JSONObject) obj));
                        result.success(null);
                        break;
                    } catch (JSONException e17) {
                        result.error("error", e17.getMessage(), null);
                        return;
                    }
                case "TextInput.setTextSelectionState":
                    try {
                        TextInputChannel.this.textInputMethodHandler.setTextSelectionState(TextEditState.formJsonOnlySelection((JSONObject) obj));
                        result.success(null);
                        break;
                    } catch (JSONException e18) {
                        result.error("error", e18.getMessage(), null);
                        return;
                    }
                case "TextInput.setClient":
                    try {
                        JSONArray jSONArray = (JSONArray) obj;
                        TextInputChannel.this.textInputMethodHandler.setClient(jSONArray.getInt(0), Configuration.fromJson(jSONArray.getJSONObject(1)));
                        result.success(null);
                        break;
                    } catch (NoSuchFieldException | JSONException e19) {
                        result.error("error", e19.getMessage(), null);
                        return;
                    }
                case "TextInput.hide":
                    TextInputChannel.this.textInputMethodHandler.hide();
                    result.success(null);
                    break;
                case "TextInput.show":
                    TextInputChannel.this.textInputMethodHandler.show();
                    result.success(null);
                    break;
                case "TextInput.sendAppPrivateCommand":
                    try {
                        JSONObject jSONObject2 = (JSONObject) obj;
                        String string = jSONObject2.getString("action");
                        String string2 = jSONObject2.getString("data");
                        if (string2 == null || string2.isEmpty()) {
                            bundle = null;
                        } else {
                            bundle = new Bundle();
                            bundle.putString("data", string2);
                        }
                        TextInputChannel.this.textInputMethodHandler.sendAppPrivateCommand(string, bundle);
                        result.success(null);
                        break;
                    } catch (JSONException e26) {
                        result.error("error", e26.getMessage(), null);
                        return;
                    }
                    break;
                case "TextInput.setEditableSizeAndTransform":
                    try {
                        JSONObject jSONObject3 = (JSONObject) obj;
                        double d16 = jSONObject3.getDouble("width");
                        double d17 = jSONObject3.getDouble("height");
                        JSONArray jSONArray2 = jSONObject3.getJSONArray("transform");
                        double[] dArr = new double[16];
                        for (i16 = 0; i16 < 16; i16++) {
                            dArr[i16] = jSONArray2.getDouble(i16);
                        }
                        TextInputChannel.this.textInputMethodHandler.setEditableSizeAndTransform(d16, d17, dArr);
                        result.success(null);
                        break;
                    } catch (JSONException e27) {
                        result.error("error", e27.getMessage(), null);
                        return;
                    }
                case "TextInput.finishAutofillContext":
                    TextInputChannel.this.textInputMethodHandler.finishAutofillContext(((Boolean) obj).booleanValue());
                    result.success(null);
                    break;
                case "TextInput.clearClient":
                    TextInputChannel.this.textInputMethodHandler.clearClient();
                    result.success(null);
                    break;
                case "TextInput.requestAutofill":
                    TextInputChannel.this.textInputMethodHandler.requestAutofill();
                    result.success(null);
                    break;
                default:
                    result.notImplemented();
                    break;
            }
        }
    }

    public static class Configuration {
        public final String actionLabel;
        public final boolean autocorrect;
        public final Autofill autofill;
        public final String[] contentCommitMimeTypes;
        public final boolean enableDeltaModel;
        public final boolean enableIMEPersonalizedLearning;
        public final boolean enableSuggestions;
        public final Configuration[] fields;
        public final Integer inputAction;
        public final InputType inputType;
        public final boolean obscureText;
        public final TextCapitalization textCapitalization;
        public final WxInputConfiguration wxInputConfiguration;

        public static class Autofill {
            public final TextEditState editState;
            public final String hintText;
            public final String[] hints;
            public final String uniqueIdentifier;

            public Autofill(String str, String[] strArr, String str2, TextEditState textEditState) {
                this.uniqueIdentifier = str;
                this.hints = strArr;
                this.hintText = str2;
                this.editState = textEditState;
            }

            public static Autofill fromJson(JSONObject jSONObject) throws JSONException {
                String string = jSONObject.getString("uniqueIdentifier");
                JSONArray jSONArray = jSONObject.getJSONArray("hints");
                String string2 = jSONObject.isNull("hintText") ? null : jSONObject.getString("hintText");
                JSONObject jSONObject2 = jSONObject.getJSONObject("editingValue");
                String[] strArr = new String[jSONArray.length()];
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    strArr[i16] = translateAutofillHint(jSONArray.getString(i16));
                }
                return new Autofill(string, strArr, string2, TextEditState.fromJson(jSONObject2));
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:219:0x002f  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String translateAutofillHint(java.lang.String r17) {
                /*
                    Method dump skipped, instructions count: 806
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.systemchannels.TextInputChannel.Configuration.Autofill.translateAutofillHint(java.lang.String):java.lang.String");
            }
        }

        public Configuration(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, TextCapitalization textCapitalization, InputType inputType, Integer num, String str, Autofill autofill, String[] strArr, WxInputConfiguration wxInputConfiguration, Configuration[] configurationArr) {
            this.obscureText = z16;
            this.autocorrect = z17;
            this.enableSuggestions = z18;
            this.enableIMEPersonalizedLearning = z19;
            this.enableDeltaModel = z26;
            this.textCapitalization = textCapitalization;
            this.inputType = inputType;
            this.inputAction = num;
            this.actionLabel = str;
            this.autofill = autofill;
            this.contentCommitMimeTypes = strArr;
            this.wxInputConfiguration = wxInputConfiguration;
            this.fields = configurationArr;
        }

        public static Configuration fromJson(JSONObject jSONObject) throws JSONException {
            Configuration[] configurationArr;
            String string = jSONObject.getString("inputAction");
            if (string == null) {
                throw new JSONException("Configuration JSON missing 'inputAction' property.");
            }
            if (jSONObject.isNull("fields")) {
                configurationArr = null;
            } else {
                JSONArray jSONArray = jSONObject.getJSONArray("fields");
                int length = jSONArray.length();
                Configuration[] configurationArr2 = new Configuration[length];
                for (int i16 = 0; i16 < length; i16++) {
                    configurationArr2[i16] = fromJson(jSONArray.getJSONObject(i16));
                }
                configurationArr = configurationArr2;
            }
            Integer numInputActionFromTextInputAction = inputActionFromTextInputAction(string);
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray2 = jSONObject.isNull("contentCommitMimeTypes") ? null : jSONObject.getJSONArray("contentCommitMimeTypes");
            if (jSONArray2 != null) {
                for (int i17 = 0; i17 < jSONArray2.length(); i17++) {
                    arrayList.add(jSONArray2.optString(i17));
                }
            }
            Log.e(TextInputChannel.TAG, "Received '" + jSONObject.getJSONObject("wxInputConfiguration").toString() + "' message.");
            return new Configuration(jSONObject.optBoolean("obscureText"), jSONObject.optBoolean("autocorrect", true), jSONObject.optBoolean("enableSuggestions"), jSONObject.optBoolean("enableIMEPersonalizedLearning"), jSONObject.optBoolean("enableDeltaModel"), TextCapitalization.fromValue(jSONObject.getString("textCapitalization")), InputType.fromJson(jSONObject.getJSONObject("inputType")), numInputActionFromTextInputAction, jSONObject.isNull("actionLabel") ? null : jSONObject.getString("actionLabel"), jSONObject.isNull("autofill") ? null : Autofill.fromJson(jSONObject.getJSONObject("autofill")), (String[]) arrayList.toArray(new String[arrayList.size()]), jSONObject.isNull("wxInputConfiguration") ? null : WxInputConfiguration.fromJson(jSONObject.getJSONObject("wxInputConfiguration")), configurationArr);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:61:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.Integer inputActionFromTextInputAction(java.lang.String r12) {
            /*
                r12.getClass()
                int r0 = r12.hashCode()
                r1 = 7
                r2 = 6
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 1
                java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
                r9 = 0
                java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
                r11 = -1
                switch(r0) {
                    case -810971940: goto L76;
                    case -737377923: goto L6d;
                    case -737089298: goto L62;
                    case -737080013: goto L57;
                    case -736940669: goto L4c;
                    case 469250275: goto L41;
                    case 1241689507: goto L36;
                    case 1539450297: goto L2b;
                    case 2110497650: goto L1e;
                    default: goto L1b;
                }
            L1b:
                r7 = r11
                goto L80
            L1e:
                java.lang.String r0 = "TextInputAction.previous"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L27
                goto L1b
            L27:
                r7 = 8
                goto L80
            L2b:
                java.lang.String r0 = "TextInputAction.newline"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L34
                goto L1b
            L34:
                r7 = r1
                goto L80
            L36:
                java.lang.String r0 = "TextInputAction.go"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L3f
                goto L1b
            L3f:
                r7 = r2
                goto L80
            L41:
                java.lang.String r0 = "TextInputAction.search"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L4a
                goto L1b
            L4a:
                r7 = r3
                goto L80
            L4c:
                java.lang.String r0 = "TextInputAction.send"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L55
                goto L1b
            L55:
                r7 = r4
                goto L80
            L57:
                java.lang.String r0 = "TextInputAction.none"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L60
                goto L1b
            L60:
                r7 = r5
                goto L80
            L62:
                java.lang.String r0 = "TextInputAction.next"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L6b
                goto L1b
            L6b:
                r7 = r6
                goto L80
            L6d:
                java.lang.String r0 = "TextInputAction.done"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L80
                goto L1b
            L76:
                java.lang.String r0 = "TextInputAction.unspecified"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L7f
                goto L1b
            L7f:
                r7 = r9
            L80:
                switch(r7) {
                    case 0: goto La4;
                    case 1: goto L9f;
                    case 2: goto L9a;
                    case 3: goto L99;
                    case 4: goto L94;
                    case 5: goto L8f;
                    case 6: goto L8a;
                    case 7: goto L89;
                    case 8: goto L84;
                    default: goto L83;
                }
            L83:
                return r10
            L84:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
                return r12
            L89:
                return r8
            L8a:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r6)
                return r12
            L8f:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r5)
                return r12
            L94:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
                return r12
            L99:
                return r8
            L9a:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
                return r12
            L9f:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
                return r12
            La4:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.systemchannels.TextInputChannel.Configuration.inputActionFromTextInputAction(java.lang.String):java.lang.Integer");
        }
    }

    public static class InputType {
        public final boolean isDecimal;
        public final boolean isSigned;
        public final TextInputType type;

        public InputType(TextInputType textInputType, boolean z16, boolean z17) {
            this.type = textInputType;
            this.isSigned = z16;
            this.isDecimal = z17;
        }

        public static InputType fromJson(JSONObject jSONObject) {
            return new InputType(TextInputType.fromValue(jSONObject.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)), jSONObject.optBoolean("signed", false), jSONObject.optBoolean("decimal", false));
        }
    }

    public enum TextCapitalization {
        CHARACTERS("TextCapitalization.characters"),
        WORDS("TextCapitalization.words"),
        SENTENCES("TextCapitalization.sentences"),
        NONE("TextCapitalization.none");

        private final String encodedName;

        TextCapitalization(String str) {
            this.encodedName = str;
        }

        public static TextCapitalization fromValue(String str) throws NoSuchFieldException {
            for (TextCapitalization textCapitalization : values()) {
                if (textCapitalization.encodedName.equals(str)) {
                    return textCapitalization;
                }
            }
            throw new NoSuchFieldException("No such TextCapitalization: " + str);
        }
    }

    public static class TextEditState {
        public final int composingEnd;
        public final int composingStart;
        public final int selectionEnd;
        public final int selectionStart;
        public final String text;

        public TextEditState(String str, int i16, int i17, int i18, int i19) {
            if (!(i16 == -1 && i17 == -1) && (i16 < 0 || i17 < 0)) {
                throw new IndexOutOfBoundsException("invalid selection: (" + String.valueOf(i16) + ", " + String.valueOf(i17) + ")");
            }
            if (!(i18 == -1 && i19 == -1) && (i18 < 0 || i18 > i19)) {
                throw new IndexOutOfBoundsException("invalid composing range: (" + String.valueOf(i18) + ", " + String.valueOf(i19) + ")");
            }
            if (i19 > str.length()) {
                throw new IndexOutOfBoundsException("invalid composing start: " + String.valueOf(i18));
            }
            if (i16 > str.length()) {
                throw new IndexOutOfBoundsException("invalid selection start: " + String.valueOf(i16));
            }
            if (i17 > str.length()) {
                throw new IndexOutOfBoundsException("invalid selection end: " + String.valueOf(i17));
            }
            this.text = str;
            this.selectionStart = i16;
            this.selectionEnd = i17;
            this.composingStart = i18;
            this.composingEnd = i19;
        }

        public static Map<String, Integer> formJsonOnlySelection(JSONObject jSONObject) {
            HashMap map = new HashMap();
            int iOptInt = jSONObject.optInt("selectionBase", 0);
            int iOptInt2 = jSONObject.optInt("selectionExtent", 0);
            map.put("selectionBase", Integer.valueOf(iOptInt));
            map.put("selectionExtent", Integer.valueOf(iOptInt2));
            Log.d(TextInputChannel.TAG, "formJsonOnlySelection selectionBase: " + iOptInt + ", selectionExtent: " + iOptInt2);
            return map;
        }

        public static TextEditState fromJson(JSONObject jSONObject) {
            return new TextEditState(jSONObject.getString(MimeTypes.BASE_TYPE_TEXT), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
        }

        public boolean hasComposing() {
            int i16 = this.composingStart;
            return i16 >= 0 && this.composingEnd > i16;
        }

        public boolean hasSelection() {
            return this.selectionStart >= 0;
        }
    }

    public interface TextInputMethodHandler {
        void clearClient();

        void finishAutofillContext(boolean z16);

        void hide();

        void requestAutofill();

        void sendAppPrivateCommand(String str, Bundle bundle);

        void setClient(int i16, Configuration configuration);

        void setEditableSizeAndTransform(double d16, double d17, double[] dArr);

        void setEditingState(TextEditState textEditState);

        void setPlatformViewClient(int i16, boolean z16);

        void setTextSelectionState(Map<String, Integer> map);

        void show();
    }

    public enum TextInputType {
        TEXT("TextInputType.text"),
        DATETIME("TextInputType.datetime"),
        NAME("TextInputType.name"),
        POSTAL_ADDRESS("TextInputType.address"),
        NUMBER("TextInputType.number"),
        PHONE("TextInputType.phone"),
        MULTILINE("TextInputType.multiline"),
        EMAIL_ADDRESS("TextInputType.emailAddress"),
        URL("TextInputType.url"),
        VISIBLE_PASSWORD("TextInputType.visiblePassword"),
        NONE("TextInputType.none");

        private final String encodedName;

        TextInputType(String str) {
            this.encodedName = str;
        }

        public static TextInputType fromValue(String str) throws NoSuchFieldException {
            for (TextInputType textInputType : values()) {
                if (textInputType.encodedName.equals(str)) {
                    return textInputType;
                }
            }
            throw new NoSuchFieldException("No such TextInputType: " + str);
        }
    }

    public static class WxInputConfiguration {
        public final boolean adjustPosition;
        public final boolean confirmHold;
        public final int cursorSpacing;
        public final int dartWidgetId;
        public final String elementTag;
        public final int inputId;
        public final String keyboardData;
        public final WxKeyboardType keyboardType;
        public final boolean showConfirmBar;
        public final boolean showKeyBoardCoverView;
        public final boolean usePasswordMode;

        public WxInputConfiguration(int i16, int i17, String str, WxKeyboardType wxKeyboardType, int i18, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, String str2) {
            this.inputId = i16;
            this.dartWidgetId = i17;
            this.elementTag = str;
            this.keyboardType = wxKeyboardType;
            this.cursorSpacing = i18;
            this.showConfirmBar = z16;
            this.usePasswordMode = z17;
            this.showKeyBoardCoverView = z18;
            this.confirmHold = z19;
            this.adjustPosition = z26;
            this.keyboardData = str2;
        }

        public static WxInputConfiguration fromJson(JSONObject jSONObject) {
            return new WxInputConfiguration(jSONObject.getInt("inputId"), jSONObject.getInt("dartWidgetId"), jSONObject.getString("elementTag"), WxKeyboardType.fromValue(jSONObject.getString("keyboardType")), jSONObject.getInt("cursorSpacing"), jSONObject.optBoolean("showConfirmBar", false), jSONObject.optBoolean("usePasswordMode", false), jSONObject.optBoolean("showKeyBoardCoverView", false), jSONObject.optBoolean("confirmHold", false), jSONObject.optBoolean("adjustPosition", true), jSONObject.optString("keyboardData"));
        }
    }

    public enum WxKeyboardType {
        TEXT("WxKeyboardType.Text"),
        NUMBER("WxKeyboardType.Number"),
        DIGIT("WxKeyboardType.Digit"),
        IDCARD("WxKeyboardType.IDCard"),
        SAFEPASSWORD("WxKeyboardType.SafePassword"),
        CUSTOM("WxKeyboardType.Custom");

        private final String encodedName;

        WxKeyboardType(String str) {
            this.encodedName = str;
        }

        public static WxKeyboardType fromValue(String str) throws NoSuchFieldException {
            for (WxKeyboardType wxKeyboardType : values()) {
                if (wxKeyboardType.encodedName.equals(str)) {
                    return wxKeyboardType;
                }
            }
            throw new NoSuchFieldException("No such WxKeyboardType: " + str);
        }
    }

    public TextInputChannel(DartExecutor dartExecutor) {
        AnonymousClass1 anonymousClass1 = new MethodChannel.MethodCallHandler() { // from class: io.flutter.embedding.engine.systemchannels.TextInputChannel.1
            public AnonymousClass1() {
            }

            @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
            public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
                Object obj;
                int i16;
                Bundle bundle;
                if (TextInputChannel.this.textInputMethodHandler == null) {
                }
                String str = methodCall.method;
                obj = methodCall.arguments;
                Log.v(TextInputChannel.TAG, "Received '" + str + "' message.");
                str.getClass();
                switch (str) {
                    case "TextInput.setPlatformViewClient":
                        try {
                            JSONObject jSONObject = (JSONObject) obj;
                            TextInputChannel.this.textInputMethodHandler.setPlatformViewClient(jSONObject.getInt("platformViewId"), jSONObject.optBoolean("usesVirtualDisplay", false));
                            result.success(null);
                            break;
                        } catch (JSONException e16) {
                            result.error("error", e16.getMessage(), null);
                            return;
                        }
                    case "TextInput.setEditingState":
                        try {
                            TextInputChannel.this.textInputMethodHandler.setEditingState(TextEditState.fromJson((JSONObject) obj));
                            result.success(null);
                            break;
                        } catch (JSONException e17) {
                            result.error("error", e17.getMessage(), null);
                            return;
                        }
                    case "TextInput.setTextSelectionState":
                        try {
                            TextInputChannel.this.textInputMethodHandler.setTextSelectionState(TextEditState.formJsonOnlySelection((JSONObject) obj));
                            result.success(null);
                            break;
                        } catch (JSONException e18) {
                            result.error("error", e18.getMessage(), null);
                            return;
                        }
                    case "TextInput.setClient":
                        try {
                            JSONArray jSONArray = (JSONArray) obj;
                            TextInputChannel.this.textInputMethodHandler.setClient(jSONArray.getInt(0), Configuration.fromJson(jSONArray.getJSONObject(1)));
                            result.success(null);
                            break;
                        } catch (NoSuchFieldException | JSONException e19) {
                            result.error("error", e19.getMessage(), null);
                            return;
                        }
                    case "TextInput.hide":
                        TextInputChannel.this.textInputMethodHandler.hide();
                        result.success(null);
                        break;
                    case "TextInput.show":
                        TextInputChannel.this.textInputMethodHandler.show();
                        result.success(null);
                        break;
                    case "TextInput.sendAppPrivateCommand":
                        try {
                            JSONObject jSONObject2 = (JSONObject) obj;
                            String string = jSONObject2.getString("action");
                            String string2 = jSONObject2.getString("data");
                            if (string2 == null || string2.isEmpty()) {
                                bundle = null;
                            } else {
                                bundle = new Bundle();
                                bundle.putString("data", string2);
                            }
                            TextInputChannel.this.textInputMethodHandler.sendAppPrivateCommand(string, bundle);
                            result.success(null);
                            break;
                        } catch (JSONException e26) {
                            result.error("error", e26.getMessage(), null);
                            return;
                        }
                        break;
                    case "TextInput.setEditableSizeAndTransform":
                        try {
                            JSONObject jSONObject3 = (JSONObject) obj;
                            double d16 = jSONObject3.getDouble("width");
                            double d17 = jSONObject3.getDouble("height");
                            JSONArray jSONArray2 = jSONObject3.getJSONArray("transform");
                            double[] dArr = new double[16];
                            for (i16 = 0; i16 < 16; i16++) {
                                dArr[i16] = jSONArray2.getDouble(i16);
                            }
                            TextInputChannel.this.textInputMethodHandler.setEditableSizeAndTransform(d16, d17, dArr);
                            result.success(null);
                            break;
                        } catch (JSONException e27) {
                            result.error("error", e27.getMessage(), null);
                            return;
                        }
                    case "TextInput.finishAutofillContext":
                        TextInputChannel.this.textInputMethodHandler.finishAutofillContext(((Boolean) obj).booleanValue());
                        result.success(null);
                        break;
                    case "TextInput.clearClient":
                        TextInputChannel.this.textInputMethodHandler.clearClient();
                        result.success(null);
                        break;
                    case "TextInput.requestAutofill":
                        TextInputChannel.this.textInputMethodHandler.requestAutofill();
                        result.success(null);
                        break;
                    default:
                        result.notImplemented();
                        break;
                }
            }
        };
        this.parsingMethodHandler = anonymousClass1;
        MethodChannel methodChannel = new MethodChannel(dartExecutor, "flutter/textinput", JSONMethodCodec.INSTANCE);
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(anonymousClass1);
    }

    private static HashMap<Object, Object> createEditingDeltaJSON(ArrayList<TextEditingDelta> arrayList) {
        HashMap<Object, Object> map = new HashMap<>();
        JSONArray jSONArray = new JSONArray();
        Iterator<TextEditingDelta> it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().toJSON());
        }
        map.put("deltas", jSONArray);
        return map;
    }

    private static HashMap<Object, Object> createEditingStateJSON(String str, int i16, int i17, int i18, int i19) {
        HashMap<Object, Object> map = new HashMap<>();
        map.put(MimeTypes.BASE_TYPE_TEXT, str);
        map.put("selectionBase", Integer.valueOf(i16));
        map.put("selectionExtent", Integer.valueOf(i17));
        map.put("composingBase", Integer.valueOf(i18));
        map.put("composingExtent", Integer.valueOf(i19));
        return map;
    }

    public void commitContent(int i16, Map<String, Object> map) {
        Log.v(TAG, "Sending 'commitContent' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i16), "TextInputAction.commitContent", map));
    }

    public void done(int i16) {
        Log.v(TAG, "Sending 'done' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i16), "TextInputAction.done"));
    }

    public void go(int i16) {
        Log.v(TAG, "Sending 'go' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i16), "TextInputAction.go"));
    }

    public void newline(int i16) {
        Log.v(TAG, "Sending 'newline' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i16), "TextInputAction.newline"));
    }

    public void next(int i16) {
        Log.v(TAG, "Sending 'next' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i16), "TextInputAction.next"));
    }

    public void performPrivateCommand(int i16, String str, Bundle bundle) {
        HashMap map = new HashMap();
        map.put("action", str);
        if (bundle != null) {
            HashMap map2 = new HashMap();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj instanceof byte[]) {
                    map2.put(str2, bundle.getByteArray(str2));
                } else if (obj instanceof Byte) {
                    map2.put(str2, Byte.valueOf(bundle.getByte(str2)));
                } else if (obj instanceof char[]) {
                    map2.put(str2, bundle.getCharArray(str2));
                } else if (obj instanceof Character) {
                    map2.put(str2, Character.valueOf(bundle.getChar(str2)));
                } else if (obj instanceof CharSequence[]) {
                    map2.put(str2, bundle.getCharSequenceArray(str2));
                } else if (obj instanceof CharSequence) {
                    map2.put(str2, bundle.getCharSequence(str2));
                } else if (obj instanceof float[]) {
                    map2.put(str2, bundle.getFloatArray(str2));
                } else if (obj instanceof Float) {
                    map2.put(str2, Float.valueOf(bundle.getFloat(str2)));
                }
            }
            map.put("data", map2);
        }
        this.channel.invokeMethod("TextInputClient.performPrivateCommand", Arrays.asList(Integer.valueOf(i16), map));
    }

    public void previous(int i16) {
        Log.v(TAG, "Sending 'previous' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i16), "TextInputAction.previous"));
    }

    public void requestExistingInputState() {
        this.channel.invokeMethod("TextInputClient.requestExistingInputState", null);
    }

    public void search(int i16) {
        Log.v(TAG, "Sending 'search' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i16), "TextInputAction.search"));
    }

    public void send(int i16) {
        Log.v(TAG, "Sending 'send' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i16), "TextInputAction.send"));
    }

    public void setTextInputMethodHandler(TextInputMethodHandler textInputMethodHandler) {
        this.textInputMethodHandler = textInputMethodHandler;
    }

    public void unspecifiedAction(int i16) {
        Log.v(TAG, "Sending 'unspecified' message.");
        this.channel.invokeMethod("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i16), "TextInputAction.unspecified"));
    }

    public void updateEditingState(int i16, String str, int i17, int i18, int i19, int i26) {
        Log.v(TAG, "Sending message to update editing state: \nText: " + str + "\nSelection start: " + i17 + "\nSelection end: " + i18 + "\nComposing start: " + i19 + "\nComposing end: " + i26);
        this.channel.invokeMethod("TextInputClient.updateEditingState", Arrays.asList(Integer.valueOf(i16), createEditingStateJSON(str, i17, i18, i19, i26)));
    }

    public void updateEditingStateWithDeltas(int i16, ArrayList<TextEditingDelta> arrayList) {
        Log.v(TAG, "Sending message to update editing state with deltas: \nNumber of deltas: " + arrayList.size());
        this.channel.invokeMethod("TextInputClient.updateEditingStateWithDeltas", Arrays.asList(Integer.valueOf(i16), createEditingDeltaJSON(arrayList)));
    }

    public void updateEditingStateWithTag(int i16, HashMap<String, TextEditState> map) {
        Log.v(TAG, "Sending message to update editing state for " + String.valueOf(map.size()) + " field(s).");
        HashMap map2 = new HashMap();
        for (Map.Entry<String, TextEditState> entry : map.entrySet()) {
            TextEditState value = entry.getValue();
            map2.put(entry.getKey(), createEditingStateJSON(value.text, value.selectionStart, value.selectionEnd, -1, -1));
        }
        this.channel.invokeMethod("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i16), map2));
    }
}
