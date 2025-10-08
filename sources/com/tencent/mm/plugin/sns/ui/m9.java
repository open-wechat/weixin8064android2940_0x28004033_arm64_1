package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.autogen.events.VideoBackgroundRemuxResultEventEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes4.dex */
public class m9 {

    /* renamed from: a */
    public final IListener f159913a;

    /* renamed from: b */
    public n9 f159914b;

    public m9() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f159913a = new IListener<VideoBackgroundRemuxResultEventEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$remuxEventListener$1
            {
                this.__eventId = 1480328353;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$remuxEventListener$1");
                VideoBackgroundRemuxResultEventEvent event = (VideoBackgroundRemuxResultEventEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$remuxEventListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new l9(event, this.f156934d));
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$remuxEventListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$remuxEventListener$1");
                return true;
            }
        };
    }

    public static final /* synthetic */ n9 a(m9 m9Var) {
        SnsMethodCalculate.markStartTimeMs("access$getSightWidgetCallback$p", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler");
        n9 n9Var = m9Var.f159914b;
        SnsMethodCalculate.markEndTimeMs("access$getSightWidgetCallback$p", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler");
        return n9Var;
    }

    public void b(n9 callback) {
        SnsMethodCalculate.markStartTimeMs("aliveRemuxEventListener", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler");
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", "alive event listener", null);
        this.f159913a.alive();
        this.f159914b = callback;
        SnsMethodCalculate.markEndTimeMs("aliveRemuxEventListener", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler");
    }

    public void c(String workTagId) {
        SnsMethodCalculate.markStartTimeMs("deleteWork", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler");
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", "deleteWork >> ".concat(workTagId), null);
        if (workTagId.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidgetBackgroundVideoHandler", "deleteWork tagId is empty", null);
            SnsMethodCalculate.markEndTimeMs("deleteWork", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler");
            return;
        }
        oc4.x xVar = (oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class));
        xVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(xVar.f317919d, "deleteWork >> workTagId: ".concat(workTagId), null);
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new oc4.l(workTagId, xVar, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("deleteWork", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("destroyRemuxEventListener", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", "destroy event listener", null);
        this.f159913a.dead();
        this.f159914b = null;
        SnsMethodCalculate.markEndTimeMs("destroyRemuxEventListener", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler");
    }

    public void e(String workTagId, n9 callback) {
        SnsMethodCalculate.markStartTimeMs("getRemuxVideoWork", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler");
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", "getRemuxVideoWork >> workTagId: ".concat(workTagId), null);
        ((oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class))).aa(workTagId, new j9(callback, workTagId));
        SnsMethodCalculate.markEndTimeMs("getRemuxVideoWork", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler");
    }
}
