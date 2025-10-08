package com.tencent.mm.plugin.appbrand;

import java.util.zip.ZipInputStream;

/* loaded from: classes6.dex */
public class s implements Runnable {
    public s(p pVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        int iJ;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a("/sdcard/test_zip.zip");
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = com.tencent.mm.vfs.e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            iJ = com.tencent.mm.plugin.appbrand.appstorage.k1.j(new ZipInputStream(com.tencent.mm.vfs.w6.E(z7VarA, com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null))), "/sdcard/test_zip/");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("[ZIP]", "unzip Java ex=%s", e16);
            iJ = -1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("[ZIP]", "unzip Java %d, cost %d", Integer.valueOf(iJ), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
