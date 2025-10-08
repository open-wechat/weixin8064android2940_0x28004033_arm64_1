package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes8.dex */
public final class q0 {
    public q0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String str) {
        com.tencent.mm.vfs.x1 x1VarM;
        if (w6.k(str + "/dir.lock")) {
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            z7 z7VarA = z7.a(str + "/dir.lock");
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            long j16 = 0;
            if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                j16 = x1VarM.f199921e;
            }
            if (jCurrentTimeMillis - j16 < r0.f71907b) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTempFileCleaner", "checkAppDirHasLocked path %s, locked", str);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandTempFileCleaner", "checkAppDirHasLocked path %s, lock expired", str);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTempFileCleaner", "checkAppDirHasLocked path %s, lock free", str);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(long r26, com.tencent.mm.autogen.mmdata.rpt.WeAppFileSystemTempFileLastOccupationStatStruct r28) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appstorage.q0.b(long, com.tencent.mm.autogen.mmdata.rpt.WeAppFileSystemTempFileLastOccupationStatStruct):void");
    }
}
