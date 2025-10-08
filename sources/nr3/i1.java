package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class i1 implements kotlinx.coroutines.flow.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f313684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f313685e;

    public i1(kotlinx.coroutines.flow.j jVar, String str) {
        this.f313684d = jVar;
        this.f313685e = str;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdUnLikeStateSingleTapFlow$$inlined$filter$1");
        Object objA = this.f313684d.a(new h1(kVar, this.f313685e), continuation);
        if (objA == uh5.a.f373049d) {
            SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdUnLikeStateSingleTapFlow$$inlined$filter$1");
            return objA;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdUnLikeStateSingleTapFlow$$inlined$filter$1");
        return f0Var;
    }
}
