package ka2;

import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.il5;
import zd2.d4;

/* loaded from: classes3.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f287950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f287951e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(w wVar, Continuation continuation) {
        super(2, continuation);
        this.f287951e = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f287951e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f287950d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedList linkedList = new LinkedList();
            xd2.p pVarM3 = ((d4) this.f287951e.P0(d4.class)).M3();
            il5 il5Var = new il5();
            il5Var.set(0, pVarM3.f422719a);
            il5Var.set(2, Integer.valueOf(pVarM3.f422741w));
            linkedList.add(il5Var);
            List<xd2.p> list = ((d4) this.f287951e.P0(d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                for (xd2.p pVar : list) {
                    il5 il5Var2 = new il5();
                    il5Var2.set(0, pVar.f422719a);
                    il5Var2.set(1, pVar.f422724f);
                    il5Var2.set(2, Integer.valueOf(pVar.f422741w));
                    linkedList.add(il5Var2);
                }
            }
            w wVar = this.f287951e;
            this.f287950d = 1;
            if (wVar.H1(linkedList, false, this) == aVar) {
                return aVar;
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
