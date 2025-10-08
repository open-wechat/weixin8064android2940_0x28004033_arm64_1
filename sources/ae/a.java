package ae;

import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.File;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes4.dex */
public final class a implements b {

    /* renamed from: d */
    public final String f2570d;

    public a(String uin, String appId) {
        String str;
        o.g(uin, "uin");
        o.g(appId, "appId");
        this.f2570d = "";
        synchronized (vj0.b.class) {
            str = vj0.b.D() + "appbrand/wxaudio/";
        }
        r6 r6VarJ = r6.j(new File(str));
        if (r6VarJ != null) {
            String strO = r6VarJ.o();
            o.f(strO, "getAbsolutePath(...)");
            strO = i0.l(strO, "/", false) ? strO : strO.concat("/");
            StringBuilder sb6 = new StringBuilder();
            sb6.append(strO);
            sb6.append(z2.a(uin + '#' + appId));
            String string = sb6.toString();
            this.f2570d = string;
            z7 z7VarA = z7.a(string);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!z7VarA.f199965f.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                return;
            }
            w6.v(string);
        }
    }
}
