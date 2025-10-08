package com.tencent.mm.chatroom.ui;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public class eb implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fb f61222d;

    public eb(fb fbVar) {
        this.f61222d = fbVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        com.tencent.mm.storage.d3 d3Var;
        String str;
        SelectServiceNotifySenderUI selectServiceNotifySenderUI = this.f61222d.f61244e;
        mb mbVar = selectServiceNotifySenderUI.f61052i;
        String string = selectServiceNotifySenderUI.f61049f.getText().toString();
        mbVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServiceNotifyAdapter", "search:%s isLoading:%s", com.tencent.mm.sdk.platformtools.x8.G1(string), Boolean.valueOf(mbVar.f61394i));
        if (mbVar.f61394i) {
            return false;
        }
        mbVar.f61390e = string;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServiceNotifyAdapter", "[setMemberListBySearch]", null);
        ArrayList arrayList = new ArrayList();
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            mbVar.f61393h = mbVar.f61392g;
        } else {
            for (nb nbVar : mbVar.f61392g) {
                if (nbVar != null && (d3Var = nbVar.f61421a) != null) {
                    if (d3Var.F0() != null && d3Var.F0().contains(string)) {
                        arrayList.add(nbVar);
                    } else if (d3Var.k2() != null && d3Var.k2().contains(string)) {
                        arrayList.add(nbVar);
                    } else if (d3Var.Y0() != null && d3Var.Y0().contains(string)) {
                        arrayList.add(nbVar);
                    } else if (!d3Var.u2()) {
                        com.tencent.mm.storage.v9 v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(d3Var.h1());
                        if (v9VarG0 != null && (str = v9VarG0.field_conRemark) != null && str.contains(string)) {
                            arrayList.add(nbVar);
                        }
                    }
                }
            }
            mbVar.f61393h = arrayList;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new jb(mbVar, string));
        return false;
    }
}
