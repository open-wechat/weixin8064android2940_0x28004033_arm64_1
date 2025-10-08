package com.tencent.mm.console;

import com.tencent.mm.vfs.w6;
import java.io.File;

/* loaded from: classes6.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ File f61717d;

    public c1(b1 b1Var, String str, File file) {
        this.f61717d = file;
    }

    @Override // java.lang.Runnable
    public void run() {
        String absolutePath = new File(new File(rg0.j1.u().e()).getParentFile().getAbsolutePath(), "Download").getAbsolutePath();
        if (new File(absolutePath).exists()) {
            String absolutePath2 = new File(this.f61717d.getAbsolutePath(), "Download").getAbsolutePath();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "copy Download from = " + absolutePath + ", to = " + absolutePath2, null);
            w6.b(absolutePath, absolutePath2);
        }
    }
}
