package dd;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.k5;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.plugin.appbrand.appcache.x3;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f210114a = new a();

    public byte[] a(String str, t8 t8Var) {
        x3 x3VarOpenReadPartialInfo;
        String strA;
        if (str == null || str.length() == 0) {
            m2.s("MBFontManagerRegistry", "read data with empty path", null);
            return null;
        }
        m2.j("MBFontManagerRegistry", "readDataFromURLSync at path[%s]", str);
        if (t8Var == null) {
            m2.s("MBFontManagerRegistry", "service released", null);
            return null;
        }
        AppBrandRuntime runtime = t8Var.getRuntime();
        if (runtime == null) {
            m2.s("MBFontManagerRegistry", "no runtime provided", null);
            return null;
        }
        try {
            if (str.startsWith("wxfile://")) {
                r6 absoluteFile = runtime.Z().getAbsoluteFile(str);
                if (absoluteFile != null) {
                    strA = absoluteFile.o();
                } else {
                    m2.e("MBFontManagerRegistry", "read [%s] from filesystem failed, no file", str);
                }
            } else {
                strA = (u9.n(str) || (x3VarOpenReadPartialInfo = u9.o(runtime, false).openReadPartialInfo(str)) == null) ? null : k5.a(x3VarOpenReadPartialInfo.f71639d, x3VarOpenReadPartialInfo.f71641f);
            }
            if (strA == null) {
                m2.e("MBFontManagerRegistry", "read file failed", null);
                return null;
            }
            byte[] bArrC = wm5.d.c(w6.F(strA));
            m2.j("MBFontManagerRegistry", "readFile success, size = %d", Integer.valueOf(bArrC.length));
            return bArrC;
        } catch (Exception e16) {
            m2.n("MBFontManagerRegistry", e16, "readDataFromURLSync failed", new Object[0]);
            return null;
        }
    }
}
