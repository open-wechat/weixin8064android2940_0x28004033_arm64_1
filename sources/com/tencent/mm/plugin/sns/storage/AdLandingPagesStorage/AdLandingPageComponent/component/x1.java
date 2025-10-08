package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f156068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f156069e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z1 f156070f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f156071g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y1 f156072h;

    public x1(y1 y1Var, int i16, int i17, z1 z1Var, Object obj) {
        this.f156072h = y1Var;
        this.f156068d = i16;
        this.f156069e = i17;
        this.f156070f = z1Var;
        this.f156071g = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        AdClickActionInfo adClickActionInfo;
        Object obj = this.f156071g;
        z1 z1Var = this.f156070f;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$AppointmentCallback$1");
        try {
            boolean z16 = this.f156068d == 0 && this.f156069e == 0;
            z1Var.i0();
            String str = "-1";
            if (obj instanceof String) {
                JSONObject jSONObject = new JSONObject((String) obj);
                String strOptString = jSONObject.optString("status");
                int iOptInt = jSONObject.optInt("opType");
                str = strOptString;
                i16 = iOptInt;
            } else {
                i16 = -1;
            }
            StringBuilder sb6 = new StringBuilder("onCallback, status=");
            sb6.append(str);
            sb6.append(", opType=");
            sb6.append(i16);
            sb6.append(", appointmentId=");
            y1 y1Var = this.f156072h;
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$AppointmentCallback");
            long j16 = y1Var.f156119c;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$AppointmentCallback");
            sb6.append(j16);
            com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdLandingPageAppointmentBtnComp", sb6.toString(), null);
            if (z16) {
                if (i16 == 0 && "1".equals(str)) {
                    qx3.a aVar = z1Var.B;
                    if (aVar == null || (adClickActionInfo = aVar.f315229p1) == null) {
                        z1.f0(z1Var);
                    } else {
                        is3.a.a(z1Var.f155306d, adClickActionInfo, z1Var.s(), z1Var.B.f315124d);
                    }
                } else if (i16 == 1 && "0".equals(str)) {
                    z1.g0(z1Var, i16, true);
                }
                z1.h0(z1Var, str);
            } else {
                z1.g0(z1Var, i16, false);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdLandingPageAppointmentBtnComp", "onCallback exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$AppointmentCallback$1");
    }
}
