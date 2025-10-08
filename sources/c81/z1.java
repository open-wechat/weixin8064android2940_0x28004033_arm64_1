package c81;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f20824d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f20825e;

    public z1(h2 h2Var, Bundle bundle) {
        this.f20825e = h2Var;
        this.f20824d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        h2 h2Var = this.f20825e;
        if (h2Var.f20709e == null || (vVar = h2Var.f20710f) == null || !vVar.c().f(42)) {
            return;
        }
        h2Var.f20709e.B(this.f20824d, "download_fail");
    }
}
