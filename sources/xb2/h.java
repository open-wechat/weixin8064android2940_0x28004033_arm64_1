package xb2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.p22;
import wq4.uj2;

/* loaded from: classes3.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f422180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f422181e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m82.h hVar, Continuation continuation, p pVar) {
        super(2, continuation);
        this.f422180d = hVar;
        this.f422181e = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f422180d, continuation, this.f422181e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        uj2 uj2Var = (uj2) ((m82.i) this.f422180d).f303345b;
        p pVar = this.f422181e;
        pVar.f422201p = uj2Var;
        pVar.f422202q = System.currentTimeMillis();
        LinkedList list = uj2Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getContainer_list(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((p22) next).f406997e == 14) {
                break;
            }
        }
        p22 p22Var = (p22) next;
        if (p22Var != null) {
            pVar.f422204s = p22Var;
            if (pVar.o()) {
                pVar.B(p22Var);
            }
        }
        StringBuilder sb6 = new StringBuilder("#requestFinderLiveCloseNav good size=");
        LinkedList list2 = uj2Var.getList(1);
        sb6.append(list2 != null ? new Integer(list2.size()) : null);
        sb6.append(" isShowing: ");
        sb6.append(pVar.o());
        m2.j("LiveSquareGuidePanel", sb6.toString(), null);
        return f0.f319900a;
    }
}
