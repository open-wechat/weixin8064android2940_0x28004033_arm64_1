package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.u7;

/* loaded from: classes4.dex */
public class o1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f153179d;

    /* renamed from: e */
    public final /* synthetic */ qr3.c f153180e;

    /* renamed from: f */
    public final /* synthetic */ AdLandingHBCardComponent f153181f;

    /* renamed from: g */
    public final /* synthetic */ String f153182g;

    /* renamed from: h */
    public final /* synthetic */ Context f153183h;

    /* renamed from: i */
    public final /* synthetic */ p1 f153184i;

    public o1(p1 p1Var, int i16, qr3.c cVar, AdLandingHBCardComponent adLandingHBCardComponent, String str, Context context) {
        this.f153184i = p1Var;
        this.f153179d = i16;
        this.f153180e = cVar;
        this.f153181f = adLandingHBCardComponent;
        this.f153182g = str;
        this.f153183h = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback$2");
        p1 p1Var = this.f153184i;
        qr3.c cVar = this.f153180e;
        int i16 = this.f153179d;
        if (i16 == 1) {
            cVar.h(true);
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
            js3.n nVar = p1Var.f153192c;
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
            cVar.j(nVar.f283973d);
            SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
            SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
            if (p1Var.f153193d == 1) {
                this.f153181f.Q(this.f153182g);
            }
        } else if (i16 == 2) {
            cVar.h(false);
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
            js3.n nVar2 = p1Var.f153192c;
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
            cVar.j(nVar2.f283975f);
            SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
            SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback");
            if (p1Var.f153193d == 1) {
                Context context = this.f153183h;
                u7.n(context, context.getString(R.string.j7b));
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback$2");
    }
}
