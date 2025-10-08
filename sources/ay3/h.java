package ay3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h implements kotlinx.coroutines.flow.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f10343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f10344e;

    public h(kotlinx.coroutines.flow.j jVar, m mVar) {
        this.f10343d = jVar;
        this.f10344e = mVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("collect", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$invokeSuspend$$inlined$filter$1");
        Object objA = this.f10343d.a(new g(kVar, this.f10344e), continuation);
        if (objA == uh5.a.f373049d) {
            SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$invokeSuspend$$inlined$filter$1");
            return objA;
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateUserCoverFromDetail$1$invokeSuspend$$inlined$filter$1");
        return f0Var;
    }
}
