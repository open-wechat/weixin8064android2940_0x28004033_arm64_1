package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;

/* loaded from: classes9.dex */
public class r0 extends j {
    public final boolean c(long j16) {
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
        if (aVarC != null && aVarC.field_downloadInWifi) {
            aVarC.field_downloadInWifi = false;
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        return com.tencent.mm.plugin.downloader.model.r0.i().o(j16);
    }

    public final void d() {
        com.tencent.mm.plugin.game.model.b bVar = this.f132987f;
        ns1.c cVar = new ns1.c(bVar.field_appId, bVar.f131780i2, this.f132990i.field_downloadId, "", null, 0);
        ((gx.r1) ((hx.t1) bv4.n0.c(hx.t1.class))).getClass();
        ns1.b.c(10, cVar);
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        if (!com.tencent.mm.plugin.downloader.model.r0.i().w(this.f132990i.field_downloadId)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameClickListener", "resumeDownloadTask false", null);
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.r0.i().t(this.f132990i.field_downloadId);
            b(false);
            return;
        }
        com.tencent.mm.plugin.game.model.f.m(this.f132986e, this.f132987f.field_appId);
        Context context = this.f132986e;
        com.tencent.mm.plugin.game.model.b bVar2 = this.f132987f;
        com.tencent.mm.game.report.l.g(context, bVar2.f131779h2, bVar2.f131780i2, bVar2.f131781j2, 4, bVar2.field_appId, this.f132991m, bVar2.f131777f2, this.f132992n);
    }

    public final void e() {
        Context context = this.f132986e;
        if (!com.tencent.mm.sdk.platformtools.w4.s(context)) {
            co.a.makeText(context, context.getString(R.string.f48053fm1), 0).show();
        } else if (com.tencent.mm.sdk.platformtools.w4.y(context)) {
            d();
        } else {
            Context context2 = this.f132986e;
            tw4.e1.C(context2, context2.getString(R.string.l5x), context.getString(R.string.l5y), context.getString(R.string.l5q), context.getString(R.string.f46319sg), false, new p0(this), new q0(this), R.color.aaq);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean zB;
        int iJ;
        int i16;
        if (!(view.getTag() instanceof com.tencent.mm.plugin.game.model.b)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameClickListener", "No AppInfo", null);
            return;
        }
        this.f132987f = (com.tencent.mm.plugin.game.model.b) view.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameClickListener", "Clicked appid = " + this.f132987f.field_appId, null);
        hx.q1 q1Var = (hx.q1) bv4.n0.c(hx.q1.class);
        String str = this.f132987f.field_appId;
        ((gx.p1) q1Var).getClass();
        this.f132990i = com.tencent.mm.plugin.downloader.model.m0.d(str);
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(this.f132987f.field_appId);
        this.f132989h = fileDownloadTaskInfoQ;
        long j16 = fileDownloadTaskInfoQ.f91600d;
        this.f132985d = fileDownloadTaskInfoQ.f91602f;
        this.f132988g = fileDownloadTaskInfoQ.f91603g;
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str2 = this.f132987f.field_appId;
        ((cs.c) i0Var).getClass();
        Context context = this.f132986e;
        if (com.tencent.mm.pluginsdk.model.app.w.q(context, str2)) {
            com.tencent.mm.plugin.game.model.b bVar = this.f132987f;
            if (bVar instanceof com.tencent.mm.plugin.game.model.b) {
                iJ = aw2.f.j(bVar.field_packageName);
                i16 = this.f132987f.f131782k2;
            } else {
                iJ = 0;
                i16 = 0;
            }
            if (i16 <= iJ) {
                com.tencent.mm.plugin.game.model.b bVar2 = this.f132987f;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameClickListener", "launchFromWX, appId = %s, pkg = %s, openId = %s", bVar2.field_appId, bVar2.field_packageName, bVar2.field_openId);
                Context context2 = this.f132986e;
                com.tencent.mm.plugin.game.model.b bVar3 = this.f132987f;
                com.tencent.mm.game.report.l.g(context2, bVar3.f131779h2, bVar3.f131780i2, bVar3.f131781j2, 3, bVar3.field_appId, this.f132991m, bVar3.f131777f2, this.f132992n);
                com.tencent.mm.plugin.game.model.f.j(context, this.f132987f.field_appId);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameClickListener", "AppId: %s installed, local: %d, server: %d", this.f132987f.field_appId, Integer.valueOf(iJ), Integer.valueOf(i16));
            com.tencent.mm.plugin.game.model.b bVar4 = this.f132987f;
            com.tencent.mm.plugin.game.model.b0.g(bVar4.f250658J, bVar4.P, bVar4.f131780i2, bVar4.field_appId, null, "app_update");
            FileDownloadTaskInfo fileDownloadTaskInfo = this.f132989h;
            int i17 = fileDownloadTaskInfo.f91602f;
            if (i17 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameClickListener", "pauseDownloadTask ret = " + c(fileDownloadTaskInfo.f91600d), null);
                return;
            }
            if (i17 == 2) {
                e();
                return;
            }
            if (i17 != 3) {
                b(true);
                return;
            }
            if (!com.tencent.mm.vfs.w6.k(fileDownloadTaskInfo.f91603g) || aw2.f.i(this.f132989h.f91603g) <= iJ) {
                b(true);
                return;
            }
            n70.y yVar = (n70.y) bv4.n0.c(n70.y.class);
            String str3 = this.f132989h.f91603g;
            ((m70.c) yVar).getClass();
            com.tencent.mm.pluginsdk.model.app.o1.d(context, str3, null, false);
            Context context3 = this.f132986e;
            com.tencent.mm.plugin.game.model.b bVar5 = this.f132987f;
            com.tencent.mm.game.report.l.g(context3, bVar5.f131779h2, bVar5.f131780i2, bVar5.f131781j2, 8, bVar5.field_appId, this.f132991m, bVar5.f131777f2, this.f132992n);
            return;
        }
        if (this.f132987f.P0()) {
            aw2.f.v(context, this.f132987f.f131793v2.f386364e, "game_center_hv_game", null);
            Context context4 = this.f132986e;
            com.tencent.mm.plugin.game.model.b bVar6 = this.f132987f;
            com.tencent.mm.game.report.l.g(context4, bVar6.f131779h2, bVar6.f131780i2, bVar6.f131781j2, 29, bVar6.field_appId, this.f132991m, bVar6.f131777f2, this.f132992n);
            return;
        }
        com.tencent.mm.plugin.game.model.b bVar7 = this.f132987f;
        com.tencent.mm.plugin.game.model.b0.g(bVar7.f250658J, bVar7.P, bVar7.f131780i2, bVar7.field_appId, null, this.f132993o);
        int i18 = this.f132985d;
        if (i18 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameClickListener", "pauseDownloadTask ret = " + c(this.f132989h.f91600d), null);
            return;
        }
        if (i18 == 2) {
            e();
            return;
        }
        if (i18 != 3) {
            b(false);
            return;
        }
        if (!x8.K0(this.f132988g) && com.tencent.mm.vfs.w6.k(this.f132988g)) {
            String str4 = this.f132988g;
            String str5 = this.f132990i.field_md5;
            boolean z16 = aw2.f.f10092a;
            z7 z7VarA = z7.a(str4);
            String str6 = z7VarA.f199965f;
            if (str6 != null) {
                String strK = e8.k(str6, false, false);
                if (!str6.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            String strQ = com.tencent.mm.vfs.w6.q(z7VarA.toString());
            if (x8.K0(str5) || x8.K0(strQ)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCenterUtil", "checkPkgMD5Valid, md5 is null", null);
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                zB = !z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCenterUtil", "checkPkgMD5Valid, md5 = %s, calculateMD5 = %s", str5, strQ);
                zB = str5.equalsIgnoreCase(strQ);
            }
            if (zB) {
                String str7 = this.f132987f.field_appId;
                long j17 = this.f132990i.field_downloadId;
                ((gx.a) ((hx.f1) bv4.n0.c(hx.f1.class))).getClass();
                rs1.l.a(j17, false, null);
                Context context5 = this.f132986e;
                com.tencent.mm.plugin.game.model.b bVar8 = this.f132987f;
                com.tencent.mm.game.report.l.g(context5, bVar8.f131779h2, bVar8.f131780i2, bVar8.f131781j2, 8, bVar8.field_appId, this.f132991m, bVar8.f131777f2, this.f132992n);
                return;
            }
        }
        b(false);
    }
}
