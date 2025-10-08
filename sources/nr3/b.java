package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f313548d;

    /* renamed from: e */
    public final /* synthetic */ int f313549e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f313550f;

    /* renamed from: g */
    public final /* synthetic */ c f313551g;

    public b(c cVar, int i16, int i17, com.tencent.mm.modelbase.n1 n1Var) {
        this.f313551g = cVar;
        this.f313548d = i16;
        this.f313549e = i17;
        this.f313550f = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        wq4.k0 k0Var;
        c cVar = this.f313551g;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback$1");
        try {
            if (this.f313548d == 0 && this.f313549e == 0 && (k0Var = (wq4.k0) ((com.tencent.mm.modelbase.o) this.f313550f.getReqResp()).f66621b.f66604a) != null) {
                String strValueOf = String.valueOf(k0Var.f402794d);
                com.tencent.mm.sdk.platformtools.m2.j("ADAppointment.AdAppointmentHelper", "parseResp status=" + strValueOf, null);
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
                String str = cVar.f313561g;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
                long j16 = cVar.f313560f;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
                rq3.o.h(str, d.e(j16), strValueOf);
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
                a aVar = cVar.f313558d;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
                long j17 = cVar.f313560f;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
                int i16 = cVar.f313559e;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
                aVar.a(j17, i16, true, strValueOf);
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback$1");
                return;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdAppointmentHelper", "parseResp exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
        a aVar2 = cVar.f313558d;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
        long j18 = cVar.f313560f;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
        int i17 = cVar.f313559e;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback");
        aVar2.a(j18, i17, false, "-1");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.AdAppointmentHelper$NetSceneCallback$1");
    }
}
