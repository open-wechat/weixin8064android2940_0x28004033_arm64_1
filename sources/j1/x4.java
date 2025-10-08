package j1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class x4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f275852d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f275853e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ th5.l f275854f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.j f275855g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(th5.l lVar, kotlinx.coroutines.flow.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f275854f = lVar;
        this.f275855g = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        x4 x4Var = new x4(this.f275854f, this.f275855g, continuation);
        x4Var.f275853e = obj;
        return x4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x4) create((e3) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f275852d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e3 e3Var = (e3) this.f275853e;
            th5.m mVar = th5.m.f364638d;
            th5.l lVar = this.f275854f;
            boolean zB = kotlin.jvm.internal.o.b(lVar, mVar);
            kotlinx.coroutines.flow.j jVar = this.f275855g;
            if (zB) {
                u4 u4Var = new u4(e3Var);
                this.f275852d = 1;
                if (jVar.a(u4Var, this) == aVar) {
                    return aVar;
                }
            } else {
                w4 w4Var = new w4(jVar, e3Var, null);
                this.f275852d = 2;
                if (kotlinx.coroutines.l.g(lVar, w4Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
