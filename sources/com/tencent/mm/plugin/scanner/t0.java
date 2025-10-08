package com.tencent.mm.plugin.scanner;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import go3.a2;
import go3.c2;
import go3.o1;
import java.io.IOException;

@cv4.b
/* loaded from: classes10.dex */
public class t0 extends bv4.w implements z {
    public String aa(String str) throws IOException {
        l1.da().sa();
        return l1.da().ma() + String.format("%s_%d.%s", "capture", Long.valueOf(System.currentTimeMillis()), str);
    }

    public String da(String str) throws IOException {
        l1.da().sa();
        return l1.da().ma() + String.format("%s_%d.%s", "tmp", Long.valueOf(System.currentTimeMillis()), str);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) throws Throwable {
        super.onAccountInitialized(context);
        m2.j("MicroMsg.PluginScanner", "PluginScanner onAccountInitialized", null);
        a2 a2Var = a2.f254818a;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        a2.f254819b = r4.H("ScanDebug");
        a2.f();
        go3.m1 m1Var = o1.f254972c;
        m2.j("MicroMsg.ScanCameraThreadPoolManager", "setScanTaskExecutor " + m1Var.b(), null);
        if (m1Var.b()) {
            yc5.c.f434790a = new go3.j1();
        }
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.g(context2, "context");
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).fa(new com.tencent.mm.plugin.scanner.model.z0(context2, true));
        so4.b.b(new c2(), "//scan");
    }
}
