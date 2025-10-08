package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes12.dex */
public final class m2 extends s2 {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f293203i = AtomicIntegerFieldUpdater.newUpdater(m2.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f293204h;

    public m2(di5.l lVar) {
        this.f293204h = lVar;
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return oh5.f0.f319900a;
    }

    @Override // kotlinx.coroutines.f0
    public void u(Throwable th6) {
        if (f293203i.compareAndSet(this, 0, 1)) {
            this.f293204h.invoke(th6);
        }
    }
}
