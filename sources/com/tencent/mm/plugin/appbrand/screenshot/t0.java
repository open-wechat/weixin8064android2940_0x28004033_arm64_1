package com.tencent.mm.plugin.appbrand.screenshot;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.e1;

/* loaded from: classes8.dex */
public final class t0 implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f83425a = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(com.tencent.mm.plugin.appbrand.screenshot.t0 r23, com.tencent.mm.plugin.appbrand.AppBrandRuntime r24, java.lang.String r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.screenshot.t0.c(com.tencent.mm.plugin.appbrand.screenshot.t0, com.tencent.mm.plugin.appbrand.AppBrandRuntime, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.appbrand.screenshot.g0
    public void a(AppBrandRuntime runtime, String path) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(path, "path");
        LifecycleScope lifecycleScope = runtime.P;
        if (lifecycleScope == null) {
            m2.e("MicroMsg.AppBrand.RecordScreenshotTakeReactor", "onScreenshotTaken, lifecycleScope is null", null);
            return;
        }
        Activity activityU = runtime.U();
        if (!(activityU != null ? activityU.hasWindowFocus() : true)) {
            m2.s("MicroMsg.AppBrand.RecordScreenshotTakeReactor", "onScreenshotTaken, hasWindowFocus is false", null);
            return;
        }
        Object objE = LifecycleScope.e(lifecycleScope, null, new r0(this, runtime, path, null), 1, null);
        ((b3) objE).N(new p0(lifecycleScope, this, path));
        ((ConcurrentHashMap) this.f83425a).put(path, objE);
    }

    @Override // com.tencent.mm.plugin.appbrand.screenshot.g0
    public void b(AppBrandRuntime runtime, String fromPath, String toPath) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(fromPath, "fromPath");
        kotlin.jvm.internal.o.g(toPath, "toPath");
        e1 e1Var = (e1) ((ConcurrentHashMap) this.f83425a).remove(fromPath);
        if (e1Var == null) {
            m2.j("MicroMsg.AppBrand.RecordScreenshotTakeReactor", "onScreenshotMove, deferred is null", null);
            return;
        }
        LifecycleScope lifecycleScope = runtime.P;
        if (lifecycleScope == null) {
            m2.e("MicroMsg.AppBrand.RecordScreenshotTakeReactor", "onScreenshotMove, lifecycleScope is null", null);
        } else {
            us4.i.d(lifecycleScope, null, new n0(e1Var, fromPath, toPath, null), 1, null);
        }
    }
}
