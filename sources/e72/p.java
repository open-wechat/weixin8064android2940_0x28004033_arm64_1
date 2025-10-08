package e72;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.g0;
import ph5.n0;
import x52.nl;
import zd2.v0;

/* loaded from: classes3.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ r f219539d;

    /* renamed from: e */
    public final /* synthetic */ String f219540e;

    /* renamed from: f */
    public final /* synthetic */ boolean f219541f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f219539d = rVar;
        this.f219540e = str;
        this.f219541f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f219539d, this.f219540e, this.f219541f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r rVar = this.f219539d;
        String str = rVar.f219543m;
        StringBuilder sb6 = new StringBuilder("[calculateFoldedState-");
        String str2 = this.f219540e;
        sb6.append(str2);
        sb6.append("] enter");
        m2.j(str, sb6.toString(), null);
        LinkedList linkedList = rVar.f219546p;
        String strN3 = rVar.N3(linkedList);
        linkedList.clear();
        LinkedList linkedList2 = rVar.f219545o;
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((h) next).g() || ((Boolean) nl.I6.p()).booleanValue()) {
                arrayList.add(next);
            }
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList != null) {
            LinkedList linkedList3 = new LinkedList();
            linkedList3.addAll(arrayList);
            if (linkedList3.size() > 1) {
                g0.t(linkedList3, new q(rVar));
            }
            linkedList.addAll(linkedList3);
        }
        String strN32 = rVar.N3(linkedList);
        boolean z16 = !kotlin.jvm.internal.o.b(strN3, strN32);
        if (z16) {
            m2.j(rVar.f219543m, "[initBtnList-" + str2 + "] visibleEntranceBtnList oldMd5 = " + strN3 + ", newMd5 = " + strN32, null);
        }
        f0 f0Var = f0.f319900a;
        if (!z16 && !this.f219541f) {
            return f0Var;
        }
        LinkedList linkedList4 = rVar.f219545o;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : linkedList4) {
            if (!((h) obj2).g()) {
                arrayList2.add(obj2);
            }
        }
        if (!(!arrayList2.isEmpty())) {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            m2.j(rVar.f219543m, "[checkUnableEntrances] unable list = ".concat(rVar.N3(arrayList2)), null);
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                ((h) it5.next()).e();
            }
        }
        rVar.f219548r.clear();
        rVar.f219547q.clear();
        int size = rVar.f219546p.size();
        int i16 = rVar.f219544n;
        boolean z17 = size > i16;
        rVar.f219548r.addAll(n0.I0(rVar.f219546p, i16));
        if (z17) {
            LinkedList linkedList5 = rVar.f219547q;
            LinkedList linkedList6 = rVar.f219546p;
            linkedList5.addAll(n0.J0(linkedList6, linkedList6.size() - rVar.f219544n));
        }
        LinkedList linkedList7 = rVar.f219547q;
        ArrayList<i> arrayList3 = new ArrayList();
        for (Object obj3 : linkedList7) {
            if (obj3 instanceof i) {
                arrayList3.add(obj3);
            }
        }
        LinkedList linkedList8 = rVar.f219548r;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : linkedList8) {
            if (obj4 instanceof j) {
                arrayList4.add(obj4);
            }
        }
        LinkedList linkedList9 = new LinkedList(arrayList4);
        for (i iVar : arrayList3) {
            rVar.f219547q.remove(iVar);
            rVar.f219548r.addLast(iVar);
            j jVar = (j) n0.i0(linkedList9);
            if (jVar != null) {
                rVar.f219547q.add(jVar);
            }
        }
        m2.j(rVar.f219543m, "[calculateFoldedState-" + str2 + "] visibleMd5=" + rVar.N3(rVar.f219546p) + ", outerMd5=" + rVar.N3(rVar.f219548r) + ", foldMd5=" + rVar.N3(rVar.f219547q), null);
        Iterator it6 = rVar.f219548r.iterator();
        while (it6.hasNext()) {
            ((h) it6.next()).c();
        }
        Iterator it7 = rVar.f219547q.iterator();
        while (it7.hasNext()) {
            ((h) it7.next()).e();
        }
        ((v0) rVar.business(v0.class)).A2.postValue(Boolean.TRUE);
        return f0Var;
    }
}
