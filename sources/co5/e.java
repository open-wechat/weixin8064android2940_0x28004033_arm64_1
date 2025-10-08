package co5;

import java.util.concurrent.atomic.AtomicReference;
import rn5.s;

/* loaded from: classes14.dex */
public final class e implements s {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f25600d = new AtomicReference(new d(false, new b()));

    public void a(s sVar) {
        boolean z16;
        if (sVar == null) {
            throw new IllegalArgumentException("Subscription can not be null");
        }
        AtomicReference atomicReference = this.f25600d;
        do {
            d dVar = (d) atomicReference.get();
            boolean z17 = dVar.f25598a;
            if (z17) {
                sVar.c();
                return;
            }
            d dVar2 = new d(z17, sVar);
            while (true) {
                if (atomicReference.compareAndSet(dVar, dVar2)) {
                    z16 = true;
                    break;
                } else if (atomicReference.get() != dVar) {
                    z16 = false;
                    break;
                }
            }
        } while (!z16);
    }

    @Override // rn5.s
    public boolean b() {
        return ((d) this.f25600d.get()).f25598a;
    }

    @Override // rn5.s
    public void c() {
        boolean z16;
        s sVar;
        AtomicReference atomicReference = this.f25600d;
        do {
            d dVar = (d) atomicReference.get();
            if (!dVar.f25598a) {
                z16 = true;
                sVar = dVar.f25599b;
                d dVar2 = new d(true, sVar);
                while (true) {
                    if (atomicReference.compareAndSet(dVar, dVar2)) {
                        break;
                    } else if (atomicReference.get() != dVar) {
                        z16 = false;
                        break;
                    }
                }
            } else {
                return;
            }
        } while (!z16);
        sVar.c();
    }
}
