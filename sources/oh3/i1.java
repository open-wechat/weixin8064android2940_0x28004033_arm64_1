package oh3;

import android.database.Cursor;
import android.os.SystemClock;
import android.util.SparseArray;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class i1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k1 f319712d;

    public i1(k1 k1Var) {
        this.f319712d = k1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        k1 k1Var = this.f319712d;
        if (k1Var.f319727a && System.currentTimeMillis() - k1Var.f319732f < 60000) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgBaseService", "is working, return", null);
            return;
        }
        k1Var.f319732f = System.currentTimeMillis();
        LinkedList linkedList = k1Var.f319731e;
        boolean zIsEmpty = linkedList.isEmpty();
        SparseArray sparseArray = k1Var.f319730d;
        int i16 = k1Var.f319728b;
        int i17 = k1Var.f319729c;
        if (zIsEmpty) {
            t1 t1Var = (t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia();
            t1Var.getClass();
            LinkedList<mh3.s> linkedList2 = new LinkedList();
            Cursor cursorA = t1Var.f319833d.a("SELECT * FROM RecordCDNInfo WHERE status != 3 AND status != 4 AND status != 2 AND status != -1", null, 2);
            if (cursorA != null) {
                while (cursorA.moveToNext()) {
                    mh3.y yVar = new mh3.y();
                    yVar.convertFrom(cursorA);
                    linkedList2.add(yVar);
                }
                cursorA.close();
            }
            linkedList2.size();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgCDNService", "get to do jobs, size %d", Integer.valueOf(linkedList2.size()));
            for (mh3.s sVar : linkedList2) {
                j1 j1Var = (j1) sparseArray.get(sVar.getKey());
                if (j1Var == null) {
                    sparseArray.put(sVar.getKey(), new j1(k1Var, null));
                } else if (j1Var.f319718b >= 0 || SystemClock.elapsedRealtime() - j1Var.f319717a >= i17) {
                    if (j1Var.f319718b < 0) {
                        j1Var.f319718b = i16;
                    }
                }
                sVar.getKey();
                if (!linkedList.contains(sVar)) {
                    linkedList.add(sVar);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgBaseService", "jobs list size is 0, new jobs list size[%d]", Integer.valueOf(linkedList.size()));
        }
        boolean z16 = false;
        if (linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgBaseService", "try to do job, but job list size is empty, return", null);
            linkedList.clear();
            sparseArray.clear();
            k1Var.f319727a = false;
            return;
        }
        mh3.s sVar2 = (mh3.s) linkedList.removeFirst();
        j1 j1Var2 = (j1) sparseArray.get(sVar2.getKey());
        if (j1Var2 == null) {
            j1Var2 = new j1(k1Var, null);
            sparseArray.put(sVar2.getKey(), j1Var2);
        }
        int i18 = j1Var2.f319718b - 1;
        j1Var2.f319718b = i18;
        if (i18 >= 0) {
            j1Var2.f319717a = SystemClock.elapsedRealtime();
            z16 = true;
        } else if (i17 <= SystemClock.elapsedRealtime() - j1Var2.f319717a) {
            j1Var2.f319718b = i16 - 1;
            j1Var2.f319717a = SystemClock.elapsedRealtime();
            z16 = true;
        }
        if (!z16) {
            k1Var.b();
            return;
        }
        k1Var.f319727a = true;
        p1 p1Var = (p1) k1Var;
        if (sVar2 instanceof mh3.y) {
            p1Var.c((mh3.y) sVar2, true);
        }
    }

    public String toString() {
        return super.toString() + "|tryDoJob";
    }
}
