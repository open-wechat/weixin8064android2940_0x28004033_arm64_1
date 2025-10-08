package com.tencent.mm.pluginsdk.model.app;

import android.content.Intent;
import com.tencent.mm.plugin.sandbox.SubCoreSandBox;
import com.tencent.mm.sandbox.updater.Updater;
import com.tencent.mm.sandbox.updater.UpdaterService;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.Map;
import nt0.g9;
import tq4.lf;

/* loaded from: classes9.dex */
public class b {

    /* renamed from: a */
    public final int f178606a;

    /* renamed from: b */
    public final String f178607b;

    /* renamed from: c */
    public final int f178608c;

    /* renamed from: d */
    public final String f178609d;

    /* renamed from: e */
    public final String f178610e;

    /* renamed from: f */
    public final long f178611f;

    /* renamed from: g */
    public final long f178612g;

    public b(String str) {
        Map mapC = da.c(str, "msg", null);
        String str2 = (String) mapC.get(".msg.appmsg.des");
        this.f178610e = str2;
        int iO = x8.O((String) mapC.get(".msg.alphainfo.clientVersion"), 0);
        this.f178606a = iO;
        String str3 = (String) mapC.get(".msg.alphainfo.url");
        this.f178607b = str3;
        int iO2 = x8.O((String) mapC.get(".msg.alphainfo.size"), 0);
        this.f178608c = iO2;
        String str4 = (String) mapC.get(".msg.alphainfo.md5");
        this.f178609d = str4;
        long jU = x8.U((String) mapC.get(".msg.alphainfo.maxAge"), 0L);
        this.f178611f = jU;
        long jU2 = x8.U((String) mapC.get(".msg.alphainfo.expireTime"), 0L);
        this.f178612g = jU2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphaUpdateInfo", "updateInfo, content:%s, clientVersion:%d, url:%s, size:%d, md5:%s, desc:%s, maxAge:%d, expireTime:%d", str, Integer.valueOf(iO), str3, Integer.valueOf(iO2), str4, str2, Long.valueOf(jU), Long.valueOf(jU2));
    }

    public static void a() {
        rg0.j1.u().d().w(352273, null);
        rg0.j1.u().d().w(352274, null);
    }

    public static b c() {
        String str = (String) rg0.j1.u().d().l(352273, "");
        if (!x8.K0(str)) {
            b bVar = new b(str);
            if (bVar.f() && !bVar.e()) {
                return bVar;
            }
            a();
        }
        return null;
    }

    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphaUpdateInfo", "downloadInSilence.", null);
        if (!f() || e()) {
            return;
        }
        boolean z16 = false;
        if (x8.D1(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SilentDownloadApkAtWiFi"), 0) == 0) {
            boolean z17 = com.tencent.mm.sdk.platformtools.w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a) && ((((Integer) rg0.j1.u().d().l(7, 0)).intValue() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0);
            if ((com.tencent.mm.sdk.platformtools.a0.f181946a & 1) == 0) {
                z16 = z17;
            }
        }
        if (!z16) {
            d();
            return;
        }
        int i16 = this.f178608c;
        Integer numValueOf = Integer.valueOf(i16);
        String str = this.f178609d;
        String str2 = this.f178610e;
        String str3 = this.f178607b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphaUpdateInfo", "go to download, %s, %d, %s, %s", str, numValueOf, str2, str3);
        e73.f fVar = (e73.f) bv4.n0.c(e73.f.class);
        String strReplaceFirst = str2.replaceFirst("(\n)*<a.*</a>(\n)*", "\n");
        ((SubCoreSandBox) fVar).getClass();
        int i17 = Updater.f181840o;
        Intent intent = new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) UpdaterService.class);
        intent.putExtra("intent_client_version", lf.f366626g);
        intent.putExtra("intent_update_type", 4);
        intent.putExtra("intent_extra_desc", strReplaceFirst);
        intent.putExtra("intent_extra_md5", str);
        intent.putExtra("intent_extra_size", i16);
        intent.putExtra("intent_extra_download_url", new String[]{str3});
        intent.putExtra("intent_extra_updateMode", com.tencent.mm.sdk.platformtools.a0.f181946a);
        intent.putExtra("intent_extra_marketUrl", com.tencent.mm.sdk.platformtools.a0.f181952g);
        intent.putExtra("intent_extra_run_in_foreground", true);
        intent.putExtra("intent_extra_download_mode", 2);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 45L, 1L, true);
        gu4.f0.e(intent, "sandbox", true, oq4.l.e("sandbox"));
    }

    public void d() {
        i8 i8Var = new i8();
        i8Var.h1(g9.m("weixin", x8.i1()));
        i8Var.setType(1);
        i8Var.g1(this.f178610e);
        x8.G1(i8Var.j());
        i8Var.p1(0);
        i8Var.G1("weixin");
        i8Var.C1(3);
        g9.x(i8Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphaUpdateInfo", "insertUpdateTextMsg", null);
        a();
    }

    public boolean e() {
        boolean z16 = System.currentTimeMillis() - ((Long) rg0.j1.u().d().l(352274, Long.valueOf(System.currentTimeMillis()))).longValue() > this.f178611f || System.currentTimeMillis() > this.f178612g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphaUpdateInfo", "isExpired: %b", Boolean.valueOf(z16));
        return z16;
    }

    public boolean f() {
        boolean z16 = (this.f178606a <= lf.f366626g || x8.K0(this.f178607b) || x8.K0(this.f178609d) || x8.K0(this.f178610e)) ? false : true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphaUpdateInfo", "isValid %b", Boolean.valueOf(z16));
        return z16;
    }
}
