package qb2;

import android.util.SparseArray;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public final class i9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f334489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p9 f334490e;

    public i9(boolean z16, p9 p9Var) {
        this.f334489d = z16;
        this.f334490e = p9Var;
    }

    public static final boolean a(int i16, List list) {
        Iterator it = list.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            if (((Number) it.next()).intValue() == i16) {
                z16 = true;
            }
        }
        return z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("release force:");
        boolean z16 = this.f334489d;
        sb6.append(z16);
        sb6.append(" before ");
        p9 p9Var = this.f334490e;
        sb6.append(p9Var.c());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", sb6.toString(), null);
        p9Var.f334793h.removeCallbacks(p9Var.f334794i);
        if (!(!p9Var.f334791f.isEmpty()) || z16) {
            p9Var.f334792g = null;
            p9Var.f334786a.clear();
            Iterator it = p9Var.f334787b.values().iterator();
            while (it.hasNext()) {
                qp2.j jVar = ((x8) it.next()).f335119i;
                if (jVar != null) {
                    jVar.e();
                }
            }
            ((ConcurrentHashMap) p9Var.f334788c).clear();
            p9Var.f334787b.clear();
            p9Var.f334789d.clear();
            ((LinkedList) p9Var.f334790e).clear();
            ((LinkedList) p9Var.f334791f).clear();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "releaseAll after ".concat(p9Var.c()), null);
            return;
        }
        List list = p9Var.f334791f;
        ph5.h0.z(p9Var.f334786a, new g9(list));
        Iterator it5 = p9Var.f334787b.entrySet().iterator();
        while (it5.hasNext()) {
            Map.Entry entry = (Map.Entry) it5.next();
            if (!a(((x8) entry.getValue()).f335114d, list)) {
                qp2.j jVar2 = ((x8) entry.getValue()).f335119i;
                if (jVar2 != null) {
                    jVar2.e();
                }
                it5.remove();
            }
        }
        LinkedList linkedList = new LinkedList();
        SparseArray sparseArray = p9Var.f334789d;
        int size = sparseArray.size();
        for (int i16 = 0; i16 < size; i16++) {
            int iKeyAt = sparseArray.keyAt(i16);
            if (!a(iKeyAt, list)) {
                linkedList.add(Integer.valueOf(iKeyAt));
            }
        }
        Iterator it6 = linkedList.iterator();
        while (it6.hasNext()) {
            sparseArray.remove(((Number) it6.next()).intValue());
        }
        ph5.h0.A(p9Var.f334790e, new h9(list));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "releaseIgnoreCmdId after ".concat(p9Var.c()), null);
    }
}
