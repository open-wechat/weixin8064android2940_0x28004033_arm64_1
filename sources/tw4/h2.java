package tw4;

import android.view.View;
import com.tencent.mm.ui.base.MMFormVerifyCodeInputView;

/* loaded from: classes6.dex */
public class h2 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MMFormVerifyCodeInputView f367650d;

    public h2(MMFormVerifyCodeInputView mMFormVerifyCodeInputView) {
        this.f367650d = mMFormVerifyCodeInputView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        View.OnFocusChangeListener onFocusChangeListener = this.f367650d.f185785s;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
    }
}
