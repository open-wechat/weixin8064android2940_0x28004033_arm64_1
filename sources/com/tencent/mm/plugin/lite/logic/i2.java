package com.tencent.mm.plugin.lite.logic;

import android.util.Base64;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.dn4;
import wq4.nf5;
import wq4.rg0;

/* loaded from: classes12.dex */
public class i2 implements l40.f {

    /* renamed from: a */
    public final /* synthetic */ String f135349a;

    /* renamed from: b */
    public final /* synthetic */ WxaLiteAppInfo f135350b;

    /* renamed from: c */
    public final /* synthetic */ c2 f135351c;

    public i2(j2 j2Var, String str, LiteAppReporter liteAppReporter, WxaLiteAppInfo wxaLiteAppInfo, c2 c2Var) {
        this.f135349a = str;
        this.f135350b = wxaLiteAppInfo;
        this.f135351c = c2Var;
    }

    @Override // l40.f
    public void a(int i16, int i17, String str) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        String str2 = this.f135349a;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteApp.LiteAppLogic", "pay liteapp checkUpdate fail, appId: %s, errorType: %d, errorCode: %d, errorMsg: %s", str2, numValueOf, numValueOf2, str);
        if (z0.r().f135456c != null) {
            ((v1) z0.r().f135456c).fail(str2, 2);
        }
    }

    @Override // l40.f
    public void b(nf5 nf5Var) {
        boolean zIsEmpty = nf5Var.f405631d.isEmpty();
        LinkedList linkedList = nf5Var.f405631d;
        String str = this.f135349a;
        if (zIsEmpty) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "pay liteapp checkUpdate success but got no update, appId: %s, resourceList size: %d", str, Integer.valueOf(linkedList.size()));
            if (z0.r().f135456c != null) {
                ((v1) z0.r().f135456c).success(this.f135350b, 1);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "pay liteapp checkUpdate success, got no update, appId: %s, resourceList size: %d", str, Integer.valueOf(linkedList.size()));
        c2 c2Var = this.f135351c;
        if (c2Var != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c2Var.f135300e = jCurrentTimeMillis;
            c2Var.f135301f = jCurrentTimeMillis;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            dn4 dn4Var = (dn4) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "pay liteapp checkUpdate success, got update, appId: %s, resourceName: %s, version: %d, size: %d, md5: %s, url: %s, createTime: %d", this.f135349a, dn4Var.f397449e, Integer.valueOf(dn4Var.f397450f), Integer.valueOf(dn4Var.f397451g), dn4Var.f397452h, dn4Var.f397453i, Integer.valueOf(dn4Var.f397454m));
            hj1.q qVar = new hj1.q();
            qVar.f262088a = str;
            qVar.f262101n = dn4Var.f397449e;
            qVar.f262102o = dn4Var.f397450f;
            qVar.f262095h = dn4Var.f397451g;
            qVar.f262092e = dn4Var.f397452h;
            qVar.f262091d = dn4Var.f397453i;
            qVar.f262093f = "";
            qVar.f262094g = "";
            qVar.f262105r = 0;
            rg0 rg0Var = dn4Var.f397455n;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_pay_lite_app_open_pkg_compress_android, false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "liteapp pkg abtest is enable compress, appId: %s", str);
                LinkedList linkedList2 = dn4Var.f397457p;
                if (!ue.c.a(linkedList2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "onPayCheckSuccess has version meta data", null);
                    rg0 rg0VarB = z0.B(linkedList2, qVar, null);
                    if (rg0VarB != null) {
                        rg0Var = rg0VarB;
                    }
                }
            }
            if (rg0Var != null) {
                qVar.f262104q = new hj1.c(rg0Var.f409041d, Base64.decode(rg0Var.f409044g, 0), Base64.decode(rg0Var.f409043f, 0), Base64.decode(rg0Var.f409042e, 0), z0.q(dn4Var).getBytes(StandardCharsets.UTF_8));
            }
            y0.INSTANCE.b(qVar, "release", this.f135351c, null, z0.r().f135456c);
        }
    }
}
