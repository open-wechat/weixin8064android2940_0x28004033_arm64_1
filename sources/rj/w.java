package rj;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public abstract class w {
    public static String a(String str, boolean z16) {
        try {
            String strI = w6.i(str, z16);
            if (strI == null) {
                return str;
            }
            m2.j("MicroMsg.VFSFileOpEx", "exportExternalPath:%s to realPath:%s", str, strI);
            return strI;
        } catch (Throwable th6) {
            m2.n("MicroMsg.VFSFileOpEx", th6, "exportExternalPath failed", new Object[0]);
            return str;
        }
    }
}
