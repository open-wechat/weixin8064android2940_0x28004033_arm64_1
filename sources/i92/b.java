package i92;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c0;
import vh5.l;
import wq4.ux3;

/* loaded from: classes2.dex */
public final class b extends l implements p {

    /* renamed from: d */
    public /* synthetic */ Object f268577d;

    public b(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b bVar = new b(continuation);
        bVar.f268577d = obj;
        return bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f268577d;
        int i16 = 0;
        int i17 = 4;
        for (Object obj2 : c.f268579b) {
            int i18 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            ux3 ux3Var = (ux3) obj2;
            if (i17 > 0) {
                kotlinx.coroutines.l.d(x0Var, null, null, new a(ux3Var, null), 3, null);
                i17--;
            }
            i16 = i18;
        }
        return f0.f319900a;
    }
}
