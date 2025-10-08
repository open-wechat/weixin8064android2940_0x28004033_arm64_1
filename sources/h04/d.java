package h04;

import ah0.v;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.TemplateBackgroundVideoResultEvent;
import com.tencent.mm.plugin.sns.ui.m9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.n9;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import h04.c;
import js0.g8;
import js0.u7;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import zj0.o0;

/* loaded from: classes4.dex */
public final class d extends m9 {

    /* renamed from: c */
    public final IListener f257271c;

    /* renamed from: d */
    public n9 f257272d;

    public d() {
        final b0 b0Var = b0.f50648d;
        this.f257271c = new IListener<TemplateBackgroundVideoResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$templateVideoResultEventListener$1
            {
                this.__eventId = 399773850;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$templateVideoResultEventListener$1");
                TemplateBackgroundVideoResultEvent event = (TemplateBackgroundVideoResultEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$templateVideoResultEventListener$1");
                o.g(event, "event");
                v.V(new c(event, this.f159917d));
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$templateVideoResultEventListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$templateVideoResultEventListener$1");
                return true;
            }
        };
    }

    public static final /* synthetic */ n9 f(d dVar) {
        SnsMethodCalculate.markStartTimeMs("access$getSightWidgetCallback$p", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler");
        n9 n9Var = dVar.f257272d;
        SnsMethodCalculate.markEndTimeMs("access$getSightWidgetCallback$p", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler");
        return n9Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.m9
    public void b(n9 callback) {
        SnsMethodCalculate.markStartTimeMs("aliveRemuxEventListener", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler");
        o.g(callback, "callback");
        m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "alive event listener", null);
        this.f257271c.alive();
        this.f257272d = callback;
        SnsMethodCalculate.markEndTimeMs("aliveRemuxEventListener", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler");
    }

    @Override // com.tencent.mm.plugin.sns.ui.m9
    public void c(String workTagId) {
        SnsMethodCalculate.markStartTimeMs("deleteWork", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler");
        o.g(workTagId, "workTagId");
        m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "deleteWork >> ".concat(workTagId), null);
        if (workTagId.length() == 0) {
            m2.e("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "deleteWork tagId is empty", null);
            SnsMethodCalculate.markEndTimeMs("deleteWork", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler");
            return;
        }
        g8 g8Var = (g8) ((o0) n0.c(o0.class));
        g8Var.getClass();
        m2.j(g8Var.f283510d, "deleteWork >> workTagId: ".concat(workTagId), null);
        l.d(y0.b(), p1.f293216c, null, new u7(workTagId, g8Var, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("deleteWork", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler");
    }

    @Override // com.tencent.mm.plugin.sns.ui.m9
    public void d() {
        SnsMethodCalculate.markStartTimeMs("destroyRemuxEventListener", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler");
        m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "destroy event listener", null);
        this.f257271c.dead();
        this.f257272d = null;
        SnsMethodCalculate.markEndTimeMs("destroyRemuxEventListener", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler");
    }

    @Override // com.tencent.mm.plugin.sns.ui.m9
    public void e(String workTagId, n9 callback) {
        SnsMethodCalculate.markStartTimeMs("getRemuxVideoWork", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler");
        o.g(workTagId, "workTagId");
        o.g(callback, "callback");
        m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "getRemuxVideoWork >> workTagId: ".concat(workTagId), null);
        ((g8) ((o0) n0.c(o0.class))).da(workTagId, new a(callback, workTagId));
        SnsMethodCalculate.markEndTimeMs("getRemuxVideoWork", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler");
    }
}
