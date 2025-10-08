package tw4;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.ui.base.MMFalseProgressBar;

/* loaded from: classes6.dex */
public class w1 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ MMFalseProgressBar f367856a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(MMFalseProgressBar mMFalseProgressBar, Looper looper) {
        super(looper);
        this.f367856a = mMFalseProgressBar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        Float fValueOf;
        int i16 = message.what;
        MMFalseProgressBar mMFalseProgressBar = this.f367856a;
        switch (i16) {
            case 1000:
                int i17 = MMFalseProgressBar.f185731o;
                mMFalseProgressBar.setVisibility(0);
                mMFalseProgressBar.setAlpha(1.0f);
                break;
            case 1001:
                float f16 = mMFalseProgressBar.f185733e;
                if (f16 < 600.0f) {
                    mMFalseProgressBar.f185733e = f16 + mMFalseProgressBar.f185734f;
                } else if (f16 >= 600.0f && f16 < 800.0f) {
                    mMFalseProgressBar.f185733e = f16 + mMFalseProgressBar.f185735g;
                } else if (f16 >= 800.0f && f16 < 920.0f) {
                    mMFalseProgressBar.f185733e = f16 + mMFalseProgressBar.f185736h;
                }
                com.tencent.mm.sdk.platformtools.q3 q3Var = mMFalseProgressBar.f185739n;
                if (q3Var != null) {
                    if (mMFalseProgressBar.f185733e < 920.0f) {
                        q3Var.sendEmptyMessageDelayed(1001, 10L);
                    } else {
                        q3Var.removeMessages(1001);
                    }
                }
                mMFalseProgressBar.setProgress((int) mMFalseProgressBar.f185733e);
                break;
            case 1002:
                if (mMFalseProgressBar.f185732d) {
                    float f17 = mMFalseProgressBar.f185733e;
                    if (f17 < 950.0f) {
                        float f18 = f17 + mMFalseProgressBar.f185737i;
                        mMFalseProgressBar.f185733e = f18;
                        mMFalseProgressBar.f185733e = f18 <= 950.0f ? f18 : 950.0f;
                        fValueOf = Float.valueOf(1.0f);
                    } else {
                        float f19 = f17 + 1.0f;
                        mMFalseProgressBar.f185733e = f19;
                        fValueOf = Float.valueOf(((1000.0f - f19) * 0.01f) + 0.3f);
                    }
                    com.tencent.mm.sdk.platformtools.q3 q3Var2 = mMFalseProgressBar.f185739n;
                    if (q3Var2 != null) {
                        if (mMFalseProgressBar.f185733e < 1000.0f) {
                            q3Var2.sendEmptyMessageDelayed(1002, 10L);
                        } else {
                            mMFalseProgressBar.f185733e = 1000.0f;
                            q3Var2.removeMessages(1002);
                            q3Var2.sendEmptyMessageDelayed(1003, 10L);
                        }
                    }
                    mMFalseProgressBar.setAlpha(fValueOf.floatValue());
                    mMFalseProgressBar.setProgress((int) mMFalseProgressBar.f185733e);
                    break;
                }
                break;
            case 1003:
                mMFalseProgressBar.f185733e = 0.0f;
                mMFalseProgressBar.f185732d = false;
                mMFalseProgressBar.postInvalidateDelayed(200L);
                mMFalseProgressBar.setVisibility(8);
                break;
        }
    }
}
