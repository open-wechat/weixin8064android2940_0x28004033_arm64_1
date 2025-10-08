package ve1;

import android.webkit.ValueCallback;
import fk.q0;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class o implements com.tencent.mm.plugin.appbrand.d {

    /* renamed from: d */
    public final /* synthetic */ s f381272d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f381273e;

    public o(s sVar, WeakReference weakReference) {
        this.f381272d = sVar;
        this.f381273e = weakReference;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public final void evaluateJavascript(String str, ValueCallback valueCallback) {
        WeakReference weakReference = this.f381273e;
        kotlin.jvm.internal.o.d(weakReference);
        this.f381272d.b((q0) weakReference.get(), str, valueCallback);
    }
}
