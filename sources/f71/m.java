package f71;

import android.os.ConditionVariable;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

/* loaded from: classes8.dex */
public class m implements b {

    /* renamed from: a, reason: collision with root package name */
    public long f226211a;

    /* renamed from: b, reason: collision with root package name */
    public final r6 f226212b;

    /* renamed from: c, reason: collision with root package name */
    public final g f226213c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f226214d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f226215e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f226216f = new HashMap();

    public m(r6 r6Var, g gVar) {
        this.f226212b = r6Var;
        this.f226213c = gVar;
        ConditionVariable conditionVariable = new ConditionVariable();
        new l(this, conditionVariable).start();
        conditionVariable.block();
    }

    public static void a(m mVar) throws NumberFormatException {
        r6 r6Var = mVar.f226212b;
        if (!r6Var.m()) {
            r6Var.H();
        }
        r6[] r6VarArrE = r6Var.E();
        if (r6VarArrE == null) {
            return;
        }
        for (r6 r6Var2 : r6VarArrE) {
            if (r6Var2.z() == 0) {
                r6Var2.l();
            } else {
                i iVarB = i.b(r6Var2);
                if (iVarB == null) {
                    r6Var2.l();
                } else if (!mVar.b(iVarB)) {
                    j71.g.p(3, "SimpleCache", "remove duplicated span " + iVarB.f226204m, null);
                    mVar.f(iVarB);
                }
            }
        }
    }

    public final boolean b(i iVar) {
        HashMap map = this.f226215e;
        TreeSet treeSet = (TreeSet) map.get(iVar.f226198d);
        String str = iVar.f226198d;
        if (treeSet == null) {
            treeSet = new TreeSet();
            map.put(str, treeSet);
        }
        boolean zAdd = treeSet.add(iVar);
        long j16 = this.f226211a;
        long j17 = iVar.f226200f;
        this.f226211a = j16 + j17;
        ArrayList arrayList = (ArrayList) this.f226216f.get(str);
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                k kVar = (k) ((a) arrayList.get(size));
                kVar.f226207e.add(iVar);
                kVar.f226208f += j17;
                kVar.a(this, 0L);
            }
        }
        k kVar2 = (k) this.f226213c;
        kVar2.f226207e.add(iVar);
        kVar2.f226208f += j17;
        kVar2.a(this, 0L);
        return zAdd;
    }

    public synchronized NavigableSet c(String str) {
        TreeSet treeSet;
        treeSet = (TreeSet) this.f226215e.get(str);
        return treeSet == null ? null : new TreeSet((SortedSet) treeSet);
    }

    public final i d(i iVar) {
        String str = iVar.f226198d;
        TreeSet treeSet = (TreeSet) this.f226215e.get(str);
        long j16 = iVar.f226199e;
        if (treeSet == null) {
            return new i(str, j16, -1L, -1L, h71.b.f259553c, false, -1L, null);
        }
        i iVar2 = (i) treeSet.floor(iVar);
        if (iVar2 != null) {
            long j17 = iVar2.f226199e;
            if (j17 <= j16 && j16 < j17 + iVar2.f226200f) {
                if (iVar2.f226204m.m()) {
                    return iVar2;
                }
                g();
                return d(iVar);
            }
        }
        i iVar3 = (i) treeSet.ceiling(iVar);
        if (iVar3 == null) {
            return new i(str, j16, -1L, -1L, h71.b.f259553c, false, -1L, null);
        }
        long j18 = iVar.f226199e;
        return new i(str, j18, iVar3.f226199e - j18, -1L, h71.b.f259553c, false, -1L, null);
    }

    public final void e(i iVar) {
        ArrayList arrayList = (ArrayList) this.f226216f.get(iVar.f226198d);
        long j16 = iVar.f226200f;
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                k kVar = (k) ((a) arrayList.get(size));
                kVar.f226207e.remove(iVar);
                kVar.f226208f -= j16;
            }
        }
        k kVar2 = (k) this.f226213c;
        kVar2.f226207e.remove(iVar);
        kVar2.f226208f -= j16;
    }

    public synchronized void f(i iVar) {
        TreeSet treeSet = (TreeSet) this.f226215e.get(iVar.f226198d);
        this.f226211a -= iVar.f226200f;
        iVar.f226204m.l();
        if (treeSet == null || treeSet.isEmpty()) {
            this.f226215e.remove(iVar.f226198d);
        }
        e(iVar);
    }

    public final void g() {
        Iterator it = this.f226215e.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it5 = ((TreeSet) ((Map.Entry) it.next()).getValue()).iterator();
            boolean z16 = true;
            while (it5.hasNext()) {
                i iVar = (i) it5.next();
                if (iVar.f226204m.m()) {
                    z16 = false;
                } else {
                    it5.remove();
                    if (iVar.f226203i) {
                        this.f226211a -= iVar.f226200f;
                    }
                    e(iVar);
                }
            }
            if (z16) {
                it.remove();
            }
        }
    }
}
