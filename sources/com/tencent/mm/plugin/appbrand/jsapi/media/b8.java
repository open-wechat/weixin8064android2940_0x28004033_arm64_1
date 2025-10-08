package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class b8 implements s1 {

    /* renamed from: d, reason: collision with root package name */
    public static final b8 f76898d = new b8();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.s1
    public r1 V(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        r1 r1Var = (r1) runtime.Y(r1.class);
        if (r1Var != null) {
            return r1Var;
        }
        Context context = runtime.f70463d;
        kotlin.jvm.internal.o.f(context, "getAppContext(...)");
        y7 y7Var = new y7(context);
        runtime.l(y7Var);
        return y7Var;
    }
}
