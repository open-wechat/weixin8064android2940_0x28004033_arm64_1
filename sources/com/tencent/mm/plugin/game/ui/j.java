package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.provider.Settings;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import tq4.lf;

/* loaded from: classes9.dex */
public abstract class j implements View.OnClickListener {

    /* renamed from: e, reason: collision with root package name */
    public final Context f132986e;

    /* renamed from: g, reason: collision with root package name */
    public String f132988g;

    /* renamed from: h, reason: collision with root package name */
    public FileDownloadTaskInfo f132989h;

    /* renamed from: i, reason: collision with root package name */
    public gl.p3 f132990i;

    /* renamed from: m, reason: collision with root package name */
    public int f132991m;

    /* renamed from: n, reason: collision with root package name */
    public String f132992n;

    /* renamed from: o, reason: collision with root package name */
    public String f132993o;

    /* renamed from: d, reason: collision with root package name */
    public int f132985d = -1;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.game.model.b f132987f = null;

    public j(Context context) {
        this.f132986e = context;
    }

    public final void a(boolean z16) {
        long jB;
        if (z16) {
            com.tencent.mm.plugin.game.model.b bVar = this.f132987f;
            com.tencent.mm.plugin.game.model.b0.g(bVar.f250658J, bVar.P, bVar.f131780i2, bVar.field_appId, null, "app_update");
        } else {
            com.tencent.mm.plugin.game.model.b bVar2 = this.f132987f;
            com.tencent.mm.plugin.game.model.b0.g(bVar2.f250658J, bVar2.P, bVar2.f131780i2, bVar2.field_appId, null, this.f132993o);
        }
        com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
        com.tencent.mm.plugin.game.model.b bVar3 = this.f132987f;
        t0Var.f91787a = bVar3.f250658J;
        t0Var.f91788b = bVar3.f131789r2;
        t0Var.f91789c = bVar3.f131790s2;
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        com.tencent.mm.plugin.game.model.b bVar4 = this.f132987f;
        Context context = this.f132986e;
        t0Var.f91790d = ((cs.c) i0Var).ya(context, bVar4);
        com.tencent.mm.plugin.game.model.b bVar5 = this.f132987f;
        t0Var.f91793g = bVar5.field_appId;
        t0Var.f91791e = bVar5.P;
        t0Var.f91795i = true;
        t0Var.f91792f = 1;
        t0Var.f91794h = bVar5.field_packageName;
        t0Var.f91798l = bVar5.f131780i2;
        if (bVar5.f131791t2 == 1) {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            jB = com.tencent.mm.plugin.downloader.model.r0.i().c(t0Var);
        } else {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
        }
        long j16 = jB;
        Long lValueOf = Long.valueOf(j16);
        com.tencent.mm.plugin.game.model.b bVar6 = this.f132987f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommonGameClickLinstener", " add download task result:[%d], appid[%s]\uff0cdownloaerType[%d]", lValueOf, bVar6.field_appId, Integer.valueOf(bVar6.f131791t2));
        com.tencent.mm.plugin.game.model.f.m(context, this.f132987f.field_appId);
        com.tencent.mm.plugin.game.model.b bVar7 = this.f132987f;
        ns1.c cVar = new ns1.c(bVar7.field_appId, bVar7.f131780i2, j16, "", null, 0);
        ((gx.r1) ((hx.t1) bv4.n0.c(hx.t1.class))).getClass();
        ns1.b.c(9, cVar);
    }

    public void b(boolean z16) {
        Context context = this.f132986e;
        if (!com.tencent.mm.sdk.platformtools.w4.s(context)) {
            co.a.makeText(context, context.getString(R.string.f48053fm1), 0).show();
            com.tencent.mm.plugin.game.model.b0.b().e(this.f132987f.field_appId, 803, false, null);
            return;
        }
        rg0.j1.i();
        if (!rg0.j1.u().l()) {
            co.a.makeText(context, context.getString(R.string.f48055fm3), 0).show();
            com.tencent.mm.plugin.game.model.b0.b().e(this.f132987f.field_appId, 804, false, null);
            return;
        }
        hx.u1 u1Var = (hx.u1) bv4.n0.c(hx.u1.class);
        long j16 = this.f132987f.f131790s2;
        ((gx.t1) u1Var).getClass();
        if (!com.tencent.mm.plugin.downloader.model.u0.a(j16)) {
            hx.u1 u1Var2 = (hx.u1) bv4.n0.c(hx.u1.class);
            long j17 = this.f132987f.f131790s2;
            ((gx.t1) u1Var2).getClass();
            if (!com.tencent.mm.plugin.downloader.model.u0.c(j17)) {
                co.a.makeText(context, context.getString(R.string.f48054fm2), 0).show();
                com.tencent.mm.plugin.game.model.b0.b().e(this.f132987f.field_appId, 804, false, null);
                return;
            }
        }
        if (lf.f366621b.toLowerCase().contains("xiaomi")) {
            try {
                if (Settings.Secure.getInt(context.getContentResolver(), "install_non_market_apps") == 0 && !context.getSharedPreferences("game_center_pref", 0).getBoolean("show_open_download_authority_tips", false)) {
                    tw4.e1.k(this.f132986e, R.string.fpi, R.string.fpj, R.string.fm_, R.string.f46319sg, false, new h(this), new i(this));
                    context.getSharedPreferences("game_center_pref", 0).edit().putBoolean("show_open_download_authority_tips", true).commit();
                }
            } catch (Settings.SettingNotFoundException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommonGameClickLinstener", "SettingNotFoundException ; %S", e16.getMessage());
            }
        }
        if (!x8.K0(this.f132987f.f250658J) && !x8.K0(this.f132987f.P)) {
            Context context2 = this.f132986e;
            com.tencent.mm.plugin.game.model.b bVar = this.f132987f;
            com.tencent.mm.game.report.l.g(context2, bVar.f131779h2, bVar.f131780i2, bVar.f131781j2, 4, bVar.field_appId, this.f132991m, bVar.f131777f2, this.f132992n);
            if (com.tencent.mm.sdk.platformtools.w4.y(context)) {
                a(z16);
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, this.f132987f.field_appId, 4, "", this.f132987f.f250658J, 2);
            Context context3 = this.f132986e;
            tw4.e1.C(context3, context3.getString(R.string.l5x), context.getString(R.string.l5y), context.getString(R.string.l5q), context.getString(R.string.f46319sg), false, new f(this, z16), new g(this), R.color.aaq);
            return;
        }
        if (x8.K0(this.f132987f.Q)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommonGameClickLinstener", "downloadApk fail, gpDownloadUrl is null", null);
        } else {
            ((m70.c) ((n70.y) bv4.n0.c(n70.y.class))).aa(context, this.f132987f.Q);
        }
        if (x8.K0(this.f132987f.f250658J)) {
            com.tencent.mm.plugin.game.model.b0.b().e(this.f132987f.field_appId, 700, false, null);
        }
        if (x8.K0(this.f132987f.P)) {
            com.tencent.mm.plugin.game.model.b0.b().e(this.f132987f.field_appId, com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX, false, null);
        }
    }
}
