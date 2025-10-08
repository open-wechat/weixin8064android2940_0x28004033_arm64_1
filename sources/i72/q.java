package i72;

import com.tencent.mm.plugin.finder.live.view.kc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import zd2.d4;

/* loaded from: classes3.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f267893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.p f267894e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Continuation continuation, r0 r0Var, xd2.p pVar) {
        super(2, continuation);
        this.f267893d = r0Var;
        this.f267894e = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(continuation, this.f267893d, this.f267894e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q qVar = (q) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        List list;
        ArrayList arrayList;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kc kcVar = this.f267893d.f208501e;
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.t1 ? (com.tencent.mm.plugin.finder.live.view.t1) kcVar : null;
        if (t1Var != null) {
            aj0.c.e(t1Var, aj0.b.O4, null, 2, null);
        }
        r0 r0Var = this.f267893d;
        xd2.p pVar = this.f267894e;
        d4 d4Var = (d4) r0Var.business(d4.class);
        if (d4Var != null && (list = d4Var.f443698o) != null) {
            synchronized (list) {
                arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    boolean z16 = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    xd2.p pVar2 = (xd2.p) next;
                    if (!kotlin.jvm.internal.o.b(pVar2.f422719a, pVar.f422719a) && pVar2.f422726h) {
                        if (pVar2.f422730l == 7) {
                            z16 = true;
                        }
                    }
                    if (z16) {
                        arrayList.add(next);
                    }
                }
            }
            synchronized (arrayList) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    ((xd2.p) it5.next()).f422730l = 0;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
