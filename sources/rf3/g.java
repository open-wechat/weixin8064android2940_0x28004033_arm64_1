package rf3;

import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final h a(String str, String str2) {
        if (str == null || str2 == null || !w6.k(str2)) {
            return null;
        }
        z7 z7VarA = z7.a(str2);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        String str4 = strSubstring;
        kotlin.jvm.internal.o.f(str4, "getName(...)");
        return new h(str4, str, null, null, str2, 0, 40, null);
    }
}
