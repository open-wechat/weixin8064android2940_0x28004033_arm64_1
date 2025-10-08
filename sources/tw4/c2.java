package tw4;

import android.view.View;
import com.tencent.mm.ui.base.MMFormMobileInputView;

/* loaded from: classes6.dex */
public class c2 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MMFormMobileInputView f367589d;

    public c2(MMFormMobileInputView mMFormMobileInputView) {
        this.f367589d = mMFormMobileInputView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        MMFormMobileInputView mMFormMobileInputView = this.f367589d;
        if (view == mMFormMobileInputView.f185762e || view == mMFormMobileInputView.f185763f) {
            mMFormMobileInputView.a(z16);
        }
    }
}
