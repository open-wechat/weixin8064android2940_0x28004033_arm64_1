package fk;

import android.webkit.ValueCallback;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class c3 implements com.tencent.mm.plugin.appbrand.jsruntime.c0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f229956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f229957e;

    public c3(l3 l3Var, WeakReference weakReference) {
        this.f229957e = l3Var;
        this.f229956d = weakReference;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        this.f229957e.b((q0) this.f229956d.get(), str, valueCallback);
    }
}
