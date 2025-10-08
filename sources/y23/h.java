package y23;

import android.webkit.ValueCallback;
import rd5.t0;
import rd5.u0;

/* loaded from: classes.dex */
public final class h implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f428817a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f428818b;

    public h(i iVar, String str) {
        this.f428817a = iVar;
        this.f428818b = str;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        u0 u0Var = t0.f344539d;
        g gVar = new g((String) obj, this.f428817a, this.f428818b);
        String str = "DumpCpuProfile_" + this.f428817a.e().f302069a;
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.t(gVar, 2000L, str);
    }
}
