package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RevokeNativeMsgEvent;
import dl.es;
import wq4.et5;
import wq4.fv;

/* loaded from: classes7.dex */
public class ag implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f186988a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bg f186989b;

    public ag(bg bgVar, com.tencent.mm.storage.i8 i8Var) {
        this.f186989b = bgVar;
        this.f186988a = i8Var;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        bg bgVar = this.f186989b;
        boolean z16 = false;
        if (i16 == 0 && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            if (fVar2 == null) {
                bgVar.f186947d.b();
                return null;
            }
            fv fvVar = (fv) fVar2;
            if (fvVar.f399411d != 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceRevokeComponent", "show alert dialog: %s", fvVar.f399412e);
                Activity activityG = bgVar.f186947d.g();
                com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                aVar.f198335s = ((fv) fVar.f66523d).f399412e;
                aVar.f198338v = c05.b.a(activityG).getString(R.string.f46426vj);
                et5 et5Var = ((fv) fVar.f66523d).f399414g;
                if (et5Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(et5Var.f398505d) && !com.tencent.mm.sdk.platformtools.x8.K0(((fv) fVar.f66523d).f399414g.f398506e)) {
                    et5 et5Var2 = ((fv) fVar.f66523d).f399414g;
                    aVar.f198338v = et5Var2.f398506e;
                    aVar.f198339w = et5Var2.f398505d;
                    aVar.E = new zf(this, fVar);
                    aVar.Z = true;
                }
                com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(activityG, R.style.f50314wd);
                g0Var.e(aVar);
                com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
                if (a0Var != null) {
                    a0Var.a(g0Var.f198412r);
                }
                g0Var.show();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceRevokeComponent", "revoke_ticket: %s", fvVar.f399413f);
                boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(((fv) fVar.f66523d).f399413f);
                com.tencent.mm.storage.i8 i8Var = this.f186988a;
                if (zK0) {
                    bgVar.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceRevokeComponent", "do revoke local remittance msg", null);
                    i8Var.p1(0);
                    i8Var.setType(268445456);
                    i8Var.g1(bgVar.f186947d.q().getString(R.string.b5s));
                    i8Var.t3(bgVar.f186947d.q().getString(R.string.b5s));
                    i8Var.t1(i8Var.F | 4);
                    p53.o1.f324448a.j(i8Var);
                    ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
                    RevokeNativeMsgEvent revokeNativeMsgEvent = new RevokeNativeMsgEvent();
                    long msgId = i8Var.getMsgId();
                    es esVar = revokeNativeMsgEvent.f52061g;
                    esVar.f212741a = msgId;
                    esVar.f212743c = i8Var.V0();
                    revokeNativeMsgEvent.e();
                    ((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).ya(i8Var.V0(), i8Var.getMsgId(), i8Var.P0());
                    Object objL = nt0.n8.b().q().l(290818, 0);
                    nt0.n8.b().q().w(290818, Integer.valueOf((objL != null ? com.tencent.mm.sdk.platformtools.x8.O(objL.toString(), 0) : 0) + 1));
                    boolean zN2 = i8Var.n2();
                    com.tencent.mm.modelstat.g gVar = com.tencent.mm.modelstat.g.revoke;
                    if (zN2) {
                        j50.v vVar = (j50.v) bv4.n0.c(j50.v.class);
                        int iA = rn0.u.a(i8Var);
                        ((i50.a) vVar).getClass();
                        com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
                        if (hVar.b()) {
                            hVar.c(i8Var, gVar, iA);
                        }
                    } else {
                        ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).getClass();
                        com.tencent.mm.modelstat.h hVar2 = com.tencent.mm.modelstat.h.f67379f;
                        if (hVar2.b()) {
                            hVar2.c(i8Var, gVar, 0);
                        }
                    }
                } else {
                    ((mg) ((hx4.j1) bgVar.f186947d.f315255c.a(hx4.j1.class))).i0(i8Var, ((fv) fVar.f66523d).f399413f);
                    z16 = true;
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceRevokeComponent", "net error, do skip", null);
        }
        if (!z16) {
            bgVar.f186947d.b();
        }
        return null;
    }
}
