package com.tencent.mm.plugin.wear.model;

import android.os.Looper;
import bu0.x2;
import bv4.n0;
import com.tencent.mm.autogen.events.WearHardDeviceEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import dl.j20;
import ht4.x0;
import ht4.y0;
import nt0.b2;
import nt0.n8;
import nt0.w6;
import nt0.x7;
import wq4.uv6;

/* loaded from: classes10.dex */
public class o implements u0 {

    /* renamed from: d */
    public boolean f171407d;

    /* renamed from: e */
    public final IListener f171408e;

    /* renamed from: f */
    public final x0 f171409f;

    /* renamed from: g */
    public final e4 f171410g;

    public o() {
        WearBizLogic$1 wearBizLogic$1 = new IListener<WearHardDeviceEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wear.model.WearBizLogic$1
            public WearBizLogic$1(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -251498934;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WearHardDeviceEvent wearHardDeviceEvent = (WearHardDeviceEvent) iEvent;
                if (!(wearHardDeviceEvent instanceof WearHardDeviceEvent)) {
                    return false;
                }
                j20 j20Var = wearHardDeviceEvent.f52324g;
                int i16 = j20Var.f213227a;
                o oVar = this.f171366d;
                if (i16 == 2) {
                    m2.j("MicroMsg.Wear.WearBizLogic", "receive register response, deviceId=%s | isSuccess=%b", j20Var.f213229c, Boolean.valueOf(j20Var.f213228b));
                    if (!j20Var.f213228b) {
                        return false;
                    }
                    oVar.a();
                    return false;
                }
                if (i16 == 5) {
                    m2.j("MicroMsg.Wear.WearBizLogic", "receive send response, deviceId=%s | isSuccess=%b", j20Var.f213229c, Boolean.valueOf(j20Var.f213228b));
                    return false;
                }
                if (i16 != 6) {
                    if (i16 != 8) {
                        if (i16 != 9) {
                            return false;
                        }
                        oVar.a();
                        return false;
                    }
                    m2.j("MicroMsg.Wear.WearBizLogic", "receive auth response, deviceId=%s | isSuccess=%b", j20Var.f213229c, Boolean.valueOf(j20Var.f213228b));
                    boolean z16 = j20Var.f213228b;
                    oVar.f171407d = z16;
                    if (!z16) {
                        return false;
                    }
                    oVar.a();
                    return false;
                }
                uv6 uv6Var = g.fa().f171413c.f229384a;
                if (uv6Var == null || !uv6Var.f412014d.equals(j20Var.f213229c)) {
                    m2.j("MicroMsg.Wear.WearBizLogic", "request is null or request.LocalNodeId is not same!", null);
                    return false;
                }
                m2.j("MicroMsg.Wear.WearBizLogic", "request step count deviceId=%s", j20Var.f213229c);
                boolean zC = oVar.c(j20Var.f213229c);
                boolean zB = oVar.b();
                if (zC && oVar.f171407d && zB) {
                    g.ya().a(new j(oVar));
                    return false;
                }
                m2.j("MicroMsg.Wear.WearBizLogic", "isRegister=%b | isFocus=%b | isAuth=%b", Boolean.valueOf(zC), Boolean.valueOf(zB), Boolean.valueOf(oVar.f171407d));
                return false;
            }
        };
        this.f171408e = wearBizLogic$1;
        k kVar = new k(this);
        this.f171409f = kVar;
        this.f171410g = new e4(Looper.getMainLooper(), (d4) new l(this), true);
        wearBizLogic$1.alive();
        ((y0) n8.b().r()).a(kVar);
    }

    public void a() {
        uv6 uv6Var = g.fa().f171413c.f229384a;
        if (uv6Var == null) {
            m2.e("MicroMsg.Wear.WearBizLogic", "get connect wear data error", null);
            return;
        }
        if (!b()) {
            boolean zBooleanValue = ((Boolean) n8.b().q().l(327825, Boolean.FALSE)).booleanValue();
            m2.j("MicroMsg.Wear.WearBizLogic", "auto focus biz contact %b", Boolean.valueOf(zBooleanValue));
            if (zBooleanValue) {
                return;
            }
            if (x8.P0(a3.f181960a)) {
                m2.j("MicroMsg.Wear.WearBizLogic", "oversea user, forbid biz auto focus logic", null);
                return;
            } else {
                g.ya().a(new m(this, null));
                g.ya().a(new n(this, uv6Var));
                return;
            }
        }
        if (!c(uv6Var.f412014d)) {
            m2.j("MicroMsg.Wear.WearBizLogic", "start to register device %s", uv6Var.f412014d);
            g.ya().a(new n(this, uv6Var));
            return;
        }
        if (this.f171407d) {
            e4 e4Var = this.f171410g;
            if (e4Var.e()) {
                m2.j("MicroMsg.Wear.WearBizLogic", "start step count timer", null);
                e4Var.c(3600000L, 3600000L);
            } else {
                m2.j("MicroMsg.Wear.WearBizLogic", "stop timer and restart step count timer", null);
                e4Var.d();
                e4Var.c(3600000L, 3600000L);
            }
            d(uv6Var);
            return;
        }
        m2.j("MicroMsg.Wear.WearBizLogic", "start to auth device %s", uv6Var.f412014d);
        String str = uv6Var.f412014d;
        if (this.f171407d || !c(str)) {
            return;
        }
        m2.j("MicroMsg.Wear.WearBizLogic", "auth device, deviceId=%s | deviceType=%s", str, "gh_43f2581f6fd6");
        WearHardDeviceEvent wearHardDeviceEvent = new WearHardDeviceEvent();
        j20 j20Var = wearHardDeviceEvent.f52324g;
        j20Var.f213227a = 7;
        j20Var.f213229c = str;
        j20Var.f213230d = "gh_43f2581f6fd6";
        wearHardDeviceEvent.e();
    }

    public final boolean b() {
        return ((o3) n8.b().r()).n("gh_43f2581f6fd6", true).u2();
    }

    public final boolean c(String str) {
        WearHardDeviceEvent wearHardDeviceEvent = new WearHardDeviceEvent();
        j20 j20Var = wearHardDeviceEvent.f52324g;
        j20Var.f213227a = 3;
        j20Var.f213229c = str;
        j20Var.f213230d = "gh_43f2581f6fd6";
        wearHardDeviceEvent.e();
        m2.j("MicroMsg.Wear.WearBizLogic", "isRegister: %b", Boolean.valueOf(j20Var.f213228b));
        return j20Var.f213228b;
    }

    public void d(uv6 uv6Var) {
        if (uv6Var == null) {
            m2.j("MicroMsg.Wear.WearBizLogic", "request is null", null);
            return;
        }
        WearHardDeviceEvent wearHardDeviceEvent = new WearHardDeviceEvent();
        j20 j20Var = wearHardDeviceEvent.f52324g;
        j20Var.f213227a = 6;
        j20Var.f213229c = uv6Var.f412014d;
        wearHardDeviceEvent.e();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        vj.o oVarB;
        if (n1Var instanceof eh4.a) {
            n8.e().s(x31.b.CTRL_INDEX, this);
            if (i16 != 0 || i17 != 0) {
                m2.e("MicroMsg.Wear.WearBizLogic", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                return;
            }
            eh4.a aVar = (eh4.a) n1Var;
            String str2 = aVar.f221343f;
            WearHardDeviceEvent wearHardDeviceEvent = new WearHardDeviceEvent();
            j20 j20Var = wearHardDeviceEvent.f52324g;
            j20Var.f213227a = 1;
            j20Var.f213229c = str2;
            j20Var.f213230d = aVar.f221344g;
            wearHardDeviceEvent.e();
            return;
        }
        if (n1Var instanceof com.tencent.mm.pluginsdk.model.a3) {
            n8.e().s(30, this);
            if (i16 != 0 || i17 != 0) {
                m2.e("MicroMsg.Wear.WearBizLogic", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                if (i16 == 4 && i17 == -24 && !x8.K0(str)) {
                    ((em.a) ((em.k) n0.c(em.k.class))).Fa(a3.f181960a, str);
                    return;
                }
                return;
            }
            String strL = ((com.tencent.mm.pluginsdk.model.a3) n1Var).L();
            m2.j("MicroMsg.Wear.WearBizLogic", "bind fitness contact %s success", strL);
            d3 d3VarN = ((o3) n8.b().r()).n("gh_43f2581f6fd6", true);
            if (d3VarN == null || x8.K0(strL)) {
                m2.e("MicroMsg.Wear.WearBizLogic", "respUsername == " + strL + ", contact = " + d3VarN, null);
            } else {
                if (d3.u4(d3VarN.h1())) {
                    String strH1 = d3VarN.h1();
                    if (strH1 == null) {
                        strH1 = "";
                    }
                    oVarB = bu0.z.b(strH1);
                    if (oVarB != null) {
                        oVarB.field_username = strL;
                    }
                    x2.Ka().e(strH1);
                    d3VarN.P1(strH1);
                } else {
                    oVarB = null;
                }
                d3VarN.c2(strL);
                if (((int) d3VarN.f61774x2) == 0) {
                    ((o3) n8.b().r()).i0(d3VarN);
                }
                if (((int) d3VarN.f61774x2) <= 0) {
                    m2.e("MicroMsg.Wear.WearBizLogic", "addContact : insert contact failed", null);
                } else {
                    b2.k0(d3VarN);
                    d3 d3VarN2 = ((o3) n8.b().r()).n(d3VarN.h1(), true);
                    if (oVarB != null) {
                        x2.Ka().insert(oVarB);
                    } else {
                        vj.o oVarB2 = bu0.z.b(d3VarN2.h1());
                        if (oVarB2 == null || oVarB2.Z0()) {
                            ((w6) x7.a()).f(d3VarN2.h1(), "");
                            ((com.tencent.mm.feature.avatar.w) ((rt.c0) n0.c(rt.c0.class))).Ia(d3VarN2.h1());
                        } else if (d3VarN2.J4()) {
                            ((w6) x7.a()).f(d3VarN2.h1(), "");
                            ((com.tencent.mm.feature.avatar.w) ((rt.c0) n0.c(rt.c0.class))).Ia(d3VarN2.h1());
                        }
                    }
                }
            }
            x2.Ka().replace(x2.Ka().g1(d3VarN.h1()));
            n8.b().q().w(327825, Boolean.TRUE);
            a();
        }
    }
}
