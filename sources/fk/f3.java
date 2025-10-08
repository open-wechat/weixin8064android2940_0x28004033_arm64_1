package fk;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class f3 implements com.tencent.mm.plugin.appbrand.jsruntime.c0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f229983d;

    public f3(l3 l3Var, q0 q0Var) {
        this.f229983d = q0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        q0 q0Var = this.f229983d;
        if (q0Var != null) {
            q0Var.d(str, new e3(this, valueCallback));
        }
    }
}
