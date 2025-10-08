package as2;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f9010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f9011e;

    public z0(List list, l1 l1Var) {
        this.f9010d = list;
        this.f9011e = l1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        Iterator it = ph5.n0.v0(this.f9010d).iterator();
        while (it.hasNext()) {
            this.f9011e.g((yr2.c) it.next(), false);
        }
    }
}
