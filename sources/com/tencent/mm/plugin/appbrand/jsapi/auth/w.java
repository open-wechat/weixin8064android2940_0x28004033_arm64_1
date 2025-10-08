package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public interface w {

    /* renamed from: s0 */
    public static final /* synthetic */ int f75299s0 = 0;

    default void b(e65.b bVar, e65.d pipeable) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        kotlin.jvm.internal.o.g(pipeable, "pipeable");
        ((e65.q) pipeable.b(new t(bVar))).p(new u(bVar));
    }

    default Context c(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        AppBrandRuntime runtime;
        kotlin.jvm.internal.o.g(lVar, "<this>");
        Context f139119d = lVar.getF139119d();
        if (f139119d != null) {
            return f139119d;
        }
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = lVar instanceof com.tencent.mm.plugin.appbrand.jsapi.c0 ? (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar : null;
        Context context = (c0Var == null || (runtime = c0Var.getRuntime()) == null) ? null : runtime.f70463d;
        if (context != null) {
            return context;
        }
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        return context2;
    }

    default void e(Context context, Bitmap bitmap, String str, String str2, kb1.z dialog) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dialog, "dialog");
        zs4.b.g(new v(str, context, str2, bitmap, dialog));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    default wq4.j17 f(wq4.j17 r4, com.tencent.mm.plugin.appbrand.jsapi.l r5) {
        /*
            r3 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "service"
            kotlin.jvm.internal.o.g(r5, r0)
            boolean r0 = r5 instanceof com.tencent.mm.plugin.appbrand.jsapi.c0
            r1 = 0
            if (r0 == 0) goto L2a
            r0 = r5
            com.tencent.mm.plugin.appbrand.jsapi.c0 r0 = (com.tencent.mm.plugin.appbrand.jsapi.c0) r0
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r2 = r0.getRuntime()
            boolean r2 = r2 instanceof ge.n
            if (r2 == 0) goto L2a
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r0 = r0.getRuntime()
            java.lang.String r2 = "null cannot be cast to non-null type com.tencent.luggage.sdk.runtime.AppBrandRuntimeLU"
            kotlin.jvm.internal.o.e(r0, r2)
            ge.n r0 = (ge.n) r0
            int r0 = r0.D1()
            goto L2b
        L2a:
            r0 = r1
        L2b:
            r4.f402036e = r0
            boolean r0 = r5 instanceof com.tencent.mm.plugin.appbrand.t8
            if (r0 == 0) goto L33
            r1 = 1
            goto L38
        L33:
            boolean r5 = r5 instanceof com.tencent.mm.plugin.appbrand.page.p5
            if (r5 == 0) goto L38
            r1 = 2
        L38:
            r4.f402037f = r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.auth.w.f(wq4.j17, com.tencent.mm.plugin.appbrand.jsapi.l):wq4.j17");
    }
}
