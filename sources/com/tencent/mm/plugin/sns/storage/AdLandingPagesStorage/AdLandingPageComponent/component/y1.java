package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class y1 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a */
    public final WeakReference f156117a;

    /* renamed from: b */
    public final WeakReference f156118b;

    /* renamed from: c */
    public final long f156119c;

    public y1(Context context, z1 z1Var, long j16) {
        this.f156117a = new WeakReference(context);
        this.f156118b = new WeakReference(z1Var);
        this.f156119c = j16;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$AppointmentCallback");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$AppointmentCallback");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$AppointmentCallback");
        com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdLandingPageAppointmentBtnComp", "onCallback, errType=" + i16 + ", errCode=" + i17 + ", data=" + obj, null);
        Context context = (Context) this.f156117a.get();
        z1 z1Var = (z1) this.f156118b.get();
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.s("ADAppointment.AdLandingPageAppointmentBtnComp", "onCallback, isFinishing return", null);
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$AppointmentCallback");
        } else if (z1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("ADAppointment.AdLandingPageAppointmentBtnComp", "onCallback, btnComp == null", null);
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$AppointmentCallback");
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(new x1(this, i16, i17, z1Var, obj));
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$AppointmentCallback");
        }
    }
}
