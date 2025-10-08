package h04;

import bv4.n0;
import com.tencent.mm.autogen.events.TemplateBackgroundVideoResultEvent;
import com.tencent.mm.plugin.sns.statistics.p0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.n9;
import com.tencent.mm.sdk.platformtools.m2;
import dl.qy;
import js0.g8;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import zj0.o0;

/* loaded from: classes4.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TemplateBackgroundVideoResultEvent f257269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f257270e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(TemplateBackgroundVideoResultEvent templateBackgroundVideoResultEvent, d dVar) {
        super(0);
        this.f257269d = templateBackgroundVideoResultEvent;
        this.f257270e = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$templateVideoResultEventListener$1$callback$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$templateVideoResultEventListener$1$callback$1");
        TemplateBackgroundVideoResultEvent templateBackgroundVideoResultEvent = this.f257269d;
        qy qyVar = templateBackgroundVideoResultEvent.f52227g;
        int i16 = qyVar.f213960a;
        String str = qyVar.f213961b;
        m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "remux event return >> code: " + i16 + ", workTagId: " + str, null);
        qy qyVar2 = templateBackgroundVideoResultEvent.f52227g;
        d dVar = this.f257270e;
        if (i16 == 4001) {
            n9 n9VarF = d.f(dVar);
            if (n9VarF != null) {
                o.d(str);
                n9VarF.c(str, qyVar2.f213963d);
            }
        } else if (i16 != 4007) {
            m2.e("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "background remux is error, " + i16 + ", " + str, null);
            n9 n9VarF2 = d.f(dVar);
            if (n9VarF2 != null) {
                o.d(str);
                n9VarF2.d(3, null, str);
            }
        } else {
            m2.j("MicroMsg.Maas.SightWidgetBackgroundVideoHandler", "background remux done, " + str, null);
            o0 o0Var = (o0) n0.c(o0.class);
            o.d(str);
            ((g8) o0Var).da(str, new b(str, dVar));
        }
        p0.f155223a.e(qyVar2.f213962c);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$templateVideoResultEventListener$1$callback$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.maas.backgroundvideo.SightWidgetTemplateBackgroundVideoHandler$templateVideoResultEventListener$1$callback$1");
        return f0Var;
    }
}
