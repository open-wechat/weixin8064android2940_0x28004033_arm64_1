package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f188804e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ aw0.t2 f188805f;

    public b1(com.tencent.mm.storage.i8 i8Var, String str, aw0.t2 t2Var) {
        this.f188803d = i8Var;
        this.f188804e = str;
        this.f188805f = t2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.app.u0 u0Var;
        com.tencent.mm.storage.i8 i8Var = this.f188803d;
        try {
            boolean zE4 = com.tencent.mm.storage.d3.E4(i8Var.V0());
            com.tencent.mm.app.t0 t0Var = com.tencent.mm.app.t0.VIDEO;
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
            e80.x0 x0VarB = MultiMediaVideoChecker.f147146a.b(this.f188804e);
            if (x0VarB == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", "[-] Fail to get video data info, skip reporting. msgId:%s, msgSvrId:%s", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()));
                return;
            }
            aw0.t2 t2Var = this.f188805f;
            Map mapC = t2Var != null ? com.tencent.mm.sdk.platformtools.da.c(t2Var.g(), "msg", null) : Collections.emptyMap();
            if (mapC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryAdapter", "[-] Fail to parse recv xml. msgId:%s, msgSvrId:%s", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()));
                return;
            }
            u0Var.f51196d = i8Var.P0();
            String str = (String) mapC.get(".msg.videomsg.$cdnvideourl");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            u0Var.f51198f = str;
            u0Var.f51199g = x0VarB.f219710a;
            u0Var.f51200h = x0VarB.f219711b;
            String str3 = (String) mapC.get(".msg.videomsg.$cdnthumburl");
            if (str3 == null) {
                str3 = "";
            }
            u0Var.f51201i = str3;
            u0Var.f51202j = (int) x0VarB.f219713d;
            String str4 = (String) mapC.get(".msg.videomsg.$cdnvideourl");
            if (str4 == null) {
                str4 = "";
            }
            u0Var.f51203k = str4;
            String str5 = (String) mapC.get(".msg.videomsg.$aeskey");
            if (str5 == null) {
                str5 = "";
            }
            u0Var.f51204l = str5;
            String str6 = (String) mapC.get(".msg.videomsg.$md5");
            if (str6 != null) {
                str2 = str6;
            }
            u0Var.f51205m = str2;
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
