package tl4;

import android.text.Editable;
import android.text.Spannable;
import android.text.TextWatcher;
import android.text.style.ParagraphStyle;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;

/* loaded from: classes13.dex */
public class d0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXRTEditText f365639d;

    public d0(WXRTEditText wXRTEditText) {
        this.f365639d = wXRTEditText;
    }

    @Override // android.text.TextWatcher
    public synchronized void afterTextChanged(Editable editable) {
        String string = editable.toString();
        WXRTEditText wXRTEditText = this.f365639d;
        String str = wXRTEditText.B;
        if (str == null) {
            str = "";
        }
        if (wXRTEditText.D != 0) {
            wXRTEditText.B = "";
        }
        if (!wXRTEditText.f177925x && wXRTEditText.getSelection().f365717d == this.f365639d.getSelection().f365718e && (((!str.endsWith("\n") && str.concat("\n").equals(string)) || (str.endsWith("\n") && !str.endsWith("\n\n") && str.equals(string))) && ((ParagraphStyle[]) this.f365639d.getText().getSpans(str.length(), str.length(), ParagraphStyle.class)).length > 0)) {
            int selectionStart = this.f365639d.getSelectionStart();
            WXRTEditText wXRTEditText2 = this.f365639d;
            wXRTEditText2.f177925x = true;
            wXRTEditText2.getText().append((CharSequence) "\n");
            WXRTEditText wXRTEditText3 = this.f365639d;
            wXRTEditText3.f177925x = false;
            wXRTEditText3.setSelection(selectionStart);
        }
        WXRTEditText wXRTEditText4 = this.f365639d;
        if (wXRTEditText4.f177920s != null && !wXRTEditText4.f177925x && !str.equals(string)) {
            Spannable spannableT = this.f365639d.t();
            WXRTEditText wXRTEditText5 = this.f365639d;
            wXRTEditText5.B = string;
            ((n0) wXRTEditText5.f177920s).h(wXRTEditText5, wXRTEditText5.C, spannableT, wXRTEditText5.f177927y, wXRTEditText5.f177929z, wXRTEditText5.getSelectionStart(), this.f365639d.getSelectionEnd());
        }
        WXRTEditText wXRTEditText6 = this.f365639d;
        wXRTEditText6.f177916J = true;
        wXRTEditText6.getClass();
        this.f365639d.setParagraphsAreUp2Date(false);
        this.f365639d.r();
    }

    @Override // android.text.TextWatcher
    public synchronized void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        WXRTEditText wXRTEditText = this.f365639d;
        String str = wXRTEditText.A;
        if (str == null) {
            str = "";
        }
        if (!wXRTEditText.f177925x && !charSequence.toString().equals(str)) {
            WXRTEditText wXRTEditText2 = this.f365639d;
            wXRTEditText2.f177927y = wXRTEditText2.getSelectionStart();
            WXRTEditText wXRTEditText3 = this.f365639d;
            wXRTEditText3.f177929z = wXRTEditText3.getSelectionEnd();
            this.f365639d.A = charSequence.toString();
            WXRTEditText wXRTEditText4 = this.f365639d;
            wXRTEditText4.B = wXRTEditText4.A;
            wXRTEditText4.C = wXRTEditText4.t();
        }
    }

    @Override // android.text.TextWatcher
    public synchronized void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f365639d.f177916J = true;
    }
}
