package s72;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.bs0;

/* loaded from: classes2.dex */
public final class o5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e6 f353194d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(e6 e6Var, Continuation continuation) {
        super(2, continuation);
        this.f353194d = e6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o5(this.f353194d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList list;
        u72.m mVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        e6 e6Var = this.f353194d;
        bs0 bs0Var = e6Var.f352913f;
        if (bs0Var == null || (list = bs0Var.getList(2)) == null || (mVar = e6Var.f352914g) == null) {
            return null;
        }
        mVar.b(list);
        return oh5.f0.f319900a;
    }
}
