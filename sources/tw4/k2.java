package tw4;

import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMFormVerifyCodeInputView;

/* loaded from: classes6.dex */
public class k2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ MMFormVerifyCodeInputView f367706d;

    public k2(MMFormVerifyCodeInputView mMFormVerifyCodeInputView) {
        this.f367706d = mMFormVerifyCodeInputView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView = this.f367706d;
        mMFormVerifyCodeInputView.f185783q--;
        mMFormVerifyCodeInputView.f185776g.setText(mMFormVerifyCodeInputView.getContext().getString(R.string.gwu, Integer.valueOf(mMFormVerifyCodeInputView.f185783q)));
        if (mMFormVerifyCodeInputView.f185783q != 0) {
            return true;
        }
        mMFormVerifyCodeInputView.f185784r.d();
        mMFormVerifyCodeInputView.f185783q = mMFormVerifyCodeInputView.f185782p;
        mMFormVerifyCodeInputView.f185777h.setVisibility(0);
        mMFormVerifyCodeInputView.f185776g.setVisibility(8);
        return true;
    }
}
