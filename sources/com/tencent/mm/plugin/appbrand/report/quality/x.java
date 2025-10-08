package com.tencent.mm.plugin.appbrand.report.quality;

import android.os.Process;
import java.io.IOException;

/* loaded from: classes8.dex */
public enum x {
    INST;


    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.performance.o f83296d;

    x() throws IOException {
        com.tencent.mm.plugin.appbrand.performance.o oVar = new com.tencent.mm.plugin.appbrand.performance.o(Process.myPid());
        this.f83296d = oVar;
        oVar.b();
    }
}
