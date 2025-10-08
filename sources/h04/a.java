package h04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.n9;
import com.tencent.mm.sdk.platformtools.m2;
import rr4.e;

/* loaded from: classes4.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n9 f257265a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f257266b;

    public a(n9 n9Var, String str) {
        this.f257265a = n9Var;
        this.f257266b = str;
    }

    @Override // rr4.e
    public void a(sr4.a aVar) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$getRemuxVideoWork$1");
        StringBuilder sb6 = new StringBuilder("getRemuxVideoWork >> workType: ");
        sb6.append(aVar != null ? Integer.valueOf(aVar.f358396a) : null);
        m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", sb6.toString(), null);
        n9 n9Var = this.f257265a;
        String str = this.f257266b;
        if (aVar == null) {
            m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "workType is error", null);
            n9Var.d(3, aVar, str);
        } else {
            int i16 = aVar.f358396a;
            if (i16 == 4007) {
                m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "result is done " + str, null);
                n9Var.d(1, aVar, str);
            } else if (i16 == 4008) {
                m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "result is done error", null);
                n9Var.d(3, aVar, str);
            } else {
                m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "result is no done", null);
                n9Var.d(2, aVar, str);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$getRemuxVideoWork$1");
    }
}
