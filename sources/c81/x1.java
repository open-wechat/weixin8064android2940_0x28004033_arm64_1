package c81;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f20812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f20813e;

    public x1(h2 h2Var, Bundle bundle) {
        this.f20813e = h2Var;
        this.f20812d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        h2 h2Var = this.f20813e;
        if (h2Var.f20709e != null) {
            h2Var.f20709e.V(this.f20812d.getString("webview_network_type"));
        }
    }
}
