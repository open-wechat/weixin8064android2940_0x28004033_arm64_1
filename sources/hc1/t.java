package hc1;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.xb;

/* loaded from: classes8.dex */
public final class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k6 f260514d;

    public t(k6 k6Var) {
        this.f260514d = k6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k6 k6Var = this.f260514d;
        xb xbVar = k6Var.f70464e;
        if (xbVar == null || xbVar.getActiveRuntime() != k6Var) {
            return;
        }
        k6Var.K();
    }
}
