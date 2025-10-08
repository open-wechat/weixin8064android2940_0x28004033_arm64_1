package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l1 extends kotlinx.coroutines.internal.h0 {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f293198g = AtomicIntegerFieldUpdater.newUpdater(l1.class, "_decision");
    private volatile /* synthetic */ int _decision;

    public l1(th5.l lVar, Continuation continuation) {
        super(lVar, continuation);
        this._decision = 0;
    }

    public final Object k0() {
        boolean z16;
        while (true) {
            int i16 = this._decision;
            z16 = false;
            if (i16 != 0) {
                if (i16 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
            } else if (f293198g.compareAndSet(this, 0, 1)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return uh5.a.f373049d;
        }
        Object objA = c3.a(J());
        if (objA instanceof d0) {
            throw ((d0) objA).f292820a;
        }
        return objA;
    }

    @Override // kotlinx.coroutines.internal.h0, kotlinx.coroutines.b3
    public void r(Object obj) {
        s(obj);
    }

    @Override // kotlinx.coroutines.internal.h0, kotlinx.coroutines.b3
    public void s(Object obj) {
        boolean z16;
        while (true) {
            int i16 = this._decision;
            z16 = false;
            if (i16 != 0) {
                if (i16 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
            } else if (f293198g.compareAndSet(this, 0, 2)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            return;
        }
        kotlinx.coroutines.internal.i.a(uh5.f.b(this.f293146f), h0.a(obj, this.f293146f), null);
    }
}
