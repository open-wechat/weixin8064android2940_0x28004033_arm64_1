package wg;

/* loaded from: classes10.dex */
public final class e {
    public e(kotlin.jvm.internal.i iVar) {
    }

    public final t a() {
        if (t.f391875k == null) {
            synchronized ("Matrix.battery.LifeCycle") {
                if (t.f391875k == null) {
                    throw new IllegalStateException("Call #init() first!".toString());
                }
            }
        }
        t tVar = t.f391875k;
        kotlin.jvm.internal.o.d(tVar);
        return tVar;
    }

    public final boolean b() {
        boolean z16;
        if (t.f391875k != null) {
            return true;
        }
        synchronized ("Matrix.battery.LifeCycle") {
            z16 = t.f391875k != null;
        }
        return z16;
    }
}
