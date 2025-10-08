package i92;

import bv4.m;
import di5.p;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.n0;
import rw.u;
import rw.w;
import vh5.l;
import wq4.tx3;
import wq4.ux3;

/* loaded from: classes2.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f268575d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ux3 f268576e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ux3 ux3Var, Continuation continuation) {
        super(2, continuation);
        this.f268576e = ux3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f268576e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        tx3 tx3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f268575d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedList list = this.f268576e.getList(4);
            if (list != null && (tx3Var = (tx3) n0.X(list)) != null) {
                m mVarC = bv4.n0.c(u.class);
                o.f(mVarC, "getService(...)");
                w wVarE5 = u.e5((u) mVarC, null, 1, null);
                String string = tx3Var.getString(1);
                String string2 = tx3Var.getString(2);
                this.f268575d = 1;
                if (w.u9(wVarE5, string, true, string2, 0, 0, null, null, this, 120, null) == aVar) {
                    return aVar;
                }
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
