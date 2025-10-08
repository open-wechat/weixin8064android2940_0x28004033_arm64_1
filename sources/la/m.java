package la;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes14.dex */
public abstract class m extends ReentrantLock {

    /* renamed from: m */
    public static final /* synthetic */ int f296946m = 0;

    /* renamed from: d */
    public final z f296947d;

    /* renamed from: e */
    public volatile int f296948e;

    /* renamed from: f */
    public int f296949f;

    /* renamed from: g */
    public int f296950g;

    /* renamed from: h */
    public volatile AtomicReferenceArray f296951h;

    /* renamed from: i */
    public final AtomicInteger f296952i = new AtomicInteger();

    public m(z zVar, int i16, int i17) {
        this.f296947d = zVar;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(i16);
        int length = (atomicReferenceArray.length() * 3) / 4;
        this.f296950g = length;
        if (length == i17) {
            this.f296950g = length + 1;
        }
        this.f296951h = atomicReferenceArray;
    }

    public void a(ReferenceQueue referenceQueue) {
        int i16 = 0;
        do {
            Object objPoll = referenceQueue.poll();
            if (objPoll == null) {
                return;
            }
            w wVar = (w) objPoll;
            z zVar = this.f296947d;
            zVar.getClass();
            h hVarB = wVar.b();
            int iC = hVarB.c();
            m mVarC = zVar.c(iC);
            Object key = hVarB.getKey();
            mVarC.lock();
            try {
                AtomicReferenceArray atomicReferenceArray = mVarC.f296951h;
                int length = (atomicReferenceArray.length() - 1) & iC;
                h hVar = (h) atomicReferenceArray.get(length);
                h hVarB2 = hVar;
                while (true) {
                    if (hVarB2 == null) {
                        break;
                    }
                    Object key2 = hVarB2.getKey();
                    if (hVarB2.c() != iC || key2 == null || !mVarC.f296947d.f296968h.c(key, key2)) {
                        hVarB2 = hVarB2.b();
                    } else if (((v) hVarB2).a() == wVar) {
                        mVarC.f296949f++;
                        h hVarH = mVarC.h(hVar, hVarB2);
                        int i17 = mVarC.f296948e - 1;
                        atomicReferenceArray.set(length, hVarH);
                        mVarC.f296948e = i17;
                    }
                }
                mVarC.unlock();
                i16++;
            } catch (Throwable th6) {
                mVarC.unlock();
                throw th6;
            }
        } while (i16 != 16);
    }

    public void b() {
        AtomicReferenceArray atomicReferenceArray = this.f296951h;
        int length = atomicReferenceArray.length();
        if (length >= 1073741824) {
            return;
        }
        int i16 = this.f296948e;
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length << 1);
        this.f296950g = (atomicReferenceArray2.length() * 3) / 4;
        int length2 = atomicReferenceArray2.length() - 1;
        for (int i17 = 0; i17 < length; i17++) {
            h hVarB = (h) atomicReferenceArray.get(i17);
            if (hVarB != null) {
                h hVarB2 = hVarB.b();
                int iC = hVarB.c() & length2;
                if (hVarB2 == null) {
                    atomicReferenceArray2.set(iC, hVarB);
                } else {
                    h hVar = hVarB;
                    while (hVarB2 != null) {
                        int iC2 = hVarB2.c() & length2;
                        if (iC2 != iC) {
                            hVar = hVarB2;
                            iC = iC2;
                        }
                        hVarB2 = hVarB2.b();
                    }
                    atomicReferenceArray2.set(iC, hVar);
                    while (hVarB != hVar) {
                        int iC3 = hVarB.c() & length2;
                        h hVarE = this.f296947d.f296969i.e(j(), hVarB, (h) atomicReferenceArray2.get(iC3));
                        if (hVarE != null) {
                            atomicReferenceArray2.set(iC3, hVarE);
                        } else {
                            i16--;
                        }
                        hVarB = hVarB.b();
                    }
                }
            }
        }
        this.f296951h = atomicReferenceArray2;
        this.f296948e = i16;
    }

    public h c(Object obj, int i16) {
        if (this.f296948e != 0) {
            for (h hVarB = (h) this.f296951h.get((r0.length() - 1) & i16); hVarB != null; hVarB = hVarB.b()) {
                if (hVarB.c() == i16) {
                    Object key = hVarB.getKey();
                    if (key == null) {
                        l();
                    } else if (this.f296947d.f296968h.c(obj, key)) {
                        return hVarB;
                    }
                }
            }
        }
        return null;
    }

    public abstract void d();

    public abstract void e();

    public void f() {
        if ((this.f296952i.incrementAndGet() & 63) == 0) {
            i();
        }
    }

    public Object g(Object obj, int i16, Object obj2, boolean z16) {
        lock();
        try {
            i();
            int i17 = this.f296948e + 1;
            if (i17 > this.f296950g) {
                b();
                i17 = this.f296948e + 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.f296951h;
            int length = (atomicReferenceArray.length() - 1) & i16;
            h hVar = (h) atomicReferenceArray.get(length);
            for (h hVarB = hVar; hVarB != null; hVarB = hVarB.b()) {
                Object key = hVarB.getKey();
                if (hVarB.c() == i16 && key != null && this.f296947d.f296968h.c(obj, key)) {
                    Object value = hVarB.getValue();
                    if (value == null) {
                        this.f296949f++;
                        k(hVarB, obj2);
                        this.f296948e = this.f296948e;
                        return null;
                    }
                    if (z16) {
                        return value;
                    }
                    this.f296949f++;
                    k(hVarB, obj2);
                    return value;
                }
            }
            this.f296949f++;
            h hVarA = this.f296947d.f296969i.a(j(), obj, i16, hVar);
            k(hVarA, obj2);
            atomicReferenceArray.set(length, hVarA);
            this.f296948e = i17;
            return null;
        } finally {
            unlock();
        }
    }

    public h h(h hVar, h hVar2) {
        int i16 = this.f296948e;
        h hVarB = hVar2.b();
        while (hVar != hVar2) {
            h hVarE = this.f296947d.f296969i.e(j(), hVar, hVarB);
            if (hVarE != null) {
                hVarB = hVarE;
            } else {
                i16--;
            }
            hVar = hVar.b();
        }
        this.f296948e = i16;
        return hVarB;
    }

    public void i() {
        if (tryLock()) {
            try {
                e();
                this.f296952i.set(0);
            } finally {
                unlock();
            }
        }
    }

    public abstract m j();

    public void k(h hVar, Object obj) {
        this.f296947d.f296969i.d(j(), hVar, obj);
    }

    public void l() {
        if (tryLock()) {
            try {
                e();
            } finally {
                unlock();
            }
        }
    }
}
