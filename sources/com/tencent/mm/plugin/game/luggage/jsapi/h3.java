package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class h3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JSONObject f131245d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131246e;

    /* renamed from: f */
    public final /* synthetic */ j3 f131247f;

    /* renamed from: g */
    public final /* synthetic */ Context f131248g;

    public h3(JSONObject jSONObject, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var, j3 j3Var, Context context) {
        this.f131245d = jSONObject;
        this.f131246e = q5Var;
        this.f131247f = j3Var;
        this.f131248g = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject = this.f131245d;
        if (jSONObject == null) {
            this.f131246e.a("input data is empty", null);
            return;
        }
        String strOptString = jSONObject.optString("patchDownloadUrl");
        String strOptString2 = this.f131245d.optString("pkgName");
        boolean zOptBoolean = this.f131245d.optBoolean("isServerPatch");
        if (strOptString2 == null || strOptString2.length() == 0) {
            this.f131246e.a("pkgName is null or empty", null);
        }
        j3 j3Var = this.f131247f;
        JSONObject data = this.f131245d;
        kotlin.jvm.internal.o.f(data, "$data");
        j3Var.getClass();
        String strOptString3 = data.optString("appId");
        ns1.c cVar = j3Var.f131282e;
        cVar.f314004a = strOptString3;
        cVar.f314005b = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        cVar.f314021r = data.optInt(TPDownloadProxyEnum.USER_SSID, 0);
        cVar.f314019p = data.optInt("uiarea", 0);
        cVar.f314020q = data.optInt("noticeId", 0);
        cVar.f314016m = data.optString("extInfo");
        com.tencent.mm.plugin.game.commlib.util.e eVar = com.tencent.mm.plugin.game.commlib.util.g.f130999b;
        eVar.a();
        eVar.getClass();
        cVar.f314023t = (String) com.tencent.mm.plugin.game.commlib.util.g.f131000c.b(eVar, com.tencent.mm.plugin.game.commlib.util.e.f130997a[0]);
        if (zOptBoolean) {
            hx.t1 t1Var = (hx.t1) bv4.n0.c(hx.t1.class);
            ns1.c cVar2 = this.f131247f.f131282e;
            ((gx.r1) t1Var).getClass();
            ns1.b.c(32, cVar2);
        } else {
            hx.t1 t1Var2 = (hx.t1) bv4.n0.c(hx.t1.class);
            ns1.c cVar3 = this.f131247f.f131282e;
            ((gx.r1) t1Var2).getClass();
            ns1.b.c(31, cVar3);
        }
        dv2.a aVar = (dv2.a) bv4.n0.c(dv2.a.class);
        kotlin.jvm.internal.o.d(strOptString2);
        dv2.b bVarD = aVar.d(strOptString2);
        if (bVarD == null) {
            if (zOptBoolean) {
                j3.h(this.f131247f, strOptString, strOptString2, this.f131246e, this.f131248g);
                return;
            } else {
                j3.g(this.f131247f, this.f131248g, strOptString2, this.f131246e);
                return;
            }
        }
        bVarD.field_startTime = System.currentTimeMillis();
        bVarD.field_isServerPatch = zOptBoolean;
        j3 j3Var2 = this.f131247f;
        j3Var2.j(j3Var2.f131282e, bVarD);
        ((dv2.a) bv4.n0.c(dv2.a.class)).pg(bVarD);
        if (!zOptBoolean) {
            if (bVarD.field_taskStatus != 2) {
                j3.g(this.f131247f, this.f131248g, strOptString2, this.f131246e);
                return;
            }
            if (!w6.k(bVarD.field_newChannelApkPath)) {
                j3.g(this.f131247f, this.f131248g, strOptString2, this.f131246e);
                return;
            }
            hx.y1 y1Var = (hx.y1) bv4.n0.c(hx.y1.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String str = bVarD.field_newChannelApkPath;
            ns1.c cVar4 = this.f131247f.f131282e;
            ((gx.a2) y1Var).getClass();
            rs1.l.b(context, str, new rs1.i(cVar4));
            this.f131246e.a(null, null);
            return;
        }
        int i16 = bVarD.field_taskStatus;
        if (i16 == 1) {
            if (!w6.k(bVarD.field_patchPath)) {
                j3.h(this.f131247f, strOptString, strOptString2, this.f131246e, this.f131248g);
                return;
            } else {
                ((rd5.t0) rd5.t0.f344539d).g(new f3(this.f131247f, this.f131248g, strOptString2, bVarD));
                this.f131246e.a(null, null);
                return;
            }
        }
        if (i16 != 2) {
            return;
        }
        if (!w6.k(bVarD.field_newChannelApkPath)) {
            if (!w6.k(bVarD.field_patchPath)) {
                j3.h(this.f131247f, strOptString, strOptString2, this.f131246e, this.f131248g);
                return;
            } else {
                ((rd5.t0) rd5.t0.f344539d).g(new g3(this.f131247f, this.f131248g, strOptString2, bVarD));
                this.f131246e.a(null, null);
                return;
            }
        }
        hx.y1 y1Var2 = (hx.y1) bv4.n0.c(hx.y1.class);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str2 = bVarD.field_newChannelApkPath;
        ns1.c cVar5 = this.f131247f.f131282e;
        ((gx.a2) y1Var2).getClass();
        rs1.l.b(context2, str2, new rs1.i(cVar5));
        this.f131246e.a(null, null);
    }
}
