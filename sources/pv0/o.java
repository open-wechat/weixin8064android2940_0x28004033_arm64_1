package pv0;

import com.tencent.mm.sdk.platformtools.h1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a */
    public static o f331084a;

    public static o h() {
        if (f331084a == null) {
            f331084a = new o();
        }
        return f331084a;
    }

    public String a(String str) throws NoSuchAlgorithmException {
        if (x8.K0(str)) {
            return null;
        }
        String strA = nk3.a.a();
        String strG = rj.k.g((str + "ZnVjaw==").getBytes());
        if (x8.K0(strA) || !strA.endsWith("/")) {
            return null;
        }
        String strB = h1.b(strG);
        if (x8.K0(strB)) {
            return null;
        }
        return strA + strB;
    }

    public String b(String str) {
        if (x8.K0(str)) {
            return null;
        }
        return h1.c(nk3.a.a(), "remark_", rj.k.g((str + "ZnVjaw==").getBytes()), ".png", 1);
    }

    public String c(String str, int i16) {
        String str2;
        if (x8.K0(str)) {
            return null;
        }
        if (i16 > 0) {
            str2 = "_" + Integer.toString(i16);
        } else {
            str2 = "";
        }
        return h1.c(nk3.a.a(), "remark_", rj.k.g((str + "ZnVjaw==").getBytes()) + str2, ".png", 1);
    }

    public String d(String str, String str2) {
        if (x8.K0(str)) {
            return null;
        }
        String str3 = "_" + rj.k.g(str2.getBytes());
        return h1.c(nk3.a.a(), "remark_", rj.k.g((str + "ZnVjaw==").getBytes()) + str3, ".png", 1);
    }

    public String e(String str, String str2) {
        if (x8.K0(str)) {
            return null;
        }
        return f(str) + ("_" + rj.k.g(str2.getBytes())) + ".png";
    }

    public String f(String str) {
        if (x8.K0(str)) {
            return null;
        }
        return "remark_" + rj.k.g((str + "ZnVjaw==").getBytes());
    }

    public String g(String str) {
        return q7.b("sayhi") + "/" + ("pic_" + rj.k.g(str.getBytes()));
    }

    public boolean i(String str) {
        z7 z7VarA = z7.a(b(str));
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }
}
