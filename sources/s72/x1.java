package s72;

import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.g21;

/* loaded from: classes3.dex */
public final class x1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f353461d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g21 f353462e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(b2 b2Var, g21 g21Var, Continuation continuation) {
        super(2, continuation);
        this.f353461d = b2Var;
        this.f353462e = g21Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x1(this.f353461d, this.f353462e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 x1Var = (x1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        g21 g21Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b2 b2Var = this.f353461d;
        Iterator it = b2Var.f369882d.f369885d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            g21Var = this.f353462e;
            if (!zHasNext) {
                break;
            }
            Object obj2 = (u42.c) it.next();
            u42.h hVar = obj2 instanceof u42.h ? (u42.h) obj2 : null;
            if (hVar != null) {
                hVar.c2(g21Var);
            }
        }
        for (Object obj3 : b2Var.f369882d.f369885d) {
            u42.h hVar2 = obj3 instanceof u42.h ? (u42.h) obj3 : null;
            if (hVar2 != null) {
                hVar2.onLiveMsg(g21Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
