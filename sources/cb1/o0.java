package cb1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final o0 f21636a = new o0();

    public final void a(AppBrandRuntime runtime, di5.a aVar) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        m0 m0Var = runtime.f70493y.f21687e;
        String string = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.cr8, runtime.Q());
        kotlin.jvm.internal.o.f(string, "getString(...)");
        z0 z0Var = z0.f21722e;
        m0Var.c(new j0(0, 0, 0, 3000L, 1, 0L, new r1(string, null, null, null, 1, false, null, 110, null), 0, 7000L, aVar, 163, null));
    }
}
