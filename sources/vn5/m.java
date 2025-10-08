package vn5;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
public final class m extends rn5.q implements d0 {

    /* renamed from: g */
    public static final int f385150g;

    /* renamed from: h */
    public static final l f385151h;

    /* renamed from: i */
    public static final k f385152i;

    /* renamed from: e */
    public final ThreadFactory f385153e;

    /* renamed from: f */
    public final AtomicReference f385154f = new AtomicReference(f385152i);

    static {
        int iIntValue = Integer.getInteger("rx.scheduler.max-computation-threads", 0).intValue();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iIntValue <= 0 || iIntValue > iAvailableProcessors) {
            iIntValue = iAvailableProcessors;
        }
        f385150g = iIntValue;
        l lVar = new l(wn5.n.f394049e);
        f385151h = lVar;
        lVar.c();
        f385152i = new k(null, 0);
    }

    public m(ThreadFactory threadFactory) {
        this.f385153e = threadFactory;
        start();
    }

    @Override // rn5.q
    public rn5.p createWorker() {
        l lVar;
        k kVar = (k) this.f385154f.get();
        int i16 = kVar.f385142a;
        if (i16 == 0) {
            lVar = f385151h;
        } else {
            long j16 = kVar.f385144c;
            kVar.f385144c = 1 + j16;
            lVar = kVar.f385143b[(int) (j16 % i16)];
        }
        return new j(lVar);
    }

    @Override // vn5.d0
    public void shutdown() {
        k kVar;
        int i16;
        boolean z16;
        do {
            AtomicReference atomicReference = this.f385154f;
            kVar = (k) atomicReference.get();
            k kVar2 = f385152i;
            if (kVar == kVar2) {
                return;
            }
            while (true) {
                if (!atomicReference.compareAndSet(kVar, kVar2)) {
                    if (atomicReference.get() != kVar) {
                        z16 = false;
                        break;
                    }
                } else {
                    z16 = true;
                    break;
                }
            }
        } while (!z16);
        for (l lVar : kVar.f385143b) {
            lVar.c();
        }
    }

    @Override // vn5.d0
    public void start() {
        int i16;
        boolean z16;
        k kVar = new k(this.f385153e, f385150g);
        while (true) {
            AtomicReference atomicReference = this.f385154f;
            k kVar2 = f385152i;
            if (!atomicReference.compareAndSet(kVar2, kVar)) {
                if (atomicReference.get() != kVar2) {
                    z16 = false;
                    break;
                }
            } else {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        for (l lVar : kVar.f385143b) {
            lVar.c();
        }
    }
}
