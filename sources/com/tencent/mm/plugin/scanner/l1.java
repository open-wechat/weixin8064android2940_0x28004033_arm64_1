package com.tencent.mm.plugin.scanner;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;

@cv4.b
/* loaded from: classes10.dex */
public class l1 extends bv4.w {

    /* renamed from: d */
    public String f149422d;

    /* renamed from: e */
    public co3.a f149423e;

    public l1() {
        new com.tencent.mm.plugin.scanner.model.w();
    }

    public static synchronized l1 da() {
        return (l1) bv4.n0.c(l1.class);
    }

    public String aa() {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().e());
        sb6.append("scanner/");
        return sb6.toString();
    }

    public co3.a fa() {
        rg0.j1.b().c();
        if (this.f149423e == null) {
            this.f149423e = new co3.a(rg0.j1.u().f345459f);
        }
        return this.f149423e;
    }

    public String ga(String str, String str2) {
        if (!rg0.j1.a() || x8.K0(str)) {
            return "";
        }
        return String.format("%s/scanbook%s_%s", this.f149422d + "image/scan/img", str2, rj.k.g(str.getBytes()));
    }

    public String ma() {
        return aa() + "scan_camera/";
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) throws IOException {
        super.onAccountInitialized(context);
        sa();
        ot4.d.b(new k1(this), "MicroMsg.scanner.SubCoreScannerdeleteOutDateImg");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        com.tencent.mm.plugin.scanner.model.w.b();
    }

    public void sa() throws IOException {
        if (this.f149422d != null) {
            String strE = rg0.j1.u().e();
            this.f149422d = strE;
            z7 z7VarA = z7.a(strE);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = a3.f199467a;
            z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            z7 z7VarA2 = z7.a(strE.concat("image/scan/img"));
            String str2 = z7VarA2.f199965f;
            if (str2 != null) {
                String strK2 = e8.k(str2, false, false);
                if (!str2.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            z2 z2VarO3 = b3Var.o(z7VarA2, null);
            if (!(!z2VarO3.a() ? false : z2VarO3.f199952a.B(z2VarO3.f199953b))) {
                z2 z2VarO4 = b3Var.o(z7VarA2, z2VarO3);
                if (z2VarO4.a()) {
                    z2VarO4.f199952a.t(z2VarO4.f199953b);
                }
            }
            z7 z7VarA3 = z7.a(strE.concat("image/scan/music"));
            String str3 = z7VarA3.f199965f;
            if (str3 != null) {
                String strK3 = e8.k(str3, false, false);
                if (!str3.equals(strK3)) {
                    z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
                }
            }
            z2 z2VarO5 = b3Var.o(z7VarA3, null);
            if (!(!z2VarO5.a() ? false : z2VarO5.f199952a.B(z2VarO5.f199953b))) {
                z2 z2VarO6 = b3Var.o(z7VarA3, z2VarO5);
                if (z2VarO6.a()) {
                    z2VarO6.f199952a.t(z2VarO6.f199953b);
                }
            }
            z7 z7VarA4 = z7.a(aa());
            String str4 = z7VarA4.f199965f;
            if (str4 != null) {
                String strK4 = e8.k(str4, false, false);
                if (!str4.equals(strK4)) {
                    z7VarA4 = new z7(z7VarA4.f199963d, z7VarA4.f199964e, strK4, z7VarA4.f199966g, z7VarA4.f199967h);
                }
            }
            z2 z2VarO7 = b3Var.o(z7VarA4, null);
            if (!(!z2VarO7.a() ? false : z2VarO7.f199952a.B(z2VarO7.f199953b))) {
                z2 z2VarO8 = b3Var.o(z7VarA4, z2VarO7);
                if (z2VarO8.a()) {
                    z2VarO8.f199952a.t(z2VarO8.f199953b);
                }
            }
            z7 z7VarA5 = z7.a(da().ma());
            String str5 = z7VarA5.f199965f;
            if (str5 != null) {
                String strK5 = e8.k(str5, false, false);
                if (!str5.equals(strK5)) {
                    z7VarA5 = new z7(z7VarA5.f199963d, z7VarA5.f199964e, strK5, z7VarA5.f199966g, z7VarA5.f199967h);
                }
            }
            z2 z2VarO9 = b3Var.o(z7VarA5, null);
            if (!(z2VarO9.a() ? z2VarO9.f199952a.B(z2VarO9.f199953b) : false)) {
                z2 z2VarO10 = b3Var.o(z7VarA5, z2VarO9);
                if (z2VarO10.a()) {
                    z2VarO10.f199952a.t(z2VarO10.f199953b);
                }
            }
            w6.u(da().ma());
        }
    }
}
