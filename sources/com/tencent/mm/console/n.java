package com.tencent.mm.console;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.p7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes8.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f61741d;

    public n(o oVar) {
        this.f61741d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f61741d;
        try {
            String strSubstring = oVar.f61744d.substring(10);
            String strF0 = vj0.b.f0();
            rg0.j1.i();
            String strE = rg0.j1.u().e();
            String str = strE + strSubstring;
            String strSubstring2 = str.substring(strF0.length());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommandProcessor", "summercmd copy -n subDir:%s, root:%s, accPath:%s destPath:%s, subPath:%s", strSubstring, strF0, strE, str, strSubstring2);
            for (int i16 = 0; i16 < oVar.f61745e; i16++) {
                String str2 = ((p7) oVar.f61746f.get(i16)).f182426b;
                if (!x8.K0(str2) && !strF0.contains(str2)) {
                    r6 r6Var = new r6(str2 + strSubstring2);
                    if (r6Var.m() && r6Var.w()) {
                        r6 r6Var2 = new r6(z7.a(str));
                        if (!r6Var2.m()) {
                            r6Var2.H();
                        }
                        boolean zB = w6.b(r6Var.o(), r6Var2.o());
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommandProcessor", "summercmd copy -n done new:%s, old:%s, ret:%b", r6Var2.o(), r6Var.o(), Boolean.valueOf(zB));
                        if (zB) {
                            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new l(this));
                            return;
                        }
                    }
                }
            }
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new m(this));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CommandProcessor", "summercmd copy -n e:%s", e16.getMessage());
        }
    }
}
