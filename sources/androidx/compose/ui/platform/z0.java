package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class z0 implements ComponentCallbacks2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f6522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t2.c f6523e;

    public z0(kotlin.jvm.internal.h0 h0Var, t2.c cVar) {
        this.f6522d = h0Var;
        this.f6523e = cVar;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        kotlin.jvm.internal.o.g(configuration, "configuration");
        kotlin.jvm.internal.h0 h0Var = this.f6522d;
        Configuration configuration2 = (Configuration) h0Var.f292782d;
        int iUpdateFrom = configuration2 != null ? configuration2.updateFrom(configuration) : -1;
        Iterator it = this.f6523e.f360289a.entrySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "it.next()");
            t2.a aVar = (t2.a) ((WeakReference) ((Map.Entry) next).getValue()).get();
            if (aVar == null || Configuration.needNewResources(iUpdateFrom, aVar.f360286b)) {
                it.remove();
            }
        }
        h0Var.f292782d = configuration;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f6523e.f360289a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        this.f6523e.f360289a.clear();
    }
}
