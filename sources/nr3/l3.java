package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f313743d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f313743d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$2");
        n3 n3Var = n3.f313769a;
        n3Var.c();
        com.tencent.mm.sdk.platformtools.m2.j("AdQrClickHelper", "openQr() called end! " + ((Throwable) obj), null);
        n3.a(n3Var, (com.tencent.mm.ui.widget.dialog.r3) this.f313743d.f292782d);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$2");
        return f0Var;
    }
}
