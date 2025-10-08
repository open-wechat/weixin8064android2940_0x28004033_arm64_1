package cv3;

import au3.k;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b implements nr3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f206431a;

    public b(c cVar) {
        this.f206431a = cVar;
    }

    @Override // nr3.a
    public void a(long j16, int i16, boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget$2");
        c cVar = this.f206431a;
        c.a(cVar);
        if (z16) {
            if (c.d(cVar) != null) {
                k kVarD = c.d(cVar);
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
                AdClickActionInfo adClickActionInfo = cVar.f206448w;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget");
                kVarD.a(adClickActionInfo);
            }
            c.c(cVar, c.b(cVar).f374838l, true);
        } else {
            c.c(cVar, c.b(cVar).f374839m, false);
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.widget.ADAppointmentHalfScreenWidget$2");
    }
}
