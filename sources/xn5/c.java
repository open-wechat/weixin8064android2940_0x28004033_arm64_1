package xn5;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes14.dex */
public final class c extends a {

    /* renamed from: m, reason: collision with root package name */
    public static final Integer f425652m = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* renamed from: f, reason: collision with root package name */
    public final AtomicLong f425653f;

    /* renamed from: g, reason: collision with root package name */
    public long f425654g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicLong f425655h;

    /* renamed from: i, reason: collision with root package name */
    public final int f425656i;

    public c(int i16) {
        super(i16);
        this.f425653f = new AtomicLong();
        this.f425655h = new AtomicLong();
        this.f425656i = Math.min(i16 / 4, f425652m.intValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f425653f.get() == this.f425655h.get();
    }

    @Override // java.util.Queue
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray atomicReferenceArray = this.f425649d;
        AtomicLong atomicLong = this.f425653f;
        long j16 = atomicLong.get();
        int i16 = this.f425650e;
        int i17 = ((int) j16) & i16;
        if (j16 >= this.f425654g) {
            long j17 = this.f425656i + j16;
            if (atomicReferenceArray.get(i16 & ((int) j17)) == null) {
                this.f425654g = j17;
            } else if (atomicReferenceArray.get(i17) != null) {
                return false;
            }
        }
        atomicReferenceArray.lazySet(i17, obj);
        atomicLong.lazySet(j16 + 1);
        return true;
    }

    @Override // java.util.Queue
    public Object peek() {
        return this.f425649d.get(((int) this.f425655h.get()) & this.f425650e);
    }

    @Override // java.util.Queue
    public Object poll() {
        AtomicLong atomicLong = this.f425655h;
        long j16 = atomicLong.get();
        int i16 = ((int) j16) & this.f425650e;
        AtomicReferenceArray atomicReferenceArray = this.f425649d;
        Object obj = atomicReferenceArray.get(i16);
        if (obj == null) {
            return null;
        }
        atomicReferenceArray.lazySet(i16, null);
        atomicLong.lazySet(j16 + 1);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        AtomicLong atomicLong = this.f425655h;
        long j16 = atomicLong.get();
        while (true) {
            long j17 = this.f425653f.get();
            long j18 = atomicLong.get();
            if (j16 == j18) {
                return (int) (j17 - j18);
            }
            j16 = j18;
        }
    }
}
