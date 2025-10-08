package pe0;

import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class i implements ct4.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f326707a;

    public i(WeakReference weakReference) {
        this.f326707a = weakReference;
    }

    @Override // ct4.s
    public void a(ct4.x result) {
        kotlin.jvm.internal.o.g(result, "result");
        ct4.s sVar = (ct4.s) this.f326707a.get();
        if (sVar != null) {
            sVar.a(result);
        }
    }
}
