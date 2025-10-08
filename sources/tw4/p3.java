package tw4;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import com.tencent.mm.ui.base.NestedScrollEditText;

/* loaded from: classes.dex */
public final class p3 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMLimitedClearEditText f367752d;

    public p3(MMLimitedClearEditText mMLimitedClearEditText) {
        this.f367752d = mMLimitedClearEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        MMLimitedClearEditText mMLimitedClearEditText = this.f367752d;
        if (z16 && mMLimitedClearEditText.getHintToText()) {
            CharSequence hint = mMLimitedClearEditText.getEditText().getHint();
            boolean z17 = true;
            if (!(hint == null || wk5.n0.K(hint))) {
                Editable text = mMLimitedClearEditText.getEditText().getText();
                if (text != null && !wk5.n0.K(text)) {
                    z17 = false;
                }
                if (z17) {
                    mMLimitedClearEditText.getEditText().setText(mMLimitedClearEditText.getEditText().getHint());
                    mMLimitedClearEditText.getEditText().setHint((CharSequence) null);
                }
            }
            NestedScrollEditText editText = mMLimitedClearEditText.getEditText();
            Editable text2 = mMLimitedClearEditText.getEditText().getText();
            editText.setSelection(text2 != null ? text2.length() : 0);
        }
        MMLimitedClearEditText.a(mMLimitedClearEditText);
        View.OnFocusChangeListener onFocusChangeListener = mMLimitedClearEditText.f185864r;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
    }
}
