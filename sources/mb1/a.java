package mb1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.widget.MMFormVerifyCodeInputView;

/* loaded from: classes8.dex */
public class a implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MMFormVerifyCodeInputView f303744d;

    public a(MMFormVerifyCodeInputView mMFormVerifyCodeInputView) {
        this.f303744d = mMFormVerifyCodeInputView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView = this.f303744d;
        if (view == mMFormVerifyCodeInputView.f82314f) {
            mMFormVerifyCodeInputView.f82323r = new int[]{mMFormVerifyCodeInputView.getPaddingLeft(), mMFormVerifyCodeInputView.getPaddingTop(), mMFormVerifyCodeInputView.getPaddingRight(), mMFormVerifyCodeInputView.getPaddingBottom()};
            if (z16) {
                mMFormVerifyCodeInputView.setBackgroundResource(R.drawable.c7a);
            } else {
                mMFormVerifyCodeInputView.setBackgroundResource(R.drawable.c7b);
            }
            int[] iArr = mMFormVerifyCodeInputView.f82323r;
            if (iArr != null) {
                mMFormVerifyCodeInputView.setPadding(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
        }
        View.OnFocusChangeListener onFocusChangeListener = mMFormVerifyCodeInputView.f82324s;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
    }
}
