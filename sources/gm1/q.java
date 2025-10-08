package gm1;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public class q implements yy0.o0 {

    /* renamed from: b */
    public static final String f254493b;

    /* renamed from: c */
    public static final String f254494c;

    /* renamed from: a */
    public final String f254495a;

    static {
        String str = vj0.b.D() + "card";
        f254493b = str;
        f254494c = str + "/video";
    }

    public q(String str) {
        this.f254495a = null;
        this.f254495a = str;
    }

    public static String m(String str) throws NoSuchAlgorithmException {
        return String.format("%s/%s", f254493b, rj.k.g(str.getBytes()));
    }

    @Override // yy0.o0
    public boolean a() {
        return true;
    }

    @Override // yy0.o0
    public void b(yy0.m0 m0Var, String str) {
    }

    @Override // yy0.o0
    public yy0.n0 c() {
        return null;
    }

    @Override // yy0.o0
    public String d() {
        return this.f254495a;
    }

    @Override // yy0.o0
    public String e() {
        return this.f254495a;
    }

    @Override // yy0.o0
    public Bitmap f() {
        return null;
    }

    @Override // yy0.o0
    public void g() {
    }

    @Override // yy0.o0
    public String h() {
        return this.f254495a;
    }

    @Override // yy0.o0
    public boolean i() {
        return false;
    }

    @Override // yy0.o0
    public void j(String str, boolean z16) {
    }

    @Override // yy0.o0
    public Bitmap k(Bitmap bitmap, yy0.m0 m0Var, String str) {
        if (yy0.m0.NET == m0Var) {
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, l(), false);
            } catch (IOException unused) {
                try {
                    z7 z7VarA = z7.a(l());
                    String str2 = z7VarA.f199965f;
                    if (str2 != null) {
                        String strK = e8.k(str2, false, false);
                        if (!str2.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    z2 z2VarO = a3.f199467a.o(z7VarA, null);
                    if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                        z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
                        if (z2VarO2.a()) {
                            z2VarO2.f199952a.t(z2VarO2.f199953b);
                        }
                    }
                    m2.s("MicroMsg.CardSimpleGetPicStrategy", " retry saving bitmap", null);
                    com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, l(), false);
                } catch (IOException e16) {
                    m2.n("MicroMsg.CardSimpleGetPicStrategy", e16, "", new Object[0]);
                    m2.s("MicroMsg.CardSimpleGetPicStrategy", "save bitmap fail", null);
                }
            }
        }
        m0Var.toString();
        return bitmap;
    }

    @Override // yy0.o0
    public String l() throws NoSuchAlgorithmException {
        return String.format("%s/%s", f254493b, rj.k.g(this.f254495a.getBytes()));
    }
}
