package com.tencent.mm.ui.chatting.gallery;

import android.graphics.BitmapFactory;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f189292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189293e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelimage.e0 f189294f;

    public r0(String str, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var) {
        this.f189292d = str;
        this.f189293e = i8Var;
        this.f189294f = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.app.u0 u0Var;
        String str = this.f189292d;
        try {
            BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
            com.tencent.mm.storage.i8 i8Var = this.f189293e;
            if (optionsJ0 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", "[-] Fail to get bmp opts. msgId:%s, msgSvrId:%s", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()));
                return;
            }
            boolean zE4 = com.tencent.mm.storage.d3.E4(i8Var.V0());
            com.tencent.mm.app.t0 t0Var = com.tencent.mm.app.t0.IMAGE;
            if (zE4) {
                u0Var = new com.tencent.mm.app.u0(2, t0Var, null);
                if (i8Var.J0() == 1) {
                    u0Var.f51194b = nt0.w1.s();
                    u0Var.f51195c = i8Var.V0();
                } else {
                    u0Var.f51194b = nt0.g9.s(i8Var.j());
                    u0Var.f51195c = i8Var.V0();
                }
            } else {
                u0Var = new com.tencent.mm.app.u0(1, t0Var, null);
                if (i8Var.J0() == 1) {
                    u0Var.f51194b = nt0.w1.s();
                    u0Var.f51195c = i8Var.V0();
                } else {
                    u0Var.f51194b = i8Var.V0();
                    u0Var.f51195c = nt0.w1.s();
                }
            }
            String[] strArrXh = xc3.r.INSTANCE.xh(str);
            String str2 = "";
            String str3 = strArrXh != null ? strArrXh[0] : "";
            com.tencent.mm.modelimage.e0 e0Var = this.f189294f;
            Map mapC = e0Var != null ? com.tencent.mm.sdk.platformtools.da.c(e0Var.f66897v, "msg", null) : Collections.emptyMap();
            if (mapC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", "[-] Fail to parse cdn info. msgId:%s, msgSvrId:%s", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()));
                return;
            }
            String str4 = e0Var.f66883h == 1 ? (String) mapC.get(".msg.img.$cdnbigimgurl") : (String) mapC.get(".msg.img.$cdnmidimgurl");
            u0Var.f51196d = i8Var.P0();
            u0Var.f51198f = str4 == null ? "" : str4;
            u0Var.f51199g = optionsJ0.outWidth;
            u0Var.f51200h = optionsJ0.outHeight;
            String str5 = (String) mapC.get(".msg.img.$cdnthumburl");
            if (str5 == null) {
                str5 = "";
            }
            u0Var.f51201i = str5;
            if (str4 == null) {
                str4 = "";
            }
            u0Var.f51203k = str4;
            String str6 = (String) mapC.get(".msg.img.$aeskey");
            if (str6 != null) {
                str2 = str6;
            }
            u0Var.f51204l = str2;
            u0Var.f51205m = rj.k.e(str);
            u0Var.f51206n = str3;
            if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
                List listD1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().d1(i8Var.V0());
                u0Var.f51207o = listD1 != null ? ((LinkedList) listD1).size() : 0;
            }
            com.tencent.mm.app.v0.a(u0Var);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ImageGalleryAdapter", th6, "[-] Exception was thrown when report.", new Object[0]);
        }
    }
}
