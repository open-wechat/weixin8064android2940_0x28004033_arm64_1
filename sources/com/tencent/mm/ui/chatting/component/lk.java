package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.ui.LauncherUI;
import java.util.List;

/* loaded from: classes7.dex */
public class lk extends a implements ym.e, com.tencent.mm.modelbase.u0, ht4.x0, ht4.o0 {
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        nt0.n8.e().a(137, this);
        ((ht4.y0) nt0.n8.b().r()).a(this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        nt0.n8.e().s(137, this);
        if (rg0.j1.a()) {
            ((ht4.y0) nt0.n8.b().r()).e(this);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        nt0.n8.e().s(137, this);
        if (rg0.j1.a()) {
            ((ht4.y0) nt0.n8.b().r()).e(this);
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) throws Resources.NotFoundException {
        if (!this.f186947d.f315261i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VerifyUserComponent", "onNotifyChange fragment not foreground, return", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VerifyUserComponent", "onNotifyChange " + i16, null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(this.f186947d.v(), true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            return;
        }
        if (d3VarN != this.f186947d.s() || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.S0())) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.S0())) {
                d3VarN.U1(this.f186947d.s().S0());
            }
            if (!com.tencent.mm.storage.d3.G3(this.f186947d.v())) {
                this.f186947d.O(d3VarN, null);
            }
            ((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).B();
            ((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).F0(false);
            this.f186947d.G();
        }
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) throws Resources.NotFoundException {
        g(0, null, null);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.storage.d3 d3VarN = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VerifyUserComponent", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " sceneType:" + n1Var.getType(), null);
        this.f186947d.b();
        nx4.c cVar = this.f186947d;
        if (!cVar.f315261i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VerifyUserComponent", "onSceneEnd fragment not foreground, return", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.U0(cVar.g())) {
            Activity activityG = this.f186947d.g();
            if (!(com.tencent.mm.ui.ic.a(activityG, i16, i17, str, 7) || com.tencent.mm.plugin.account.ui.d.a(activityG, i16, i17, new Intent().setClass(activityG, LauncherUI.class).putExtra("Intro_Switch", true).putExtra("animation_pop_in", true).addFlags(67108864), str)) && i16 == 0 && i17 == 0 && n1Var.getType() == 137) {
                List list = ((com.tencent.mm.pluginsdk.model.a3) n1Var).f178570f;
                if (list == null || list.contains(this.f186947d.s().h1())) {
                    com.tencent.mm.storage.d3 d3VarS = this.f186947d.s();
                    com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(d3VarS.h1(), true);
                    if (d3VarN2 != null && ((int) d3VarN2.f61774x2) != 0) {
                        d3VarN = d3VarN2;
                    } else if (((com.tencent.mm.storage.o3) nt0.n8.b().r()).l0(d3VarS)) {
                        d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(d3VarS.h1(), true);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChattingLogic", "insert contact failed, username = " + d3VarS.h1(), null);
                    }
                    if (d3VarN != null) {
                        nt0.b2.k0(d3VarN);
                    }
                }
            }
        }
    }
}
