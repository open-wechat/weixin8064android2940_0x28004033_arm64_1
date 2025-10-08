package a1;

import j1.p4;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0.j0 f279f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u1 u1Var, v0.j0 j0Var, Continuation continuation) {
        super(2, continuation);
        this.f278e = u1Var;
        this.f279f = j0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f278e, this.f279f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f277d;
        u1 u1Var = this.f278e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) ((p4) u1Var.f324b.f377404d).getValue()).booleanValue();
                v0.o oVar = this.f279f;
                if (zBooleanValue) {
                    oVar = oVar instanceof v0.o1 ? (v0.o1) oVar : r.f310a;
                }
                v0.o oVar2 = oVar;
                v0.d dVar = u1Var.f324b;
                i3.m mVar = new i3.m(u1Var.f325c);
                this.f277d = 1;
                if (v0.d.b(dVar, mVar, oVar2, null, null, this, 12, null) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ((p4) u1Var.f326d).setValue(Boolean.FALSE);
        } catch (CancellationException unused) {
        }
        return oh5.f0.f319900a;
    }
}
