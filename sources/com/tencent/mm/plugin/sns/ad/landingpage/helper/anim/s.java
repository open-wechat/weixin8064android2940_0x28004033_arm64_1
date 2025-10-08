package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class s extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f153420a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(i0 i0Var, Looper looper) {
        super(looper);
        this.f153420a = i0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$20");
        int i16 = message.what;
        i0 i0Var = this.f153420a;
        if (i16 == 1) {
            i0.n(i0Var, new q(this));
        } else if (i16 == 2) {
            i0.n(i0Var, new r(this));
        } else if (i16 == 3) {
            i0.c(i0Var).b0();
            i0Var.L(true, true);
        } else if (i16 == 4 && i0.c(i0Var) != null) {
            i0.c(i0Var).N();
        }
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$20");
    }
}
