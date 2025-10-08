package com.tencent.mm.chatroom.ui;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ma implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ na f61388d;

    public ma(na naVar) {
        this.f61388d = naVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        com.tencent.mm.storage.d3 d3Var;
        String str;
        if (this.f61388d.f61420e.T6()) {
            SelectMemberUI selectMemberUI = this.f61388d.f61420e;
            selectMemberUI.f61036m.w(selectMemberUI.f61032f.getText().toString());
            return false;
        }
        SelectMemberUI selectMemberUI2 = this.f61388d.f61420e;
        ab abVar = selectMemberUI2.f61037n;
        String string = selectMemberUI2.f61032f.getText().toString();
        abVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectMemberAdapter", "search:%s isLoading:%s", com.tencent.mm.sdk.platformtools.x8.G1(string), Boolean.valueOf(abVar.f61103m));
        if (abVar.f61103m) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectMemberAdapter", "[setMemberListBySearch]", null);
        ArrayList arrayList = new ArrayList();
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            abVar.f61102i = abVar.f61101h;
        } else {
            for (ra raVar : abVar.f61101h) {
                if (raVar != null && (d3Var = raVar.f61503a) != null) {
                    if (d3Var.F0() == null || !d3Var.F0().contains(string)) {
                        String strH1 = d3Var.h1();
                        com.tencent.mm.storage.e2 e2Var = abVar.f61098e;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(SeeRoomMemberUI.L6(e2Var, strH1)) && SeeRoomMemberUI.L6(e2Var, d3Var.h1()).contains(string)) {
                            arrayList.add(raVar);
                        } else if (d3Var.k2() != null && d3Var.k2().contains(string)) {
                            arrayList.add(raVar);
                        } else if (d3Var.Y0() != null && d3Var.Y0().contains(string)) {
                            arrayList.add(raVar);
                        } else if (d3Var.y0() != null && d3Var.y0().contains(string)) {
                            arrayList.add(raVar);
                        } else if (d3Var.h1() != null && d3Var.h1().contains(string)) {
                            arrayList.add(raVar);
                        } else if (!d3Var.u2()) {
                            com.tencent.mm.storage.v9 v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(d3Var.h1());
                            if (v9VarG0 != null && (str = v9VarG0.field_conRemark) != null && str.contains(string)) {
                                arrayList.add(raVar);
                            }
                        }
                    } else {
                        arrayList.add(raVar);
                    }
                }
            }
            abVar.f61102i = arrayList;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new ua(abVar));
        return false;
    }
}
