package r61;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes8.dex */
public final class c0 implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f342751d;

    public c0(com.tencent.mm.plugin.appbrand.y yVar) {
        this.f342751d = yVar;
    }

    @Override // r11.f
    public final void a(String str, r11.b bVar) {
        int i16 = bVar == null ? -1 : b0.f342749a[bVar.ordinal()];
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            e0 e0Var = e0.f342755a;
            synchronized (e0Var) {
                long j16 = e0.f342761g;
                if (j16 > 0) {
                    boolean z16 = x8.f182599a;
                    if (SystemClock.elapsedRealtime() - j16 >= e0.f342757c) {
                        e0Var.d(w.f342801d);
                    }
                }
            }
            return;
        }
        e0.f342755a.d(w.f342803f);
        com.tencent.mm.plugin.appbrand.y yVar = this.f342751d;
        HashSet hashSet = e0.f342759e;
        synchronized (hashSet) {
            AppBrandRuntime runtime = yVar.getRuntime();
            kotlin.jvm.internal.o.e(runtime, "null cannot be cast to non-null type com.tencent.luggage.sdk.runtime.AppBrandRuntimeLU");
            hashSet.remove((ge.n) runtime);
            if (hashSet.size() == 0) {
                e0.f342758d.d();
            }
        }
    }
}
