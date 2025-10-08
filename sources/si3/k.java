package si3;

import android.view.Surface;
import com.tencent.mm.plugin.recordvideo.model.ImproveRecordMaasFilterItem;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f356577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImproveRecordMaasFilterItem f356578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f356579f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ImproveRecordMaasFilterItem improveRecordMaasFilterItem, n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f356578e = improveRecordMaasFilterItem;
        this.f356579f = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f356578e, this.f356579f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f356577d;
        n0 n0Var = this.f356579f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("select filter >> ");
            ImproveRecordMaasFilterItem improveRecordMaasFilterItem = this.f356578e;
            sb6.append(improveRecordMaasFilterItem.f146489e);
            m2.j("MicroMsg.ProfessionalTemplateCorePlugin", sb6.toString(), null);
            this.f356577d = 1;
            obj = n0Var.h(improveRecordMaasFilterItem, true, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        Surface surface = (Surface) obj;
        if (surface != null) {
            m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "switch filter success", null);
            if (n0Var.f356597h == 1) {
                m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "no select beauty , goto toggle render", null);
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                j jVar = new j(n0Var, surface, null);
                this.f356577d = 2;
                if (kotlinx.coroutines.l.g(f3Var, jVar, this) == aVar) {
                    return aVar;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
