package com.tencent.mm.ui.contact;

import com.tencent.mm.R;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class ib extends o6 {
    @Override // com.tencent.mm.ui.contact.o6, com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        int i17;
        com.tencent.mm.ui.contact.item.u0 u0Var;
        if (i16 == this.f194122q) {
            return u(i16);
        }
        if (i16 < 0) {
            return null;
        }
        if (this.f194125t == 1) {
            i17 = i16 - 1;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsSelectConversationAdapter", "Actually dead branch. position=%d", Integer.valueOf(i16));
            i17 = i16;
        }
        if (!this.f194121p.moveToPosition(i17)) {
            com.tencent.mm.ui.contact.item.k0 k0Var = new com.tencent.mm.ui.contact.item.k0(4, i16);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsSelectConversationAdapter", "wrong case: %s, %s", Boolean.valueOf(this.f194121p.isClosed()), Integer.valueOf(i17));
            return k0Var;
        }
        com.tencent.mm.ui.contact.item.f0 f0Var = new com.tencent.mm.ui.contact.item.f0(i16);
        com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
        p3Var.convertFrom(this.f194121p);
        rg0.j1.i();
        f0Var.f(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().L(p3Var.l1()));
        if (f0Var.A == null) {
            rg0.j1.i();
            f0Var.f(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().f0(p3Var.l1()));
        }
        f0Var.f193914e = this.f194114f;
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(p3Var.l1())) {
            f0Var.f193922m = true;
            if (i16 == this.f194122q + 1 && (u0Var = this.F) != null) {
                this.G = true;
                u0Var.h(R.drawable.agd);
            }
        }
        if (i16 == this.f194122q - 1) {
            f0Var.f193921l = true;
        }
        String str = f0Var.f193927r;
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(str)) {
            this.f194129x++;
        }
        ((HashMap) this.f194127v).put(str, Integer.valueOf(i16 - this.f194122q));
        return f0Var;
    }

    @Override // com.tencent.mm.ui.contact.o6, com.tencent.mm.ui.contact.z4
    public void s() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationAdapter", "resetData", null);
        t();
        int i16 = this.f194124s;
        if (h5.d(i16, 4)) {
            List listC = j3.c();
            if (!com.tencent.mm.sdk.platformtools.x8.L0(listC)) {
                com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
                List list = this.f194328m;
                ht4.e0 e0Var = no.a.K1;
                this.f194120o = q3VarGa.t(listC, 3, list, null, this.f194327i, "");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationAdapter", "resetData: recent forward control switch on", null);
            com.tencent.mm.storage.q3 q3VarGa2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            List list2 = this.f194328m;
            ht4.e0 e0Var2 = no.a.K1;
            this.f194119n = q3VarGa2.D(3, list2, null, this.f194327i, "");
        } else if (h5.d(i16, 16)) {
            List listB = j3.b();
            if (!com.tencent.mm.sdk.platformtools.x8.L0(listB)) {
                com.tencent.mm.storage.q3 q3VarGa3 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
                List list3 = this.f194328m;
                ht4.e0 e0Var3 = no.a.K1;
                this.f194120o = q3VarGa3.t(listB, 5, list3, null, this.f194327i, "");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationAdapter", "resetData: recent forward control switch on", null);
            com.tencent.mm.storage.q3 q3VarGa4 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            List list4 = this.f194328m;
            ht4.e0 e0Var4 = no.a.K1;
            this.f194119n = q3VarGa4.D(5, list4, null, this.f194327i, "");
        } else {
            List listD = j3.d();
            if (!com.tencent.mm.sdk.platformtools.x8.L0(listD)) {
                com.tencent.mm.storage.q3 q3VarGa5 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
                List list5 = this.f194328m;
                ht4.e0 e0Var5 = no.a.K1;
                this.f194120o = q3VarGa5.t(listD, 1, list5, null, this.f194327i, "");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationAdapter", "resetData: recent forward control switch on", null);
            com.tencent.mm.storage.q3 q3VarGa6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            List list6 = this.f194328m;
            ht4.e0 e0Var6 = no.a.K1;
            this.f194119n = q3VarGa6.D(1, list6, null, this.f194327i, "");
        }
        int count = this.f194119n.getCount();
        this.A = count;
        if (count > 0) {
            this.f194122q = 0;
        } else {
            this.f194122q = this.f194112d.M3().getHeaderViewsCount();
        }
        this.f194121p = this.f194119n;
        h();
    }
}
