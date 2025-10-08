package kh3;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.mm.wallet_core.f;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import rj.k;
import yy0.m0;
import yy0.n0;
import yy0.o0;

/* loaded from: classes3.dex */
public class a implements o0 {

    /* renamed from: b, reason: collision with root package name */
    public static final String f289504b = f.a();

    /* renamed from: a, reason: collision with root package name */
    public final String f289505a;

    public a(String str) {
        this.f289505a = str;
    }

    @Override // yy0.o0
    public boolean a() {
        return true;
    }

    @Override // yy0.o0
    public void b(m0 m0Var, String str) {
    }

    @Override // yy0.o0
    public n0 c() {
        return null;
    }

    @Override // yy0.o0
    public String d() {
        return this.f289505a;
    }

    @Override // yy0.o0
    public String e() {
        return this.f289505a;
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
        return this.f289505a;
    }

    @Override // yy0.o0
    public boolean i() {
        return false;
    }

    @Override // yy0.o0
    public void j(String str, boolean z16) {
    }

    @Override // yy0.o0
    public Bitmap k(Bitmap bitmap, m0 m0Var, String str) {
        if (m0.NET == m0Var) {
            try {
                x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, l(), false);
            } catch (IOException unused) {
                try {
                    z7 z7VarA = z7.a(f289504b);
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
                    m2.s("MicroMsg.WalletGetPicStrategy", " retry saving bitmap", null);
                    x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, l(), false);
                } catch (IOException e16) {
                    m2.n("MicroMsg.WalletGetPicStrategy", e16, "", new Object[0]);
                    m2.s("MicroMsg.WalletGetPicStrategy", "save bitmap fail", null);
                }
            }
        }
        m0Var.toString();
        return bitmap;
    }

    @Override // yy0.o0
    public String l() throws NoSuchAlgorithmException {
        String str = this.f289505a;
        if (x8.K0(str)) {
            m2.s("MicroMsg.WalletGetPicStrategy", "getStoragePath: but url is null", null);
            return null;
        }
        return String.format("%s/%s", f289504b, k.g(str.getBytes()));
    }
}
