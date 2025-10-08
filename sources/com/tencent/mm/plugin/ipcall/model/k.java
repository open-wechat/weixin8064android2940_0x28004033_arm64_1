package com.tencent.mm.plugin.ipcall.model;

import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.r6;
import mv0.f0;
import mv0.g0;
import mv0.i0;
import mv0.r0;
import nt0.n8;
import rg0.j1;

/* loaded from: classes8.dex */
public class k implements u0 {

    /* renamed from: g, reason: collision with root package name */
    public static k f134004g;

    /* renamed from: d, reason: collision with root package name */
    public int f134005d = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f134006e = false;

    /* renamed from: f, reason: collision with root package name */
    public final IListener f134007f;

    public k() {
        final b0 b0Var = b0.f50648d;
        this.f134007f = new IListener<DynamicConfigUpdatedEvent>(b0Var) { // from class: com.tencent.mm.plugin.ipcall.model.IPCallCoutryConfigUpdater$1
            {
                this.__eventId = -443124368;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((DynamicConfigUpdatedEvent) iEvent) instanceof DynamicConfigUpdatedEvent) {
                    r2 r2VarQ = n8.b().q();
                    y2 y2Var = y2.USERINFO_IPCALL_COUNTRY_CODE_RESTRCTION_INT;
                    int iIntValue = ((Integer) r2VarQ.m(y2Var, 0)).intValue();
                    int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("WeChatOutCountryCodeRestrictionPackageID", 0);
                    if (iIntValue != iB) {
                        n8.b().q().x(y2Var, Integer.valueOf(iB));
                        ((cx.c) ((dx.n) n0.c(dx.n.class))).getClass();
                        r0.fa().q0(26);
                        j jVarA = j.a();
                        jVarA.getClass();
                        try {
                            r6 r6Var = new r6(vj0.b.e() + "ipcallCountryCodeConfig.cfg");
                            if (r6Var.m()) {
                                r6Var.l();
                            }
                            jVarA.f134003c = false;
                            jVarA.f134002b.clear();
                        } catch (Exception e16) {
                            m2.e("MicroMsg.IPCallCountryCodeConfig", "deleteRestrictionCountryConfigIfExist, error: %s", e16.getMessage());
                        }
                        this.f133988d.d(true);
                    }
                }
                return false;
            }
        };
    }

    public static k a() {
        if (f134004g == null) {
            f134004g = new k();
        }
        return f134004g;
    }

    public final void b() {
        this.f134006e = false;
        this.f134005d = 0;
        n8.b().q().x(y2.USERINFO_IPCALL_COUNTRY_CODE_LASTUPDATE_TIME_LONG, Long.valueOf(System.currentTimeMillis()));
    }

    public final void c() {
        ((cx.c) ((dx.n) n0.c(dx.n.class))).getClass();
        i0[] i0VarArrO0 = r0.fa().O0(26);
        n8.e().g(new g0(26, i0VarArrO0 != null && i0VarArrO0.length > 0));
    }

    public void d(boolean z16) {
        if (!j1.a()) {
            m2.j("MicroMsg.IPCallCoutryConfigUpdater", "tryUpdate, acc not ready", null);
            return;
        }
        if (this.f134006e) {
            m2.j("MicroMsg.IPCallCoutryConfigUpdater", "tryUpdate updating", null);
            return;
        }
        if (!z16) {
            long jLongValue = ((Long) n8.b().q().m(y2.USERINFO_IPCALL_COUNTRY_CODE_LASTUPDATE_TIME_LONG, 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jLongValue != 0 && Math.abs(jCurrentTimeMillis - jLongValue) < 86400000) {
                m2.j("MicroMsg.IPCallCoutryConfigUpdater", "tryUpdate, not reach the update time limit", null);
                return;
            }
        }
        m2.j("MicroMsg.IPCallCoutryConfigUpdater", "try update now", null);
        this.f134006e = true;
        n8.e().a(e0.CTRL_INDEX, this);
        n8.e().a(160, this);
        c();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (this.f134006e) {
            boolean z16 = i16 == 0 || i17 == 0;
            if (n1Var.getType() != 159) {
                if (n1Var.getType() == 160 && z16) {
                    j.a().b(true);
                    b();
                    return;
                }
                return;
            }
            if (!z16) {
                int i18 = this.f134005d;
                if (i18 >= 3) {
                    m2.e("MicroMsg.IPCallCoutryConfigUpdater", "reach retry limit", null);
                    return;
                } else {
                    this.f134005d = i18 + 1;
                    c();
                    return;
                }
            }
            ((cx.c) ((dx.n) n0.c(dx.n.class))).getClass();
            i0[] i0VarArrO0 = r0.fa().O0(26);
            if (i0VarArrO0 == null || i0VarArrO0.length == 0) {
                b();
                return;
            }
            i0 i0Var = i0VarArrO0[0];
            int i19 = i0Var.f307249g;
            int i26 = i0Var.f307248f;
            if (i26 == 3) {
                return;
            }
            if (i26 == 5) {
                n8.e().g(new f0(i0Var.f307243a, 26));
            } else {
                j.a().b(true);
                b();
            }
        }
    }
}
