package com.tencent.mm.plugin.dbbackup;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes4.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f91472d;

    public c0(e0 e0Var, String str) {
        this.f91472d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = (j1.u().d().q(89, 0) == 1 ? 7 : 30) * 86400000;
        long jCurrentTimeMillis = System.currentTimeMillis();
        r6 r6Var = new r6(this.f91472d + "corrupted");
        if (r6Var.w()) {
            for (r6 r6Var2 : r6Var.E()) {
                if (jCurrentTimeMillis - r6Var2.y() < j16) {
                    return;
                }
            }
            if (w6.g(r6Var.t(), true)) {
                m2.j("MicroMsg.SubCoreDBBackup", "Corrupted databases removed.", null);
            }
        }
    }
}
