package com.tencent.mm.console;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.p7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import nt0.n8;

/* loaded from: classes8.dex */
public class j implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f61728d;

    public j(k kVar) {
        this.f61728d = kVar;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "copypackage";
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f61728d;
        try {
            String strF0 = vj0.b.f0();
            n8.b().getClass();
            String strA = gs1.a.a();
            String strD = vj0.b.D();
            String strSubstring = strA.substring(strF0.length());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommandProcessor", "summercmd copypackage size:%d, root:%s, pkgFullPath:%s, sysPath:%s, pkgPath:%s", Integer.valueOf(kVar.f61730d), strF0, strA, strD, strSubstring);
            for (int i16 = 0; i16 < kVar.f61730d; i16++) {
                String str = ((p7) kVar.f61731e.get(i16)).f182426b;
                if (!x8.K0(str) && !strF0.contains(str)) {
                    r6 r6Var = new r6(str + strSubstring);
                    if (r6Var.m() && r6Var.w()) {
                        boolean zB = w6.b(r6Var.o(), strA);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommandProcessor", "summercmd copypackage done pkgFullPath:%s, old:%s, ret:%b", strA, r6Var.o(), Boolean.valueOf(zB));
                        if (zB) {
                            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new h(this));
                            return;
                        }
                    }
                }
            }
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new i(this));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CommandProcessor", "summercmd copypackage e:%s", e16.getMessage());
        }
    }
}
