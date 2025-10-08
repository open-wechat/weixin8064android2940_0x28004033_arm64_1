package ne2;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.widget.MMEditText;
import oh5.f0;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w f310792d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar) {
        super(0);
        this.f310792d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        w wVar = this.f310792d;
        MMEditText mMEditText = wVar.f310794i;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
        mMEditText.setFocusableInTouchMode(true);
        MMEditText mMEditText2 = wVar.f310794i;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
        mMEditText2.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) wVar.f111732d.getSystemService("input_method");
        if (inputMethodManager != null) {
            MMEditText mMEditText3 = wVar.f310794i;
            if (mMEditText3 == null) {
                kotlin.jvm.internal.o.o("editText");
                throw null;
            }
            inputMethodManager.showSoftInput(mMEditText3, 0);
        }
        return f0.f319900a;
    }
}
