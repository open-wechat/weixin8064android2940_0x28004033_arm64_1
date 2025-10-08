package kotlinx.coroutines;

import java.util.concurrent.Future;

/* loaded from: classes12.dex */
public final class m extends n {

    /* renamed from: d, reason: collision with root package name */
    public final Future f293201d;

    public m(Future future) {
        this.f293201d = future;
    }

    @Override // kotlinx.coroutines.o
    public void a(Throwable th6) {
        if (th6 != null) {
            this.f293201d.cancel(false);
        }
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return oh5.f0.f319900a;
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f293201d + ']';
    }
}
