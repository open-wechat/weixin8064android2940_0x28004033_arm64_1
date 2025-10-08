package com.tencent.mm.plugin.appbrand.widget;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes14.dex */
public class j0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ MMFalseProgressBar f86482a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(MMFalseProgressBar mMFalseProgressBar, Looper looper) {
        super(looper);
        this.f86482a = mMFalseProgressBar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        MMFalseProgressBar mMFalseProgressBar = this.f86482a;
        switch (i16) {
            case 1000:
                int i17 = MMFalseProgressBar.f85758i;
                mMFalseProgressBar.setVisibility(0);
                mMFalseProgressBar.setAlpha(1.0f);
                break;
            case 1001:
                float f16 = mMFalseProgressBar.f85759d;
                if (f16 < 600.0f) {
                    mMFalseProgressBar.f85759d = f16 + mMFalseProgressBar.f85760e;
                } else if (f16 >= 600.0f && f16 < 800.0f) {
                    mMFalseProgressBar.f85759d = f16 + mMFalseProgressBar.f85761f;
                } else if (f16 >= 800.0f && f16 < 920.0f) {
                    mMFalseProgressBar.f85759d = f16 + mMFalseProgressBar.f85762g;
                }
                q3 q3Var = mMFalseProgressBar.f85763h;
                if (q3Var != null) {
                    if (mMFalseProgressBar.f85759d < 920.0f) {
                        q3Var.sendEmptyMessageDelayed(1001, 10L);
                    } else {
                        q3Var.removeMessages(1001);
                    }
                }
                mMFalseProgressBar.setProgress((int) mMFalseProgressBar.f85759d);
                break;
            case 1002:
                int i18 = MMFalseProgressBar.f85758i;
                mMFalseProgressBar.getClass();
                break;
            case 1003:
                mMFalseProgressBar.f85759d = 0.0f;
                mMFalseProgressBar.postInvalidateDelayed(200L);
                mMFalseProgressBar.setVisibility(8);
                break;
        }
    }
}
