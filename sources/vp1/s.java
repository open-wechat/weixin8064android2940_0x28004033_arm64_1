package vp1;

import android.text.Editable;
import android.text.Spannable;
import android.text.TextWatcher;
import android.text.style.ParagraphStyle;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;

/* loaded from: classes13.dex */
public class s implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXRTEditText f385351d;

    public s(WXRTEditText wXRTEditText) {
        this.f385351d = wXRTEditText;
    }

    @Override // android.text.TextWatcher
    public synchronized void afterTextChanged(Editable editable) {
        String string = editable.toString();
        WXRTEditText wXRTEditText = this.f385351d;
        String str = wXRTEditText.A;
        if (str == null) {
            str = "";
        }
        if (wXRTEditText.C != 0) {
            wXRTEditText.A = "";
        }
        if (!wXRTEditText.f91182w && wXRTEditText.getSelection().f385345d == this.f385351d.getSelection().f385346e && (((!str.endsWith("\n") && str.concat("\n").equals(string)) || (str.endsWith("\n") && !str.endsWith("\n\n") && str.equals(string))) && ((ParagraphStyle[]) this.f385351d.getText().getSpans(str.length(), str.length(), ParagraphStyle.class)).length > 0)) {
            int selectionStart = this.f385351d.getSelectionStart();
            WXRTEditText wXRTEditText2 = this.f385351d;
            wXRTEditText2.f91182w = true;
            wXRTEditText2.getText().append((CharSequence) "\n");
            WXRTEditText wXRTEditText3 = this.f385351d;
            wXRTEditText3.f91182w = false;
            wXRTEditText3.setSelection(selectionStart);
        }
        WXRTEditText wXRTEditText4 = this.f385351d;
        if (wXRTEditText4.f91178s != null && !wXRTEditText4.f91182w && !str.equals(string)) {
            Spannable spannableT = this.f385351d.t();
            WXRTEditText wXRTEditText5 = this.f385351d;
            wXRTEditText5.A = string;
            ((z) wXRTEditText5.f91178s).e(wXRTEditText5.D, wXRTEditText5.B, spannableT, wXRTEditText5.f91183x, wXRTEditText5.f91185y, wXRTEditText5.getSelectionStart(), this.f385351d.getSelectionEnd());
        }
        WXRTEditText wXRTEditText6 = this.f385351d;
        wXRTEditText6.f91175J = true;
        wXRTEditText6.getClass();
        this.f385351d.setParagraphsAreUp2Date(false);
        this.f385351d.r();
    }

    @Override // android.text.TextWatcher
    public synchronized void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        WXRTEditText wXRTEditText = this.f385351d;
        String str = wXRTEditText.f91187z;
        if (str == null) {
            str = "";
        }
        if (!wXRTEditText.f91182w && !charSequence.toString().equals(str)) {
            WXRTEditText wXRTEditText2 = this.f385351d;
            wXRTEditText2.f91183x = wXRTEditText2.getSelectionStart();
            WXRTEditText wXRTEditText3 = this.f385351d;
            wXRTEditText3.f91185y = wXRTEditText3.getSelectionEnd();
            this.f385351d.f91187z = charSequence.toString();
            WXRTEditText wXRTEditText4 = this.f385351d;
            wXRTEditText4.A = wXRTEditText4.f91187z;
            wXRTEditText4.B = wXRTEditText4.t();
        }
    }

    @Override // android.text.TextWatcher
    public synchronized void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f385351d.f91175J = true;
    }
}
