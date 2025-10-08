package h5;

import android.os.Bundle;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import androidx.savedstate.Recreator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final f f259108a;

    /* renamed from: b, reason: collision with root package name */
    public final b f259109b = new b();

    /* renamed from: c, reason: collision with root package name */
    public boolean f259110c;

    public e(f fVar, kotlin.jvm.internal.i iVar) {
        this.f259108a = fVar;
    }

    public final void a(Bundle bundle) {
        boolean z16 = this.f259110c;
        final b bVar = this.f259109b;
        f fVar = this.f259108a;
        if (!z16) {
            o lifecycle = fVar.getLifecycle();
            kotlin.jvm.internal.o.f(lifecycle, "owner.lifecycle");
            if (!(lifecycle.b() == n.INITIALIZED)) {
                throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
            }
            lifecycle.a(new Recreator(fVar));
            bVar.getClass();
            if (!(!bVar.f259102b)) {
                throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
            }
            lifecycle.a(new v() { // from class: h5.b$$a
                @Override // androidx.lifecycle.v
                public final void onStateChanged(y yVar, m event) {
                    b this$0 = bVar;
                    kotlin.jvm.internal.o.g(this$0, "this$0");
                    kotlin.jvm.internal.o.g(yVar, "<anonymous parameter 0>");
                    kotlin.jvm.internal.o.g(event, "event");
                    if (event == m.ON_START) {
                        this$0.f259106f = true;
                    } else if (event == m.ON_STOP) {
                        this$0.f259106f = false;
                    }
                }
            });
            bVar.f259102b = true;
            this.f259110c = true;
        }
        o lifecycle2 = fVar.getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle2, "owner.lifecycle");
        if (!(!lifecycle2.b().a(n.STARTED))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle2.b()).toString());
        }
        if (!bVar.f259102b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!bVar.f259104d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        bVar.f259103c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        bVar.f259104d = true;
    }

    public final void b(Bundle outBundle) {
        kotlin.jvm.internal.o.g(outBundle, "outBundle");
        b bVar = this.f259109b;
        bVar.getClass();
        Bundle bundle = new Bundle();
        Bundle bundle2 = bVar.f259103c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        n0.h hVar = bVar.f259101a;
        hVar.getClass();
        n0.e eVar = new n0.e(hVar);
        hVar.f307899f.put(eVar, Boolean.FALSE);
        while (eVar.hasNext()) {
            Map.Entry entry = (Map.Entry) eVar.next();
            bundle.putBundle((String) entry.getKey(), ((d) entry.getValue()).a());
        }
        if (bundle.isEmpty()) {
            return;
        }
        outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
    }
}
