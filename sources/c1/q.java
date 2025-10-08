package c1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import o2.z;
import oh5.f0;

/* loaded from: classes12.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f19008d;

    /* renamed from: e */
    public /* synthetic */ Object f19009e;

    /* renamed from: f */
    public final /* synthetic */ r f19010f;

    /* renamed from: g */
    public final /* synthetic */ z1.g f19011g;

    /* renamed from: h */
    public final /* synthetic */ z f19012h;

    /* renamed from: i */
    public final /* synthetic */ z1.g f19013i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, z1.g gVar, z zVar, z1.g gVar2, Continuation continuation) {
        super(2, continuation);
        this.f19010f = rVar;
        this.f19011g = gVar;
        this.f19012h = zVar;
        this.f19013i = gVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q qVar = new q(this.f19010f, this.f19011g, this.f19012h, this.f19013i, continuation);
        qVar.f19009e = obj;
        return qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f19008d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f19009e;
            r rVar = this.f19010f;
            kotlinx.coroutines.l.d(x0Var, null, null, new p(rVar, this.f19013i, null), 3, null);
            e eVar = rVar.f18980e;
            if (eVar == null) {
                eVar = rVar.f18979d;
            }
            this.f19008d = 1;
            if (eVar.a(this.f19011g, this.f19012h, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
