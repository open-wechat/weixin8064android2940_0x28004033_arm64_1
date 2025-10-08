package com.tencent.mm.plugin.appbrand.app;

import android.app.Activity;
import android.content.Context;

@cv4.b
/* loaded from: classes6.dex */
public final class t7 extends bv4.w implements com.tencent.mm.plugin.appbrand.jsapi.media.t {
    public void aa(final Context activity, final com.tencent.mm.plugin.appbrand.jsapi.l component, final Runnable runnable, final Runnable runnable2) {
        if (!com.tencent.mm.plugin.appbrand.utils.s4.a()) {
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.app.t7$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f70932d.aa(activity, component, runnable, runnable2);
                }
            });
            return;
        }
        oh5.g gVar = com.tencent.mm.plugin.appbrand.utils.o0.f85272a;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(component, "component");
        if (activity instanceof Activity) {
            ((com.tencent.mm.plugin.appbrand.utils.j0) ((oh5.n) com.tencent.mm.plugin.appbrand.utils.o0.f85272a).getValue()).c((Activity) activity, component, "android.permission.WRITE_EXTERNAL_STORAGE", new com.tencent.mm.plugin.appbrand.utils.n0(runnable, runnable2));
        } else if (runnable2 != null) {
            runnable2.run();
        }
    }
}
