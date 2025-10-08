package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public final class i3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j3 f131259d;

    /* renamed from: e */
    public final /* synthetic */ String f131260e;

    /* renamed from: f */
    public final /* synthetic */ String f131261f;

    /* renamed from: g */
    public final /* synthetic */ Context f131262g;

    public i3(j3 j3Var, String str, String str2, Context context) {
        this.f131259d = j3Var;
        this.f131260e = str;
        this.f131261f = str2;
        this.f131262g = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ls1.h hVar;
        j3 j3Var = this.f131259d;
        String str = this.f131260e;
        String str2 = this.f131261f;
        Context context = this.f131262g;
        j3Var.getClass();
        String str3 = wk5.i0.r(str2, ".", "", false) + System.currentTimeMillis() + ".patch";
        String str4 = q7.b("gameDownload") + "/gameApk/patch/";
        z7 z7VarA = z7.a(str4);
        String str5 = z7VarA.f199965f;
        if (str5 != null) {
            String strK = e8.k(str5, false, false);
            if (!str5.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
        com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        String str6 = str4 + str3;
        com.tencent.mm.sdk.platformtools.m2.j("patchApkChannel", "gamelog.jsapi, gamedownload, download patch path  = " + str6, null);
        hx.y1 y1Var = (hx.y1) bv4.n0.c(hx.y1.class);
        e3 e3Var = new e3(str2, j3Var, context, str6);
        gx.a2 a2Var = (gx.a2) y1Var;
        a2Var.getClass();
        synchronized (ls1.h.class) {
            if (ls1.h.f300229c == null) {
                ls1.h.f300229c = new ls1.h();
            }
            hVar = ls1.h.f300229c;
        }
        hVar.a(str, str6, 0, new gx.z1(a2Var, e3Var));
    }
}
