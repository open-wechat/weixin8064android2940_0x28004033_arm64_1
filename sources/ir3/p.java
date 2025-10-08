package ir3;

import com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import mt3.o0;
import pw3.l0;

/* loaded from: classes4.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AdFinderOpenAppMarketHalfScreenHelper f272207d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AdFinderOpenAppMarketHalfScreenHelper adFinderOpenAppMarketHalfScreenHelper) {
        super(0);
        this.f272207d = adFinderOpenAppMarketHalfScreenHelper;
    }

    @Override // di5.a
    public Object invoke() {
        o0 o0VarD;
        o0 o0VarD2;
        o0 o0VarD3;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper$setOnDetachListener$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper$setOnDetachListener$1");
        SnsMethodCalculate.markStartTimeMs("access$isAppMarketBtnClick$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        AdFinderOpenAppMarketHalfScreenHelper adFinderOpenAppMarketHalfScreenHelper = this.f272207d;
        boolean z16 = adFinderOpenAppMarketHalfScreenHelper.f152912t;
        SnsMethodCalculate.markEndTimeMs("access$isAppMarketBtnClick$p", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper");
        if (!z16) {
            jr3.b bVarD = adFinderOpenAppMarketHalfScreenHelper.d();
            String str = null;
            String str2 = (bVarD == null || (o0VarD3 = bVarD.d()) == null) ? null : o0VarD3.f306765a;
            jr3.b bVarD2 = adFinderOpenAppMarketHalfScreenHelper.d();
            String str3 = (bVarD2 == null || (o0VarD2 = bVarD2.d()) == null) ? null : o0VarD2.f306766b;
            jr3.b bVarD3 = adFinderOpenAppMarketHalfScreenHelper.d();
            if (bVarD3 != null && (o0VarD = bVarD3.d()) != null) {
                str = o0VarD.f306767c;
            }
            l0.s0(str2, str3, str, 2, "2");
        }
        adFinderOpenAppMarketHalfScreenHelper.o();
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper$setOnDetachListener$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.halfscreen.AdFinderOpenAppMarketHalfScreenHelper$setOnDetachListener$1");
        return f0Var;
    }
}
