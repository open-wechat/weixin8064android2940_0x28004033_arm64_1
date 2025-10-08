package b1;

import j1.p4;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f10743d;

    /* renamed from: e */
    public final /* synthetic */ l2 f10744e;

    /* renamed from: f */
    public final /* synthetic */ v0.j0 f10745f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(l2 l2Var, v0.j0 j0Var, Continuation continuation) {
        super(2, continuation);
        this.f10744e = l2Var;
        this.f10745f = j0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f10744e, this.f10745f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f10743d;
        l2 l2Var = this.f10744e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) ((p4) l2Var.f10736b.f377404d).getValue()).booleanValue();
                v0.o oVar = this.f10745f;
                if (zBooleanValue) {
                    oVar = oVar instanceof v0.o1 ? (v0.o1) oVar : p.f10766a;
                }
                v0.o oVar2 = oVar;
                v0.d dVar = l2Var.f10736b;
                i3.m mVar = new i3.m(l2Var.f10737c);
                this.f10743d = 1;
                if (v0.d.b(dVar, mVar, oVar2, null, null, this, 12, null) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ((p4) l2Var.f10738d).setValue(Boolean.FALSE);
        } catch (CancellationException unused) {
        }
        return oh5.f0.f319900a;
    }
}
