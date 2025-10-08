package com.tencent.mm.ui;

import com.tencent.matrix.trace.core.AppMethodBeat;
import com.tencent.matrix.trace.tracer.StackTracer;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final /* synthetic */ class LauncherUI$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ArrayList arrayList = LauncherUI.f185233z;
        String strAa = ((com.tencent.mm.feature.performance.t4) ((c70.k3) bv4.n0.c(c70.k3.class))).aa(1.0f);
        if (strAa != null) {
            ql3.f.INSTANCE.c(24354, AppMethodBeat.getVisibleScene(), "", 1111, com.tencent.mm.app.z.f51272c, com.tencent.mm.sdk.platformtools.z.f182620e, 0, 0, strAa, 0, "");
            com.tencent.mm.feature.performance.t4 t4Var = (com.tencent.mm.feature.performance.t4) ((c70.k3) bv4.n0.c(c70.k3.class));
            StackTracer stackTracer = t4Var.f63789d;
            if (stackTracer != null) {
                stackTracer.e();
                t4Var.f63789d = null;
            }
        }
    }
}
