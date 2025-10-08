package dh5;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class a implements Iterable, Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f211596d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public int f211597e = 0;

    public final void d() {
        Iterator it = this.f211596d.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference == null || weakReference.get() == null) {
                it.remove();
            }
        }
    }

    public final void e(Object obj) {
        if (obj == null) {
            return;
        }
        d();
        Iterator it = this.f211596d.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() == obj) {
                it.remove();
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f211597e < this.f211596d.size();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        d();
        this.f211597e = 0;
        return this;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        while (true) {
            int i16 = this.f211597e;
            ArrayList arrayList = this.f211596d;
            if (i16 >= arrayList.size()) {
                return null;
            }
            int i17 = this.f211597e;
            this.f211597e = i17 + 1;
            WeakReference weakReference = (WeakReference) arrayList.get(i17);
            if (weakReference != null && (obj = weakReference.get()) != null) {
                return obj;
            }
        }
    }
}
