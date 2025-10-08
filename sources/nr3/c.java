package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final a f313558d;

    /* renamed from: e, reason: collision with root package name */
    public final int f313559e;

    /* renamed from: f, reason: collision with root package name */
    public final long f313560f;

    /* renamed from: g, reason: collision with root package name */
    public final String f313561g;

    public c(String str, long j16, int i16, a aVar) {
        this.f313561g = str;
        this.f313560f = j16;
        this.f313559e = i16;
        this.f313558d = aVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
        com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdAppointmentHelper", "parseResp, snsId=" + this.f313561g + ", appointmentId=" + this.f313560f + ", opType=" + this.f313559e + ", errType=" + i16 + ", errCode=" + i17 + ", errMsg=" + str, null);
        if (this.f313558d == null) {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdAppointmentHelper", "parseResp callback==null", null);
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new b(this, i16, i17, n1Var));
        rg0.j1.d().s(5159, this);
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
    }
}
