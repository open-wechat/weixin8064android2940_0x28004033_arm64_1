package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class t1 implements kotlinx.coroutines.flow.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f313851d;

    public t1(kotlinx.coroutines.flow.j jVar) {
        this.f313851d = jVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$1");
        Object objA = this.f313851d.a(new p1(kVar), continuation);
        if (objA == uh5.a.f373049d) {
            SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$1");
            return objA;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$1");
        return f0Var;
    }
}
