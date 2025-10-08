package kd;

import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import jd.g;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes8.dex */
public final class d implements a {
    @Override // kd.a
    public void a(AppBrandRuntime runtime, l callback) {
        f0 f0Var;
        MagicBrushView magicBrushView;
        o.g(runtime, "runtime");
        o.g(callback, "callback");
        t f139120e = runtime.g0().getF139120e();
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var2 = f139120e != null ? (com.tencent.mm.plugin.appbrand.jsruntime.f0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class) : null;
        if (f0Var2 != null) {
            g gVar = (g) runtime.g0().l0().P0(g.class);
            MagicBrush magicBrush = (gVar == null || (magicBrushView = ((jd.o) gVar).f279266g) == null) ? null : magicBrushView.getMagicBrush();
            if (magicBrush == null) {
                m2.s("MicroMsg.MagicBrushCaptureDelegate", "hy: no magicbrush.", null);
                callback.invoke(null);
            } else {
                if ((magicBrush.f30017a == 0 ? false : magicBrush.nativeGetIsMali(magicBrush.f30017a)) && f0Var2.h()) {
                    m2.s("MicroMsg.MagicBrushCaptureDelegate", "hy: you can not ", null);
                }
                callback.invoke(fg.b.e(magicBrush.f30030n, null, 1, null));
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("MicroMsg.MagicBrushCaptureDelegate", "hy: no js thread handler. can not capture magicbrush screenshot", null);
            callback.invoke(null);
        }
    }
}
