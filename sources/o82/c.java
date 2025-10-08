package o82;

import androidx.lifecycle.k0;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c implements k0 {

    /* renamed from: d */
    public final k0 f317309d;

    /* renamed from: e */
    public Object f317310e;

    /* renamed from: f */
    public final /* synthetic */ d f317311f;

    public c(d dVar, k0 originObserver) {
        o.g(originObserver, "originObserver");
        this.f317311f = dVar;
        this.f317309d = originObserver;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        d dVar = this.f317311f;
        p pVar = dVar.f317312d;
        if (pVar != null ? ((Boolean) pVar.invoke(this.f317310e, obj)).booleanValue() : o.b(this.f317310e, obj)) {
            dVar.getClass();
        } else {
            this.f317310e = obj;
            this.f317309d.onChanged(obj);
        }
    }
}
