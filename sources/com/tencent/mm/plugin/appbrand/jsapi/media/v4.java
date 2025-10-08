package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.vfs.e8;

/* loaded from: classes10.dex */
public class v4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x4 f77248d;

    public v4(x4 x4Var) {
        this.f77248d = x4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x4 x4Var = this.f77248d;
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(x4Var.f77282f);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            x4Var.f77280d.f76840d = -2;
            x4Var.finishProcess(x4Var.f77280d);
        } else {
            x4Var.f77280d.f76840d = -1;
            x4Var.f77280d.f76841e = x4Var.i(x4Var.f77282f, x4Var.f77281e.f76839h);
            x4Var.finishProcess(x4Var.f77280d);
        }
    }
}
