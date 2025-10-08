package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import com.tencent.mm.autogen.events.NotifyMulitTaskIconShowEvent;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import wq4.ag4;
import wq4.bg4;
import wq4.dg4;

@ym.c(exportInterface = hx4.z0.class)
/* loaded from: classes9.dex */
public final class he extends a implements ym.e {

    /* renamed from: e */
    public nx4.c f187504e;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        Activity activityG;
        nx4.c cVar = this.f187504e;
        if (cVar == null || (activityG = cVar.g()) == null) {
            return;
        }
        if (!((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).ga(activityG)) {
            NotifyMulitTaskIconShowEvent notifyMulitTaskIconShowEvent = new NotifyMulitTaskIconShowEvent();
            notifyMulitTaskIconShowEvent.f51894g.f214165a = true;
            notifyMulitTaskIconShowEvent.e();
            return;
        }
        dg4 dg4Var = (dg4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(activityG, 5, dg4.class);
        if (dg4Var != null) {
            dg4Var.set(9, Boolean.TRUE);
            bg4 bg4Var = (bg4) dg4Var.getCustom(7);
            if (bg4Var != null) {
                bg4Var.set(6, 1L);
                if (nt0.kc.c() >= dg4Var.getLong(1)) {
                    bg4Var.set(5, Long.valueOf(bg4Var.getLong(5) + (nt0.kc.c() - dg4Var.getLong(1))));
                    dg4Var.set(1, Long.valueOf(nt0.kc.c()));
                }
            }
            ag4 ag4Var = (ag4) dg4Var.getCustom(10);
            if (ag4Var != null && nt0.kc.c() >= ag4Var.getLong(0)) {
                ag4Var.set(3, Long.valueOf(ag4Var.getLong(3) + (nt0.kc.c() - ag4Var.getLong(0))));
                ag4Var.set(0, Long.valueOf(nt0.kc.c()));
            }
            ag4 ag4Var2 = (ag4) dg4Var.getCustom(12);
            if (ag4Var2 != null && nt0.kc.c() >= ag4Var2.getLong(0)) {
                ag4Var2.set(3, Long.valueOf(ag4Var2.getLong(3) + (nt0.kc.c() - ag4Var2.getLong(0))));
                ag4Var2.set(0, Long.valueOf(nt0.kc.c()));
            }
            ag4 ag4Var3 = (ag4) dg4Var.getCustom(11);
            if (ag4Var3 == null || nt0.kc.c() < ag4Var3.getLong(0)) {
                return;
            }
            ag4Var3.set(3, Long.valueOf(ag4Var3.getLong(3) + (nt0.kc.c() - ag4Var3.getLong(0))));
            ag4Var3.set(0, Long.valueOf(nt0.kc.c()));
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        Activity activityG;
        nx4.c cVar = this.f187504e;
        if (cVar == null || (activityG = cVar.g()) == null) {
            return;
        }
        if (!((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).ga(activityG)) {
            NotifyMulitTaskIconShowEvent notifyMulitTaskIconShowEvent = new NotifyMulitTaskIconShowEvent();
            notifyMulitTaskIconShowEvent.f51894g.f214165a = true;
            notifyMulitTaskIconShowEvent.e();
            return;
        }
        dg4 dg4Var = (dg4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(activityG, 5, dg4.class);
        if (dg4Var != null) {
            dg4Var.set(9, Boolean.FALSE);
            dg4Var.set(1, Long.valueOf(nt0.kc.c()));
            ag4 ag4Var = (ag4) dg4Var.getCustom(11);
            if (ag4Var != null) {
                ag4Var.set(0, Long.valueOf(nt0.kc.c()));
            }
            ag4 ag4Var2 = (ag4) dg4Var.getCustom(10);
            if (ag4Var2 != null) {
                ag4Var2.set(0, Long.valueOf(nt0.kc.c()));
            }
            ag4 ag4Var3 = (ag4) dg4Var.getCustom(12);
            if (ag4Var3 == null) {
                return;
            }
            ag4Var3.set(0, Long.valueOf(nt0.kc.c()));
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        this.f187504e = cVar;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        Activity activityG;
        r93.c cVarDa;
        nx4.c cVar = this.f187504e;
        if (cVar == null || (activityG = cVar.g()) == null || (cVarDa = ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(activityG)) == null) {
            return;
        }
        ((MultiTaskUIC) cVarDa).G3(false);
    }
}
