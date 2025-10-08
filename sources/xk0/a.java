package xk0;

import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f424352a;

    public a() {
        this.f424352a = "";
        String str = w6.i(q7.b("magicSclCover"), true) + '/';
        if (str != null) {
            String strConcat = str.concat("/startup/cover/");
            this.f424352a = strConcat;
            z7 z7VarA = z7.a(strConcat);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                return;
            }
            w6.v(strConcat);
        }
    }
}
