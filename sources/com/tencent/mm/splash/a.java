package com.tencent.mm.splash;

import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a */
    public static String f183155a;

    public static boolean a() {
        String str = f183155a;
        if (str == null) {
            j.d("MicroMsg.FigLeaf", "request, not init.", new Object[0]);
            return false;
        }
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        r6 r6Var = new r6(f183155a + "/main-process-blocking");
        if (r6Var.m()) {
            r6Var.l();
        }
        return r6Var.k();
    }
}
