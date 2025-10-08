package co5;

import java.util.concurrent.atomic.AtomicReference;
import rn5.s;

/* loaded from: classes14.dex */
public final class b implements s {

    /* renamed from: e, reason: collision with root package name */
    public static final tn5.a f25594e = new a();

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f25595d;

    public b() {
        this.f25595d = new AtomicReference();
    }

    @Override // rn5.s
    public boolean b() {
        return this.f25595d.get() == f25594e;
    }

    @Override // rn5.s
    public void c() {
        tn5.a aVar;
        AtomicReference atomicReference = this.f25595d;
        tn5.a aVar2 = (tn5.a) atomicReference.get();
        tn5.a aVar3 = f25594e;
        if (aVar2 == aVar3 || (aVar = (tn5.a) atomicReference.getAndSet(aVar3)) == null || aVar == aVar3) {
            return;
        }
        aVar.call();
    }

    public b(tn5.a aVar) {
        this.f25595d = new AtomicReference(aVar);
    }
}
