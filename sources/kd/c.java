package kd;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.utils.d0;
import di5.l;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class c implements a {
    @Override // kd.a
    public void a(AppBrandRuntime runtime, l callback) {
        o.g(runtime, "runtime");
        o.g(callback, "callback");
        String iconUrl = runtime.a0().f72850f;
        o.f(iconUrl, "iconUrl");
        d0.c(runtime.g0(), iconUrl, null, new b(this, callback));
    }
}
