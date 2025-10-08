package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class hq implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cw3.z f158717a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f158718b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f158719c;

    public hq(SnsTimeLineUI snsTimeLineUI, cw3.z zVar, String str) {
        this.f158719c = snsTimeLineUI;
        this.f158717a = zVar;
        this.f158718b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$24");
        Void r122 = (Void) obj;
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$24");
        fy3.z zVarM6 = SnsTimeLineUI.M6(this.f158719c);
        if (zVarM6 != null) {
            long jH = zVarM6.h(false);
            long jG = this.f158717a.G();
            if (jG > jH || jG <= pw3.x0.E0(zVarM6.k().q())) {
                hy3.a aVar = (hy3.a) zVarM6.k();
                aVar.getClass();
                SnsMethodCalculate.markStartTimeMs("setHasGetNp", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                aVar.f265705z = false;
                SnsMethodCalculate.markEndTimeMs("setHasGetNp", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
            } else {
                hy3.a aVar2 = (hy3.a) zVarM6.k();
                aVar2.getClass();
                SnsMethodCalculate.markStartTimeMs("setHasGetNp", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
                aVar2.f265705z = true;
                SnsMethodCalculate.markEndTimeMs("setHasGetNp", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
            }
            zVarM6.k().A("");
            zVarM6.k().x(this.f158718b);
            zVarM6.k().v();
            zVarM6.a2("");
        }
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$24");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$24");
        return r122;
    }
}
