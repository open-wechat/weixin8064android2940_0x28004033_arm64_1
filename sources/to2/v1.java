package to2;

import android.util.LongSparseArray;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import fk2.f3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import sf2.j5;
import wq4.al2;
import wq4.js2;

/* loaded from: classes2.dex */
public final class v1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f366389a;

    /* renamed from: b, reason: collision with root package name */
    public final LongSparseArray f366390b = new LongSparseArray();

    /* renamed from: c, reason: collision with root package name */
    public final LongSparseArray f366391c = new LongSparseArray();

    /* renamed from: d, reason: collision with root package name */
    public final Object f366392d = new Object();

    public v1(int i16) {
        this.f366389a = i16;
    }

    public final void a() {
        LinkedList linkedList = new LinkedList();
        al2 al2Var = new al2();
        al2Var.set(5, Integer.valueOf(((f3) bv4.n0.c(f3.class)).Jg(this.f366389a)));
        synchronized (this.f366392d) {
            LongSparseArray longSparseArrayP = ah0.v.p(this.f366391c, new u1(this));
            int size = longSparseArrayP.size();
            for (int i16 = 0; i16 < size; i16++) {
                long jKeyAt = longSparseArrayP.keyAt(i16);
                String str = (String) longSparseArrayP.valueAt(i16);
                js2 js2Var = new js2();
                js2Var.set(0, Long.valueOf(jKeyAt));
                js2Var.set(1, str);
                js2Var.set(2, Integer.valueOf(this.f366389a));
                js2Var.set(3, ((f3) bv4.n0.c(f3.class)).Md(js2Var.getLong(0), al2Var.getInteger(5)));
                linkedList.add(js2Var);
            }
            if (this.f366391c.size() > 0) {
                this.f366391c.clear();
            }
        }
        if (!linkedList.isEmpty()) {
            StringBuilder sb6 = new StringBuilder("[checkReport] tabType=");
            sb6.append(this.f366389a);
            sb6.append(", begin to report unread... ");
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(ah0.v.t(((js2) it.next()).getLong(0)));
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.TabStreamUnreadVM", sb6.toString(), null);
            new g32.f(linkedList, al2Var).j();
        }
    }

    public final v1 b(List readList) {
        kotlin.jvm.internal.o.g(readList, "readList");
        synchronized (this.f366392d) {
            Iterator it = readList.iterator();
            while (it.hasNext()) {
                j5 j5Var = (j5) it.next();
                if (this.f366390b.indexOfKey(j5Var.getItemId()) < 0) {
                    this.f366390b.append(j5Var.getItemId(), j5Var instanceof BaseFinderFeed ? ((BaseFinderFeed) j5Var).getFeedObject().getObjectNonceId() : "");
                }
            }
        }
        return this;
    }

    public final boolean c(long j16) {
        return this.f366390b.indexOfKey(j16) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v1) && this.f366389a == ((v1) obj).f366389a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f366389a);
    }

    public String toString() {
        return "TabStreamCollector(tabType=" + this.f366389a + ')';
    }
}
