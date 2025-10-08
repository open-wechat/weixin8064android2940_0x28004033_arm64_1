package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes8.dex */
public final class d0 {
    public d0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String str) {
        x1 x1VarM;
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
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            long j16 = 0;
            if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                j16 = x1VarM.f199921e;
            }
            if (jCurrentTimeMillis - j16 < e0.f139233b) {
                m2.j("MicroMsg.MagicBrushTempFileCleaner", "checkMagicDirHasLocked path %s, locked", str);
                return true;
            }
            m2.e("MicroMsg.MagicBrushTempFileCleaner", "checkMagicDirHasLocked path %s, lock expired", str);
        }
        m2.j("MicroMsg.MagicBrushTempFileCleaner", "checkMagicDirHasLocked path %s, lock free", str);
        return false;
    }
}
