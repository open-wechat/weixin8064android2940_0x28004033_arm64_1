package hi2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w0 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f261897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f261898e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f261899f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(a1 a1Var, a0 a0Var, Continuation continuation) {
        super(1, continuation);
        this.f261898e = a1Var;
        this.f261899f = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new w0(this.f261898e, this.f261899f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((w0) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261897d;
        a1 a1Var = this.f261898e;
        a0 a0Var = this.f261899f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v0 v0Var = new v0(a0Var);
            g0 g0Var = a1.f261753r;
            a1Var.getClass();
            r1 r1Var = new r1(v0Var, null, null, 2, null);
            this.f261897d = 1;
            obj = iq1.l.j(r1Var, false, this, 1, null);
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
        e1 e1Var = (e1) obj;
        boolean z16 = e1Var instanceof a;
        if (z16) {
            c cVar = a0Var instanceof c ? (c) a0Var : null;
            if (cVar != null) {
                a aVar2 = z16 ? (a) e1Var : null;
                cVar.f261782d = aVar2 != null ? aVar2.f261747e : null;
            }
        }
        v vVar = new v(e1Var, null, 2, null);
        this.f261897d = 2;
        if (a1Var.G3(vVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
