package com.tencent.mm.ui.chatting.component;

import android.os.Bundle;
import android.view.animation.Animation;
import com.tencent.mm.ui.chatting.ChattingFooterMoreBtnBar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@ym.c(exportInterface = hx4.x.class)
/* loaded from: classes7.dex */
public class e5 extends a implements rn0.i1, hx4.x {

    /* renamed from: q */
    public static final com.tencent.mm.sdk.platformtools.m6 f187304q = new com.tencent.mm.sdk.platformtools.m6(5, "MicroMsg.ChattingMoreBtnBarHelper", 1);

    /* renamed from: e */
    public ChattingFooterMoreBtnBar f187305e;

    /* renamed from: f */
    public com.tencent.mm.ui.tools.k7 f187306f;

    /* renamed from: h */
    public com.tencent.mm.storage.d3 f187308h;

    /* renamed from: i */
    public boolean f187309i;

    /* renamed from: n */
    public Animation f187311n;

    /* renamed from: g */
    public boolean f187307g = false;

    /* renamed from: m */
    public boolean f187310m = true;

    /* renamed from: o */
    public String f187312o = "";

    /* renamed from: p */
    public boolean f187313p = false;

    public static void i0(e5 e5Var, List list) {
        e5Var.getClass();
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        StringBuilder sb8 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
            rn0.q qVarU = rn0.q.u(i8Var.j());
            int i16 = qVarU == null ? 0 : qVarU.f347435i;
            sb6.append(i8Var.P0());
            sb7.append(i8Var.getType());
            sb8.append(i16);
            sb6.append("|");
            sb7.append("|");
            sb8.append("|");
        }
        int iK = e5Var.f186947d.k();
        HashMap map = new HashMap();
        map.put("msgid", sb6.toString());
        map.put("msgtype", sb7.toString());
        map.put("submsgtype", sb8.toString());
        map.put("chat_name", e5Var.f186947d.v());
        map.put("enter_sessionid", e5Var.f186947d.f315269q);
        map.put("enter_type", Integer.valueOf(bw.f0.a(iK)));
        map.put("view_id", "yuanbao_msg_share");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 34004);
    }

    @Override // rn0.i1
    public boolean C3() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        if (this.f187307g) {
            j0();
        }
    }

    @Override // rn0.i1
    public void d2(rn0.h1 h1Var) {
    }

    public void j0() {
        this.f186947d.e().j(false, this.f187306f);
        ChattingFooterMoreBtnBar chattingFooterMoreBtnBar = this.f187305e;
        if (chattingFooterMoreBtnBar != null) {
            chattingFooterMoreBtnBar.setVisibility(8);
        }
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class));
        kVar.R = false;
        kVar.h(null);
        kVar.f186784s1 = kVar.f186785t1;
        kVar.f186786u1 = kVar.f186787v1;
        kVar.f186788w1 = kVar.f186790x1;
        kVar.f186792y1 = kVar.f186793z1;
        kVar.A1 = kVar.B1;
        com.tencent.mm.ui.chatting.component.biz.a aVar = (com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class));
        aVar.getClass();
        rg0.j1.e().k(new com.tencent.mm.ui.chatting.component.biz.e(aVar), 500L);
        ((tg) ((hx4.l1) this.f186947d.f315255c.a(hx4.l1.class))).k0();
        this.f187307g = false;
        this.f186947d.f315257e.U();
        m0();
        ((l7) ((hx4.e0) this.f186947d.f315255c.a(hx4.e0.class))).j0();
        ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).A0();
        this.f186947d.w();
        com.tencent.mm.ui.chatting.t3.a();
    }

    public List k0() {
        LinkedList linkedList = new LinkedList();
        Iterator it = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).U.iterator();
        while (it.hasNext()) {
            g73.a aVar = (g73.a) it.next();
            linkedList.add(sn0.g0.ch(aVar.a(), aVar.f236580a));
        }
        Collections.sort(linkedList, new d5(this));
        return linkedList;
    }

    public void l0() {
        com.tencent.mm.ui.tools.k7 k7Var = this.f187306f;
        if (k7Var != null) {
            k7Var.b();
            this.f187306f.f197216i = null;
        }
    }

    public final void m0() {
        if (this.f187307g) {
            this.f186947d.U(false);
        } else {
            ((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).A0();
        }
        ((vk) ((hx4.e2) this.f186947d.f315255c.a(hx4.e2.class))).v0();
    }

    @Override // rn0.i1
    public void o6(rn0.h1 h1Var) {
        j0();
    }

    @Override // rn0.i1
    public boolean w1() {
        return true;
    }

    @Override // rn0.i1
    public boolean x6() {
        return this.f187310m;
    }

    @Override // rn0.i1
    public void z1(Bundle bundle) {
    }

    @Override // rn0.i1
    public void z6(rn0.h1 h1Var) {
        this.f186947d.Y();
        j0();
    }
}
