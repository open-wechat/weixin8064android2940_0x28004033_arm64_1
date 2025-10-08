package h04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.n9;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import rr4.e;

/* loaded from: classes4.dex */
public final class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f257267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f257268b;

    public b(String str, d dVar) {
        this.f257267a = str;
        this.f257268b = dVar;
    }

    @Override // rr4.e
    public void a(sr4.a aVar) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$templateVideoResultEventListener$1$callback$1$1");
        d dVar = this.f257268b;
        String workTagId = this.f257267a;
        if (aVar == null) {
            m2.e("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "result is null, workTagId: " + workTagId, null);
            n9 n9VarF = d.f(dVar);
            if (n9VarF != null) {
                o.f(workTagId, "$workTagId");
                n9VarF.d(3, null, workTagId);
            }
        } else {
            m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "result is find " + workTagId, null);
            n9 n9VarF2 = d.f(dVar);
            if (n9VarF2 != null) {
                o.f(workTagId, "$workTagId");
                n9VarF2.d(1, aVar, workTagId);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$templateVideoResultEventListener$1$callback$1$1");
    }
}
