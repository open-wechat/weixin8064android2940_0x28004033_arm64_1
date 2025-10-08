package c81;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f20818d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f20819e;

    public y1(h2 h2Var, Bundle bundle) {
        this.f20819e = h2Var;
        this.f20818d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        h2 h2Var = this.f20819e;
        if (h2Var.f20709e == null || (vVar = h2Var.f20710f) == null || !vVar.c().f(42)) {
            return;
        }
        h2Var.f20709e.B(this.f20818d, "download_succ");
    }
}
