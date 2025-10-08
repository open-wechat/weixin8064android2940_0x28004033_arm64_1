package com.tencent.mm.plugin.wallet_core.id_verify;

import android.os.CountDownTimer;
import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class a2 extends CountDownTimer {

    /* renamed from: a */
    public final /* synthetic */ WcPayRealnameVerifyCodeUI f169314a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI, long j16, long j17) {
        super(j16, j17);
        this.f169314a = wcPayRealnameVerifyCodeUI;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI = this.f169314a;
        wcPayRealnameVerifyCodeUI.f169251g.setText(wcPayRealnameVerifyCodeUI.getString(R.string.l4c));
        wcPayRealnameVerifyCodeUI.f169258q = false;
        if (!wcPayRealnameVerifyCodeUI.f169249e.n() || wcPayRealnameVerifyCodeUI.f169258q) {
            wcPayRealnameVerifyCodeUI.f169251g.setEnabled(false);
        } else {
            wcPayRealnameVerifyCodeUI.f169251g.setEnabled(true);
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI = this.f169314a;
        Button button = wcPayRealnameVerifyCodeUI.f169251g;
        StringBuilder sb6 = new StringBuilder();
        long j17 = j16 / 1000;
        sb6.append(j17);
        sb6.append("s");
        button.setText(wcPayRealnameVerifyCodeUI.getString(R.string.l4b, sb6.toString()));
        wcPayRealnameVerifyCodeUI.f169251g.setContentDescription(wcPayRealnameVerifyCodeUI.getString(R.string.l4d, j17 + ""));
    }
}
