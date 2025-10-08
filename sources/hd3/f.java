package hd3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean[] f260684a = {false};

    public static String a() {
        String str = vj0.b.D() + "FailMsgFileCache";
        boolean[] zArr = f260684a;
        if (!zArr[0]) {
            synchronized (zArr) {
                if (!zArr[0]) {
                    z7 z7VarA = z7.a(str);
                    String str2 = z7VarA.f199965f;
                    if (str2 != null) {
                        String strK = e8.k(str2, false, false);
                        if (!z7VarA.f199965f.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    z2 z2VarO = a3.f199467a.o(z7VarA, null);
                    if (z2VarO.a()) {
                        z2VarO.f199952a.t(z2VarO.f199953b);
                    }
                    zArr[0] = true;
                }
            }
        }
        return str;
    }

    public static void b(int i16) {
        String str;
        if (i16 == 1) {
            str = a() + "/normalMsg";
        } else if (i16 == 2) {
            str = a() + "/snsMsg";
        } else {
            str = null;
        }
        if (x8.K0(str)) {
            m2.e("MicroMsg.FailMsgFileCache", "removeFile error, cannot find filename", null);
            return;
        }
        if (w6.k(str)) {
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a()) {
                z2VarO.f199952a.e(z2VarO.f199953b);
            }
        }
    }
}
