package cb1;

import android.util.SparseArray;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.r3;

/* loaded from: classes8.dex */
public final class m0 implements kotlinx.coroutines.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f21615d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f21616e = new SparseArray();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f21617f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public j0 f21618g;

    /* renamed from: h, reason: collision with root package name */
    public kotlinx.coroutines.q2 f21619h;

    public void a(e2 consume) {
        kotlin.jvm.internal.o.g(consume, "consume");
        Iterator it = consume.c().iterator();
        while (it.hasNext()) {
            this.f21616e.put(((Number) it.next()).intValue(), consume);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb1.m0.b():void");
    }

    public void c(j0 event) {
        kotlin.jvm.internal.o.g(event, "event");
        StringBuilder sb6 = new StringBuilder("enqueue eventType ");
        int i16 = event.f21565a;
        sb6.append(i16);
        sb6.append(" priority ");
        sb6.append(event.f21567c);
        sb6.append(" type ");
        sb6.append(event.f21569e);
        sb6.append("  targetState ");
        sb6.append(event.f21566b);
        com.tencent.mm.sdk.platformtools.m2.j("CapsuleAnimatorEventDispatcher", sb6.toString(), null);
        if (this.f21616e.get(i16) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("CapsuleAnimatorEventDispatcher", "enqueue but no consumer,ignore", null);
        } else {
            zc1.k0.b(new l0(event, this));
        }
    }

    public final boolean d(LinkedList linkedList, j0 j0Var) {
        if (!p0.a(j0Var, (j0) linkedList.peekFirst())) {
            return false;
        }
        if (!linkedList.isEmpty()) {
            Iterator it = linkedList.iterator();
            LinkedList linkedList2 = null;
            while (it.hasNext()) {
                j0 j0Var2 = (j0) it.next();
                if (j0Var2.f21567c != j0Var.f21567c) {
                    if (linkedList2 == null) {
                        linkedList2 = new LinkedList();
                    }
                    linkedList2.add(j0Var2);
                }
            }
            if (linkedList2 != null) {
                linkedList.removeAll(linkedList2);
            }
        }
        linkedList.addLast(j0Var);
        return true;
    }

    public final void e(j0 j0Var, j0 j0Var2) {
        this.f21618g = null;
        if (j0Var.f21565a != 1) {
            this.f21615d.remove(j0Var);
        }
        j0Var.f21572h = 4;
        SparseArray sparseArray = this.f21616e;
        e2 e2Var = (e2) sparseArray.get(j0Var.f21565a);
        if (e2Var != null && e2Var.d(j0Var) && e2Var.isShow()) {
            this.f21618g = j0Var;
            com.tencent.mm.sdk.platformtools.m2.j("CapsuleAnimatorEventDispatcher", "adjustCurrentEvent currentEvent " + this.f21618g, null);
        }
        if (j0Var2 != null) {
            j0Var2.f21572h = 4;
            e2 e2Var2 = (e2) sparseArray.get(j0Var2.f21565a);
            if (e2Var2 != null && e2Var2.d(j0Var2) && e2Var2.isShow()) {
                this.f21618g = j0Var2;
                com.tencent.mm.sdk.platformtools.m2.j("CapsuleAnimatorEventDispatcher", "adjustCurrentEvent stay last currentEvent " + this.f21618g, null);
            }
        }
        b();
    }

    @Override // kotlinx.coroutines.x0
    /* renamed from: getCoroutineContext */
    public th5.l getF7257e() {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        kotlinx.coroutines.q2 q2VarA = this.f21619h;
        if (q2VarA == null) {
            q2VarA = r3.a(null, 1, null);
        }
        this.f21619h = q2VarA;
        return f3Var.plus(q2VarA);
    }
}
