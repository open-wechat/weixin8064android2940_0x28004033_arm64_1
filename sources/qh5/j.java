package qh5;

import java.util.ConcurrentModificationException;

/* loaded from: classes14.dex */
public abstract class j {

    /* renamed from: d, reason: collision with root package name */
    public final m f337160d;

    /* renamed from: e, reason: collision with root package name */
    public int f337161e;

    /* renamed from: f, reason: collision with root package name */
    public int f337162f;

    /* renamed from: g, reason: collision with root package name */
    public int f337163g;

    public j(m map) {
        kotlin.jvm.internal.o.g(map, "map");
        this.f337160d = map;
        this.f337162f = -1;
        this.f337163g = map.f337172n;
        c();
    }

    public final void b() {
        if (this.f337160d.f337172n != this.f337163g) {
            throw new ConcurrentModificationException();
        }
    }

    public final void c() {
        while (true) {
            int i16 = this.f337161e;
            m mVar = this.f337160d;
            if (i16 >= mVar.f337170i || mVar.f337167f[i16] >= 0) {
                return;
            } else {
                this.f337161e = i16 + 1;
            }
        }
    }

    public final boolean hasNext() {
        return this.f337161e < this.f337160d.f337170i;
    }

    public final void remove() {
        b();
        if (!(this.f337162f != -1)) {
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
        m mVar = this.f337160d;
        mVar.c();
        mVar.k(this.f337162f);
        this.f337162f = -1;
        this.f337163g = mVar.f337172n;
    }
}
