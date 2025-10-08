package kotlinx.coroutines.sync;

import kotlinx.coroutines.internal.i0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class a extends kotlinx.coroutines.n {

    /* renamed from: d, reason: collision with root package name */
    public final q f293290d;

    /* renamed from: e, reason: collision with root package name */
    public final int f293291e;

    public a(q qVar, int i16) {
        this.f293290d = qVar;
        this.f293291e = i16;
    }

    @Override // kotlinx.coroutines.o
    public void a(Throwable th6) {
        q qVar = this.f293290d;
        qVar.getClass();
        qVar.f293322e.set(this.f293291e, p.f293320e);
        if (i0.f293149d.incrementAndGet(qVar) != p.f293321f || qVar.c()) {
            return;
        }
        qVar.d();
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return f0.f319900a;
    }

    public String toString() {
        return "CancelSemaphoreAcquisitionHandler[" + this.f293290d + ", " + this.f293291e + ']';
    }
}
