package jm2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public final class j1 implements pj0.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f281118a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f281119b;

    public j1(m1 m1Var, r rVar) {
        this.f281118a = m1Var;
        this.f281119b = rVar;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) {
        ArrayList<r> arrayList;
        p1 task = (p1) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        g1 g1Var = m1.f281150g;
        m2.j("Finder.FinderLikeActionMgr", "task callback " + status, null);
        pj0.u uVar = pj0.u.f327774f;
        m1 m1Var = this.f281118a;
        if (status != uVar) {
            if (task.f281171g) {
                m1Var.f281153b.add(task.f281170f);
            }
            x3.l(m1Var.f281157f);
            x3.i(m1Var.f281157f, a.f281041a);
            return;
        }
        m1Var.getClass();
        r rVar = this.f281119b;
        boolean z16 = rVar instanceof f1;
        ConcurrentLinkedQueue concurrentLinkedQueue = m1Var.f281153b;
        if (z16) {
            arrayList = new ArrayList();
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                r rVar2 = (r) next;
                if ((rVar2 instanceof f1 ? (f1) rVar2 : null) != null && rVar.f281177c > rVar2.f281177c) {
                    arrayList.add(next);
                }
            }
        } else if (rVar instanceof v1) {
            arrayList = new ArrayList();
            Iterator it5 = concurrentLinkedQueue.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                r rVar3 = (r) next2;
                v1 v1Var = rVar3 instanceof v1 ? (v1) rVar3 : null;
                if (v1Var != null && v1Var.f281212f.y0() == ((v1) rVar3).f281212f.y0() && rVar.f281177c > rVar3.f281177c) {
                    arrayList.add(next2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            for (r rVar4 : arrayList) {
                m2.j("Finder.FinderLikeActionMgr", "drop action now action " + rVar + ' ' + rVar4, null);
                concurrentLinkedQueue.remove(rVar4);
            }
        }
        m1Var.p();
    }
}
