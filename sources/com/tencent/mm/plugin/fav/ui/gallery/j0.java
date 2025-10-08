package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.security.NoSuchAlgorithmException;
import vz1.d2;
import wq4.al0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class j0 {

    /* renamed from: a */
    public final d2 f95395a;

    /* renamed from: b */
    public final zk0 f95396b;

    public j0(d2 d2Var, zk0 zk0Var) {
        this.f95395a = d2Var;
        this.f95396b = zk0Var;
    }

    public String a() throws NoSuchAlgorithmException {
        boolean zB = b();
        zk0 zk0Var = this.f95396b;
        if (zB) {
            return zk0Var.G;
        }
        if (d() || c()) {
            return vz1.o1.U(zk0Var);
        }
        String strX = vz1.o1.x(zk0Var);
        z7 z7VarA = z7.a(strX);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        return z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false ? strX : vz1.o1.U(zk0Var);
    }

    public boolean b() {
        al0 al0Var;
        zk0 zk0Var = this.f95396b;
        return (zk0Var.I != 4 || (al0Var = zk0Var.A1) == null || al0Var.f394877x == null) ? false : true;
    }

    public boolean c() {
        return this.f95396b.I == 15;
    }

    public boolean d() {
        return this.f95396b.I == 4;
    }
}
