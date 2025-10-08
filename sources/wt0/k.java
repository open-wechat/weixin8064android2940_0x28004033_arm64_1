package wt0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes8.dex */
public final class k implements s {

    /* renamed from: a, reason: collision with root package name */
    public final String f417033a = (String) b.f416993g.b();

    public k(c cVar) {
    }

    public boolean a(String str) {
        if (!x8.K0(str)) {
            if (w6.h(this.f417033a + str)) {
                return true;
            }
        }
        return false;
    }

    public InputStream b(String str) {
        String str2 = this.f417033a + str;
        if (w6.k(str2 + ".wlock")) {
            return null;
        }
        try {
            return w6.F(str2);
        } catch (IOException unused) {
            return null;
        }
    }

    public OutputStream c(String str) {
        x1 x1VarM;
        String str2 = this.f417033a;
        try {
            if (!w6.v(str2)) {
                z7 z7VarA = z7.a(str2);
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, false, false);
                    if (!str3.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (!(z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null && x1VarM.f199922f)) {
                    w6.h(str2);
                    w6.v(str2);
                }
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AppBrandSimpleImageLoader.DefaultDiskCache", "openWrite mkdirs e=%s", th6);
        }
        String str4 = str2 + str;
        String str5 = str4 + ".wlock";
        w6.h(str5);
        w6.g(str5, true);
        w6.T(str5, new byte[1], 0, 1);
        try {
            w6.h(str4);
            w6.g(str4, true);
            return new j(this, w6.L(str4, false), str5);
        } catch (IOException e16) {
            m2.n("MicroMsg.AppBrandSimpleImageLoader.DefaultDiskCache", e16, "openWrite fileName %s, parent exists[%b]", str, Boolean.valueOf(w6.k(str2)));
            return null;
        }
    }
}
