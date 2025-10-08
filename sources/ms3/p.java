package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import oh5.f0;
import ph5.c1;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ls3.d f306517d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ls3.d dVar) {
        super(1);
        this.f306517d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiRequestAppointment$doAction$1");
        oh5.o it = (oh5.o) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiRequestAppointment$doAction$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object obj2 = it.f319915d;
        int iIntValue = ((Number) obj2).intValue();
        ls3.d dVar = this.f306517d;
        if (iIntValue == 0) {
            dVar.a(oa.b.SUCCESS, c1.k(new oh5.l("ret", obj2), new oh5.l("status", it.f319917f)));
        } else {
            dVar.a(StateEvent.ProcessResult.FAILED, c1.k(new oh5.l("ret", obj2)));
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiRequestAppointment$doAction$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiRequestAppointment$doAction$1");
        return f0Var;
    }
}
