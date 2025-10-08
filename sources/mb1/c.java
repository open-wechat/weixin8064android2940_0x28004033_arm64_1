package mb1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.widget.MMFormVerifyCodeInputView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes8.dex */
public class c implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFormVerifyCodeInputView f303746d;

    public c(MMFormVerifyCodeInputView mMFormVerifyCodeInputView) {
        this.f303746d = mMFormVerifyCodeInputView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView = this.f303746d;
        mMFormVerifyCodeInputView.f82321p--;
        mMFormVerifyCodeInputView.f82315g.setText(mMFormVerifyCodeInputView.getContext().getString(R.string.f46609a30, Integer.valueOf(mMFormVerifyCodeInputView.f82321p)));
        if (mMFormVerifyCodeInputView.f82321p != 0) {
            return true;
        }
        mMFormVerifyCodeInputView.f82322q.d();
        mMFormVerifyCodeInputView.f82321p = mMFormVerifyCodeInputView.f82320o;
        mMFormVerifyCodeInputView.f82316h.setVisibility(0);
        mMFormVerifyCodeInputView.f82315g.setVisibility(8);
        return true;
    }
}
