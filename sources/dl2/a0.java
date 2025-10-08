package dl2;

import bv4.n0;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pd2;

/* loaded from: classes2.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f214802d;

    /* renamed from: e, reason: collision with root package name */
    public int f214803e;

    public a0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new a0((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f214803e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c0 c0Var = c0.f214813a;
            it = c0.f214816d.iterator();
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f214802d;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            pd2 pd2Var = (pd2) it.next();
            bv4.m mVarC = n0.c(rw.u.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            rw.w wVarE5 = rw.u.e5((rw.u) mVarC, null, 1, null);
            String string = pd2Var.getString(1);
            String string2 = pd2Var.getString(2);
            this.f214802d = it;
            this.f214803e = 1;
            if (rw.w.u9(wVarE5, string, false, string2, 0, 0, null, null, this, 122, null) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
