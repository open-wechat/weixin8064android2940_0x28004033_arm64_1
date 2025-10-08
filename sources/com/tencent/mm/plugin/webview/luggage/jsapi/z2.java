package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import tq4.kf;
import wq4.fr3;
import wq4.ik6;
import wq4.ur3;

/* loaded from: classes6.dex */
public class z2 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public zc.b f172497a;

    /* renamed from: b, reason: collision with root package name */
    public String f172498b;

    public z2(zc.b bVar, String str) {
        this.f172497a = bVar;
        this.f172498b = str;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        fr3 fr3Var;
        zc.b bVar = this.f172497a;
        if (bVar == null) {
            return;
        }
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPreVerify", "errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
            b(str);
            return;
        }
        ur3 ur3Var = (ur3) oVar.f66621b.f66604a;
        if (ur3Var == null || (fr3Var = ur3Var.f411896d) == null || fr3Var.f399330d != 0) {
            b(str);
            return;
        }
        com.tencent.mm.plugin.webview.luggage.c4 c4Var = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).K;
        String str2 = this.f172498b;
        c4Var.getClass();
        if (!x8.K0(str2)) {
            com.tencent.mm.plugin.webview.luggage.e0 e0Var = c4Var.f172125d;
            if (!x8.K0(e0Var.u())) {
                c4Var.f172122a.put(c4Var.a(e0Var.u()), str2);
            }
        }
        com.tencent.mm.plugin.webview.luggage.c4 c4Var2 = ((com.tencent.mm.plugin.webview.luggage.e0) this.f172497a.f443391a).K;
        String str3 = this.f172498b;
        String str4 = ur3Var.f411899g;
        c4Var2.getClass();
        if (!x8.K0(str3) && !x8.K0(str4)) {
            c4Var2.f172124c.put(str3, str4);
        }
        com.tencent.mm.plugin.webview.ui.tools.jsapi.q qVar = new com.tencent.mm.plugin.webview.ui.tools.jsapi.q(this.f172498b, ur3Var);
        com.tencent.mm.plugin.webview.luggage.c4 c4Var3 = ((com.tencent.mm.plugin.webview.luggage.e0) this.f172497a.f443391a).K;
        com.tencent.mm.plugin.webview.luggage.e0 e0Var2 = c4Var3.f172125d;
        if (!x8.K0(e0Var2.u())) {
            c4Var3.f172123b.put(c4Var3.a(e0Var2.u()), qVar);
        }
        LinkedList linkedList = ur3Var.f411897e;
        zc.d dVar = this.f172497a.f443391a;
        JsapiPermissionWrapper jsapiPermissionWrapperH = ((com.tencent.mm.plugin.webview.luggage.e0) dVar).f172144J.h(((com.tencent.mm.plugin.webview.luggage.e0) dVar).u());
        if (jsapiPermissionWrapperH == null) {
            b("");
            return;
        }
        if (!x8.L0(linkedList)) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ik6 ik6Var = (ik6) it.next();
                tq4.m mVarB = kf.b(ik6Var.f401682d);
                if (mVarB != null) {
                    int i18 = mVarB.f366635c;
                    int iD = jsapiPermissionWrapperH.d(i18);
                    int i19 = ik6Var.f401683e;
                    if (iD != i19) {
                        jsapiPermissionWrapperH.h(i18, (byte) i19);
                    }
                }
            }
        }
        if (((com.tencent.mm.plugin.webview.luggage.e0) this.f172497a.f443391a).D != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreVerify", "updateFloatBallIcon:%s", ur3Var.f411899g);
            ((com.tencent.mm.plugin.webview.luggage.e0) this.f172497a.f443391a).D.a2(ur3Var.f411899g);
        }
        if (((com.tencent.mm.plugin.webview.luggage.e0) this.f172497a.f443391a).E != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreVerify", "updateFloatBallIcon:%s", ur3Var.f411899g);
            com.tencent.mm.plugin.webview.luggage.x3 x3Var = ((com.tencent.mm.plugin.webview.luggage.e0) this.f172497a.f443391a).E;
            String icon = ur3Var.f411899g;
            x3Var.getClass();
            kotlin.jvm.internal.o.g(icon, "icon");
            if (x3Var.f172656z == null) {
                x3Var.K(icon);
            }
        }
        zc.d dVar2 = this.f172497a.f443391a;
        if (((com.tencent.mm.plugin.webview.luggage.e0) dVar2).F != null) {
            HandOffURL handOffURL = ((com.tencent.mm.plugin.webview.luggage.e0) dVar2).F;
            String str5 = ur3Var.f411899g;
            if (str5 == null) {
                str5 = "";
            }
            handOffURL.setIcon(str5);
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(((com.tencent.mm.plugin.webview.luggage.e0) this.f172497a.f443391a).F);
        }
        b("");
    }

    public final void b(String str) {
        if (x8.K0(str)) {
            this.f172497a.a();
        } else {
            this.f172497a.c(str, null);
        }
        kk4.d0.l(((com.tencent.mm.plugin.webview.luggage.e0) this.f172497a.f443391a).s(), System.currentTimeMillis());
        this.f172497a = null;
        this.f172498b = null;
    }
}
