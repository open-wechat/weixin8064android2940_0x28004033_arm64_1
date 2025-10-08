package rx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import oh5.f0;
import ph5.c1;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f350619d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(di5.p pVar) {
        super(1);
        this.f350619d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.AdLandingFormCompAppointmentJsApi$process$1");
        oh5.o it = (oh5.o) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.AdLandingFormCompAppointmentJsApi$process$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object obj2 = it.f319915d;
        int iIntValue = ((Number) obj2).intValue();
        di5.p pVar = this.f350619d;
        if (iIntValue == 0) {
            pVar.invoke(oa.b.SUCCESS, c1.k(new oh5.l("ret", obj2), new oh5.l("status", it.f319917f)));
        } else {
            pVar.invoke(StateEvent.ProcessResult.FAILED, c1.k(new oh5.l("ret", obj2)));
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.AdLandingFormCompAppointmentJsApi$process$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.AdLandingFormCompAppointmentJsApi$process$1");
        return f0Var;
    }
}
