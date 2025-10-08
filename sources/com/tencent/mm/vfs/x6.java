package com.tencent.mm.vfs;

/* loaded from: classes7.dex */
public abstract class x6 {
    public static long a(String str, String str2, boolean z16) {
        boolean z17;
        boolean z18 = false;
        if (vs4.c.a()) {
            z17 = true;
        } else {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = !"0".equals(qy1.d.g().j("clicfg_enable_refcount_linking", "1", false, true));
        }
        if (z16 && z17) {
            z18 = true;
        }
        return w6.d(str, str2, z18);
    }

    public static String b(String str, boolean z16) {
        try {
            String strI = w6.i(str, z16);
            if (strI == null) {
                return str;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VFSFileOpEx", "exportExternalPath:%s to realPath:%s", str, strI);
            return strI;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VFSFileOpEx", th6, "exportExternalPath failed", new Object[0]);
            return str;
        }
    }
}
