package io.flutter.plugin.editing;

import io.flutter.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class TextEditingDelta {
    private static final String TAG = "TextEditingDelta";
    private int deltaEnd;
    private int deltaStart;
    private CharSequence deltaText;
    private int newComposingEnd;
    private int newComposingStart;
    private int newSelectionEnd;
    private int newSelectionStart;
    private CharSequence oldText;

    public TextEditingDelta(CharSequence charSequence, int i16, int i17, CharSequence charSequence2, int i18, int i19, int i26, int i27) {
        this.newSelectionStart = i18;
        this.newSelectionEnd = i19;
        this.newComposingStart = i26;
        this.newComposingEnd = i27;
        setDeltas(charSequence, charSequence2.toString(), i16, i17);
    }

    private void setDeltas(CharSequence charSequence, CharSequence charSequence2, int i16, int i17) {
        this.oldText = charSequence;
        this.deltaText = charSequence2;
        this.deltaStart = i16;
        this.deltaEnd = i17;
    }

    public int getDeltaEnd() {
        return this.deltaEnd;
    }

    public int getDeltaStart() {
        return this.deltaStart;
    }

    public CharSequence getDeltaText() {
        return this.deltaText;
    }

    public int getNewComposingEnd() {
        return this.newComposingEnd;
    }

    public int getNewComposingStart() {
        return this.newComposingStart;
    }

    public int getNewSelectionEnd() {
        return this.newSelectionEnd;
    }

    public int getNewSelectionStart() {
        return this.newSelectionStart;
    }

    public CharSequence getOldText() {
        return this.oldText;
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oldText", this.oldText.toString());
            jSONObject.put("deltaText", this.deltaText.toString());
            jSONObject.put("deltaStart", this.deltaStart);
            jSONObject.put("deltaEnd", this.deltaEnd);
            jSONObject.put("selectionBase", this.newSelectionStart);
            jSONObject.put("selectionExtent", this.newSelectionEnd);
            jSONObject.put("composingBase", this.newComposingStart);
            jSONObject.put("composingExtent", this.newComposingEnd);
        } catch (JSONException e16) {
            Log.e(TAG, "unable to create JSONObject: " + e16);
        }
        return jSONObject;
    }

    public TextEditingDelta(CharSequence charSequence, int i16, int i17, int i18, int i19) {
        this.newSelectionStart = i16;
        this.newSelectionEnd = i17;
        this.newComposingStart = i18;
        this.newComposingEnd = i19;
        setDeltas(charSequence, "", -1, -1);
    }
}
