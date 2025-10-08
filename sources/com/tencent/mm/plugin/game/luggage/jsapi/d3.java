package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;

/* loaded from: classes11.dex */
public final class d3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j3 f131202d;

    /* renamed from: e */
    public final /* synthetic */ String f131203e;

    /* renamed from: f */
    public final /* synthetic */ PackageInfo f131204f;

    public d3(j3 j3Var, String str, PackageInfo packageInfo) {
        this.f131202d = j3Var;
        this.f131203e = str;
        this.f131204f = packageInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PackageInfo pkgInfo = this.f131204f;
        kotlin.jvm.internal.o.f(pkgInfo, "$pkgInfo");
        j3 j3Var = this.f131202d;
        String str = this.f131203e;
        String strK = j3Var.k(str);
        ApplicationInfo applicationInfo = pkgInfo.applicationInfo;
        if (w6.d(applicationInfo != null ? applicationInfo.sourceDir : null, strK, false) <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("patchApkChannel", "apkApplyPatch failed: COPY FILE ERROR ", null);
            return;
        }
        ((gx.a2) ((hx.y1) bv4.n0.c(hx.y1.class))).getClass();
        try {
            ls1.j.a(new r6(z7.a(strK)), "10000145");
        } catch (IOException | ls1.d unused) {
        }
        hx.y1 y1Var = (hx.y1) bv4.n0.c(hx.y1.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((gx.a2) y1Var).getClass();
        ns1.c cVar = j3Var.f131282e;
        rs1.l.b(context, strK, new rs1.i(cVar));
        dv2.b bVar = new dv2.b();
        bVar.field_isServerPatch = false;
        bVar.field_pkgName = str;
        bVar.field_taskStatus = 2;
        bVar.field_newChannelApkPath = strK;
        bVar.field_startTime = System.currentTimeMillis();
        j3Var.j(cVar, bVar);
        ((dv2.a) bv4.n0.c(dv2.a.class)).pg(bVar);
    }
}
