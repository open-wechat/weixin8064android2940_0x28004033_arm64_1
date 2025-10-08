package hr0;

import jr0.z7;
import js0.m7;
import js0.x6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import yq0.b3;

/* loaded from: classes6.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f264528d;

    /* renamed from: e */
    public /* synthetic */ Object f264529e;

    /* renamed from: f */
    public final /* synthetic */ c0 f264530f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f264530f = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        z zVar = new z(this.f264530f, continuation);
        zVar.f264529e = obj;
        return zVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((b3) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264528d;
        c0 c0Var = this.f264530f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b3 b3Var = (b3) this.f264529e;
            z7 z7Var = c0Var.f264416g;
            this.f264528d = 1;
            if (z7Var.n0(b3Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        b3 f65524f = c0Var.e().getF65524f();
        if (f65524f == null || (str = f65524f.f438476a) == null) {
            str = "";
        }
        m7 m7Var = (m7) l0Var;
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new x6(m7Var, str, null), 3, null);
        return oh5.f0.f319900a;
    }
}
