package c30;

import android.graphics.Bitmap;
import bv4.n0;
import bv4.w;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.f2;
import com.tencent.mm.modelimage.g2;
import com.tencent.mm.modelimage.x1;
import com.tencent.mm.modelimage.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import d30.c0;
import d30.d0;
import d30.e0;
import d30.j0;
import d30.l0;
import d30.m0;
import d30.y;
import d30.z;
import rd5.t0;

@cv4.b
/* loaded from: classes7.dex */
public class i extends w implements m0, z, c0, d0 {
    public void Ba(String str) {
        com.tencent.mm.modelimage.j jVarDa = c2.da();
        jVarDa.getClass();
        if (x8.K0(str)) {
            m2.s("MicroMsg.CdnImageService", "stop load fail, url is empty", null);
        } else {
            jVarDa.f66949a.remove(str);
        }
    }

    public void aa(String str, l0 l0Var) {
        com.tencent.mm.modelimage.m2 m2VarBa = c2.Ba();
        m2VarBa.getClass();
        if (x3.e()) {
            m2VarBa.b(str, l0Var);
            return;
        }
        ((t0) t0.f344539d).B(new g2(m2VarBa, str, l0Var));
    }

    public void da(String str, y yVar) {
        c2.da().a(str, true, yVar);
    }

    public Bitmap fa(String str) {
        return c2.da().b(str);
    }

    public e0 ga() {
        return c2.ya();
    }

    public j0 ma() {
        if (((x1) n0.c(x1.class)).f67099d == null) {
            ((x1) n0.c(x1.class)).f67099d = new z1();
        }
        return ((x1) n0.c(x1.class)).f67099d;
    }

    public void sa(String str, l0 l0Var) {
        com.tencent.mm.modelimage.m2 m2VarBa = c2.Ba();
        m2VarBa.getClass();
        if (x3.e()) {
            m2VarBa.d(str, "", l0Var);
            return;
        }
        ((t0) t0.f344539d).B(new f2(m2VarBa, str, "", l0Var));
    }

    public void ya(String str, Bitmap bitmap) {
        c2.da().c(str, bitmap);
    }
}
