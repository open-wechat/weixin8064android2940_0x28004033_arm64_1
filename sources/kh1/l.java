package kh1;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f289478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f289479e;

    public l(List list, List list2) {
        this.f289478d = list;
        this.f289479e = list2;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        if (!this.f289478d.isEmpty()) {
            t.f289494d.a5(this.f289478d);
            Set set = t.f289496f;
            kotlin.jvm.internal.o.f(set, "access$getVolumeChangeListeners$p(...)");
            List list = this.f289478d;
            synchronized (set) {
                kotlin.jvm.internal.o.f(set, "access$getVolumeChangeListeners$p(...)");
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).a5(list);
                }
            }
        }
        if (!this.f289479e.isEmpty()) {
            t.f289494d.T4(this.f289479e);
            Set set2 = t.f289496f;
            kotlin.jvm.internal.o.f(set2, "access$getVolumeChangeListeners$p(...)");
            List list2 = this.f289479e;
            synchronized (set2) {
                kotlin.jvm.internal.o.f(set2, "access$getVolumeChangeListeners$p(...)");
                Iterator it5 = set2.iterator();
                while (it5.hasNext()) {
                    ((e) it5.next()).T4(list2);
                }
            }
        }
    }
}
