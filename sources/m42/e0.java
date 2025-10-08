package m42;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f302261d;

    /* renamed from: e, reason: collision with root package name */
    public final String f302262e;

    public e0(WeakReference rManager, String key) {
        kotlin.jvm.internal.o.g(rManager, "rManager");
        kotlin.jvm.internal.o.g(key, "key");
        this.f302261d = rManager;
        this.f302262e = key;
    }

    @Override // java.lang.Runnable
    public void run() {
        oh5.f0 f0Var;
        g1 g1Var = (g1) this.f302261d.get();
        if (g1Var != null) {
            g1Var.q(w1.f302417e, this.f302262e);
            g1Var.A = null;
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("FinderKaraInfoManager", "ClickWatchTask run but manager is null!", null);
        }
    }
}
