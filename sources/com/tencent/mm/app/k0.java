package com.tencent.mm.app;

import android.os.FileObserver;
import java.io.File;

/* loaded from: classes6.dex */
public class k0 extends FileObserver {
    public k0(String str) {
        super(str, 8);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CrashDoubleUploader", "start FileObserver(%s) in process:%s", str, z.f51272c);
    }

    @Override // android.os.FileObserver
    public void onEvent(int i16, String str) {
        if (str == null) {
            return;
        }
        synchronized (l0.f50910i) {
            if (i16 == 8) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CrashDoubleUploader", "close_write from %s", str);
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(l0.f50909h, str);
                boolean z16 = false;
                if (r6Var.m() && r6Var.z() != 0 && (com.tencent.xweb.a2.a(new File(com.tencent.mm.vfs.w6.i(r6Var.t(), false))) || str.contains("wva_sandbox_crash"))) {
                    z16 = true;
                }
                if (z16) {
                    if (System.currentTimeMillis() - l0.f50911m < 2000) {
                        return;
                    }
                    l0 l0Var = l0.INSTANCE;
                    l0Var.f50913d.postDelayed(new j0(l0Var), 2000L);
                    l0.f50911m = System.currentTimeMillis();
                }
            }
        }
    }
}
