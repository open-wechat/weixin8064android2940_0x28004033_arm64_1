package dz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f217625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f217626e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f217627f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(c cVar, d0 d0Var, boolean z16) {
        super(1);
        this.f217625d = cVar;
        this.f217626e = d0Var;
        this.f217627f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$2$1$1");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$2$1$1");
        c cVar = this.f217625d;
        int iType = cVar.type();
        int iH = d.f217576i.h();
        d0 d0Var = this.f217626e;
        if (iType == iH) {
            int iType2 = cVar.type();
            int i16 = zBooleanValue ? 1 : 2;
            SnsMethodCalculate.markStartTimeMs("access$report", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
            d0Var.F3(iType2, i16);
            SnsMethodCalculate.markEndTimeMs("access$report", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        } else {
            int iType3 = cVar.type();
            SnsMethodCalculate.markStartTimeMs("report$default", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
            d0Var.F3(iType3, 0);
            SnsMethodCalculate.markEndTimeMs("report$default", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC");
        }
        kx3.b.f294493a.a(this.f217627f, cVar.type(), 1);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$2$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$2$1$1");
        return f0Var;
    }
}
