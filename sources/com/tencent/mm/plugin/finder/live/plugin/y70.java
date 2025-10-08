package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.at5;
import wq4.b15;
import wq4.cu2;
import wq4.dq2;
import wq4.eq2;
import wq4.nj3;
import wq4.qx1;
import wq4.ri1;
import wq4.tp2;
import wq4.un3;
import wq4.up2;
import wq4.ws5;
import wq4.zs5;

/* loaded from: classes3.dex */
public final class y70 extends i implements ul0 {

    /* renamed from: p, reason: collision with root package name */
    public final ViewGroup f109103p;

    /* renamed from: q, reason: collision with root package name */
    public final aj0.c f109104q;

    /* renamed from: r, reason: collision with root package name */
    public final di5.l f109105r;

    /* renamed from: s, reason: collision with root package name */
    public final qd2.t f109106s;

    /* renamed from: t, reason: collision with root package name */
    public final String f109107t;

    /* renamed from: u, reason: collision with root package name */
    public sf2.j5 f109108u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f109109v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y70(ViewGroup entranceRoot, ViewGroup shoppingWidgetRoot, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        super(shoppingWidgetRoot, statusMonitor, null);
        kotlin.jvm.internal.o.g(entranceRoot, "entranceRoot");
        kotlin.jvm.internal.o.g(shoppingWidgetRoot, "shoppingWidgetRoot");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f109103p = shoppingWidgetRoot;
        this.f109104q = statusMonitor;
        this.f109105r = lVar;
        this.f109106s = tVar;
        this.f109107t = "Finder.LiveShoppingBubblePlugin";
        this.f109109v = oh5.h.a(new w70(entranceRoot, this));
    }

    public static final void s1(y70 y70Var, qd2.m0 m0Var, boolean z16, j11.w0 w0Var, cu2 cu2Var) {
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        JSONObject jSONObject = new JSONObject();
        String string = cu2Var.getString(27);
        if (string == null) {
            string = "";
        }
        jSONObject.put("cookies", string);
        appBrandLaunchReferrer.f72894d = 1;
        appBrandLaunchReferrer.f72897g = jSONObject.toString();
        w0Var.f275975s = appBrandLaunchReferrer;
        wq4.la0 la0VarI = md2.j4.f304079a.i(w0Var);
        com.tencent.mm.plugin.appbrand.config.k kVarE = w0Var.G.e();
        uk2.b2 b2Var = uk2.b2.f373613a;
        kVarE.f73118u = b2Var.b(y70Var.S0(), m0Var, la0VarI);
        w0Var.G = kVarE.a();
        b2Var.k(w0Var);
        ld2.u.n(y70Var, null, null, new q70(z16, y70Var, m0Var, w0Var, cu2Var, null), 3, null);
    }

    public static final void t1(y70 y70Var, boolean z16) {
        di5.l lVar;
        boolean zV0 = y70Var.v0();
        com.tencent.mm.sdk.platformtools.m2.j(y70Var.f109107t, "onShoppingBubbleClick btnClick:" + z16 + " isLandscape:" + zV0, null);
        sf2.j5 j5Var = ((zd2.c6) y70Var.P0(zd2.c6.class)).f443668w;
        qd2.t tVar = j5Var instanceof qd2.t ? (qd2.t) j5Var : null;
        if (tVar != null && (lVar = y70Var.f109105r) != null) {
            lVar.invoke(tVar);
        }
        if (zV0) {
            i.q1(y70Var, "PORTRAIT_ACTION_BUBBLE_CLICK", Boolean.valueOf(z16), 0, 4, null);
        } else {
            y70Var.z1(z16, false);
        }
    }

    public static final void u1(y70 y70Var, boolean z16, qd2.m0 m0Var, j11.w0 w0Var) {
        JSONObject jSONObjectO;
        String string;
        ws5 ws5Var;
        un3 un3Var;
        y70Var.getClass();
        cu2 cu2Var = m0Var.f335606v;
        nj3 nj3Var = (nj3) cu2Var.getCustom(62);
        boolean z17 = true;
        String string2 = nj3Var != null ? nj3Var.getString(1) : null;
        int i16 = ((string2 == null || string2.length() == 0) ? 1 : 0) ^ 1;
        if (y70Var.w1().f445667r.d()) {
            uk2.i3 i3Var = uk2.i3.f373753a;
            ri1 ri1Var = ((zd2.c6) y70Var.P0(zd2.c6.class)).T;
            if (ri1Var == null || (ws5Var = (ws5) ri1Var.getCustom(0)) == null || (un3Var = (un3) ws5Var.getCustom(0)) == null || (string = un3Var.getString(3)) == null) {
                string = "";
            }
            jSONObjectO = i3Var.n(string, cu2Var);
        } else {
            jSONObjectO = uk2.i3.f373753a.o(cu2Var);
        }
        uk2.i3.f373753a.j(jSONObjectO, m0Var.f335606v.getList(55));
        jSONObjectO.put("click_type", z16 ? 1 : 0);
        if (z16) {
            jSONObjectO.put("buy_btn_word", y70Var.w1().getActionBtn().getText().toString());
        }
        jSONObjectO.put("if_explaining", cu2Var.getInteger(10));
        jSONObjectO.put("product_flag", y70Var.x1(m0Var));
        jSONObjectO.put("is_gift_show", i16);
        b15 b15Var = (b15) cu2Var.getCustom(71);
        String string3 = b15Var != null ? b15Var.getString(0) : null;
        if (string3 != null && string3.length() != 0) {
            z17 = false;
        }
        if (z17) {
            string3 = cu2Var.getString(15);
        }
        jSONObjectO.put("buy_btn_word", string3);
        StringBuilder sb6 = new StringBuilder("on click, product_button_info button_wording:");
        b15 b15Var2 = (b15) cu2Var.getCustom(71);
        sb6.append(b15Var2 != null ? b15Var2.getString(0) : null);
        sb6.append(", button_wording:");
        sb6.append(cu2Var.getString(15));
        com.tencent.mm.sdk.platformtools.m2.j(y70Var.f109107t, sb6.toString(), null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Zb((yc2.p0) mVarC, yc2.u3.f434608f, w0Var != null ? w0Var.f275968l : null, String.valueOf(cu2Var.getLong(0)), null, null, null, 0, 0L, jSONObjectO, null, null, null, false, null, 16120, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f109106s;
    }

    public final void A1(qd2.k0 newCouponItem) {
        kotlin.jvm.internal.o.g(newCouponItem, "newCouponItem");
        com.tencent.mm.sdk.platformtools.m2.j(this.f109107t, "[updateCouponBubble] " + newCouponItem, null);
        aj0.b bVar = aj0.b.G2;
        Bundle bundle = new Bundle();
        qx1 qx1VarJ2 = md2.k4.f304092a.J2(newCouponItem);
        bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1VarJ2 != null ? qx1VarJ2.toByteArray() : null);
        this.f109104q.statusChange(bVar, bundle);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void B(Bundle bundle, Object obj, long j16) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", "PORTRAIT_ACTION_BUBBLE_CLICK")) {
            r70 r70Var = new r70(this, obj, j16);
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.i(r70Var, j16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            this.f3734d.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.s(this.f109107t, "setVisible return for isTeenMode", null);
        } else {
            if (((zd2.v0) P0(zd2.v0.class)).W4() || i16 != 0) {
                super.K0(i16);
                return;
            }
            qb2.dd ddVarV0 = V0();
            if (ddVarV0 != null) {
                ((qb2.e4) ddVarV0).m(this.f109103p, i16);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (l70.f107288a[status.ordinal()] == 1) {
            sf2.j5 j5Var = ((zd2.c6) S0().a(zd2.c6.class)).f443668w;
            if (j5Var instanceof qd2.k0) {
                A1((qd2.k0) j5Var);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        FinderLiveShoppingCouponView couponView = w1().getCouponView();
        boolean z16 = false;
        if (couponView != null && couponView.isShown()) {
            z16 = true;
        }
        return z16 ? R.id.bzl : R.id.bys;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        ah0.v.V(new x70(data, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            k0Var.unregisterPlugin(y70.class);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        return this.f109103p;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        zk2.m3 m3VarW1 = w1();
        tb2.e eVarS0 = S0();
        m3VarW1.getClass();
        m3VarW1.R = eVarS0;
        boolean z16 = data instanceof qd2.m0;
        w62.c cVar = w62.c.f389175a;
        String str = m3VarW1.f445660h;
        if (!z16) {
            if (data instanceof qd2.k0) {
                StringBuilder sb6 = new StringBuilder("update shopping bubble,");
                qd2.k0 k0Var = (qd2.k0) data;
                sb6.append(k0Var.f335600x);
                sb6.append(", productId:");
                sb6.append(k0Var.B);
                sb6.append(", sending:");
                sb6.append(k0Var.G);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                if (eVarS0 != null) {
                    w62.c.c(cVar, eVarS0, 1, 6, String.valueOf(k0Var.f335599w), 0, null, 0, 0, null, 0, 1008, null);
                }
                m3VarW1.e(k0Var, false);
                if (m3VarW1.f445657e.getLiveRole() == 0 && m3VarW1.f445656d.getVisibility() == 0) {
                    bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.p0.hc((yc2.p0) mVarC, yc2.u3.f434621r, k0Var, null, null, 12, null);
                    return;
                }
                return;
            }
            return;
        }
        kotlinx.coroutines.q2 q2Var = m3VarW1.P;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        StringBuilder sb7 = new StringBuilder("update shopping bubble, productId:");
        qd2.m0 m0Var = (qd2.m0) data;
        sb7.append(m0Var.f335607w);
        sb7.append(", promoting:");
        sb7.append(m0Var.G);
        sb7.append(", platformName:");
        sb7.append(m0Var.D);
        sb7.append(",platformId:");
        sb7.append(m0Var.H);
        sb7.append(",seq:");
        sb7.append(m0Var.I);
        sb7.append('!');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        zd2.v0 v0Var = (zd2.v0) m3VarW1.f445659g.P0(zd2.v0.class);
        String string = m0Var.f335606v.getString(17);
        if (string == null) {
            string = "";
        }
        v0Var.z6(string);
        if (eVarS0 != null) {
            w62.c.c(cVar, eVarS0, 1, 5, String.valueOf(m0Var.f335607w), 0, null, 0, 0, null, 0, 1008, null);
        }
        zk2.m3.f(m3VarW1, m0Var.f335606v, false, false, 6, null);
        s65.a1.h(m3VarW1.f445661i, new zk2.l3(m3VarW1, data));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        FinderLiveShoppingCouponView couponView = w1().getCouponView();
        boolean z16 = false;
        if (couponView != null && couponView.isShown()) {
            z16 = true;
        }
        return z16 ? R.id.ckg : R.id.hhj;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void v1(boolean z16) {
        sf2.j5 j5Var = ((zd2.c6) S0().a(zd2.c6.class)).f443668w;
        String str = this.f109107t;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "stop syncCouponOrGoods " + this.f109108u, null);
            sf2.j5 j5Var2 = this.f109108u;
            if (j5Var2 instanceof qd2.m0) {
                qb2.nc ncVar = qb2.nc.f334681a;
                qb2.nc.f334695h.f(2);
            } else if (j5Var2 instanceof qd2.k0) {
                qb2.nc ncVar2 = qb2.nc.f334681a;
                qb2.nc.f334695h.f(1);
            }
            this.f109108u = null;
            return;
        }
        if ((j5Var instanceof qd2.k0) && !kotlin.jvm.internal.o.b(j5Var, this.f109108u)) {
            if (this.f109108u instanceof qd2.m0) {
                qb2.nc ncVar3 = qb2.nc.f334681a;
                qb2.nc.f334695h.f(2);
            }
            this.f109108u = j5Var;
            com.tencent.mm.sdk.platformtools.m2.j(str, "start SyncCoupon " + this.f109108u, null);
            tp2 tp2Var = new tp2();
            tp2Var.set(0, ((qd2.k0) j5Var).f335600x);
            qb2.nc ncVar4 = qb2.nc.f334681a;
            qb2.nc.f334695h.e(1, tp2Var, new m70(this, up2.class), false);
            return;
        }
        if (!(j5Var instanceof qd2.m0) || kotlin.jvm.internal.o.b(j5Var, this.f109108u)) {
            return;
        }
        if (this.f109108u instanceof qd2.k0) {
            qb2.nc ncVar5 = qb2.nc.f334681a;
            qb2.nc.f334695h.f(1);
        }
        this.f109108u = j5Var;
        dq2 dq2Var = new dq2();
        dq2Var.set(0, Long.valueOf(((qd2.m0) j5Var).f335607w));
        dq2Var.set(1, ((zd2.v0) P0(zd2.v0.class)).E3);
        dq2Var.set(2, 1);
        com.tencent.mm.sdk.platformtools.m2.j(str, "start SyncGoods " + this.f109108u, null);
        qb2.nc ncVar6 = qb2.nc.f334681a;
        qb2.nc.f334695h.e(2, dq2Var, new n70(dq2Var, this, eq2.class), false);
    }

    public final zk2.m3 w1() {
        return (zk2.m3) ((oh5.n) this.f109109v).getValue();
    }

    public final JSONArray x1(qd2.m0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        JSONArray jSONArray = new JSONArray();
        LinkedList list = item.f335606v.getList(55);
        kotlin.jvm.internal.o.f(list, "getShow_box_item_lists(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LinkedList<zs5> list2 = ((at5) it.next()).getList(0);
            kotlin.jvm.internal.o.f(list2, "getShow_box_items(...)");
            for (zs5 zs5Var : list2) {
                try {
                    jSONArray.put(new JSONObject(zs5Var.getString(3)));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n(this.f109107t, e16, "parse report data " + zs5Var.getString(3) + " failed", new Object[0]);
                }
            }
        }
        return jSONArray;
    }

    public final void y1(qd2.m0 m0Var, boolean z16, boolean z17) {
        wq4.la0 la0Var;
        cu2 cu2Var = m0Var.f335606v;
        if ((md2.k4.f304092a.A1() || ((zd2.v0) P0(zd2.v0.class)).Q) && !z17 && !z16) {
            Bundle bundle = new Bundle();
            bundle.putLong("PARAM_FINDER_LIVE_BUBBLE_PRODUCTID", cu2Var.getLong(0));
            this.f109104q.statusChange(aj0.b.Z1, bundle);
            return;
        }
        b15 b15Var = (b15) cu2Var.getCustom(71);
        FinderJumpInfo finderJumpInfo = (b15Var == null || (la0Var = (wq4.la0) b15Var.getCustom(2)) == null) ? null : (FinderJumpInfo) la0Var.getCustom(8);
        b15 b15Var2 = (b15) cu2Var.getCustom(71);
        String string = b15Var2 != null ? b15Var2.getString(0) : null;
        StringBuilder sb6 = new StringBuilder("shopping bubble click, btnClick:");
        sb6.append(z16);
        sb6.append(", productId:");
        sb6.append(cu2Var.getLong(0));
        sb6.append(",buy appId:");
        wq4.la0 la0Var2 = (wq4.la0) cu2Var.getCustom(8);
        sb6.append(la0Var2 != null ? la0Var2.getString(0) : null);
        sb6.append(",buy path:");
        wq4.la0 la0Var3 = (wq4.la0) cu2Var.getCustom(8);
        sb6.append(la0Var3 != null ? la0Var3.getString(1) : null);
        sb6.append(",detail appId:");
        wq4.la0 la0Var4 = (wq4.la0) cu2Var.getCustom(9);
        sb6.append(la0Var4 != null ? la0Var4.getString(0) : null);
        sb6.append(" detail path:");
        wq4.la0 la0Var5 = (wq4.la0) cu2Var.getCustom(9);
        sb6.append(la0Var5 != null ? la0Var5.getString(1) : null);
        sb6.append(", detail stockId: ");
        sb6.append(cu2Var.getString(14));
        sb6.append(", detail disCountPrice: ");
        sb6.append(cu2Var.getInteger(18));
        sb6.append(",buttonWording = ");
        sb6.append(string);
        sb6.append(", jumpInfo = ");
        sb6.append(finderJumpInfo);
        com.tencent.mm.sdk.platformtools.m2.j(this.f109107t, sb6.toString(), null);
        ld2.u.n(this, null, null, new p70(finderJumpInfo, this, z16, m0Var, cu2Var, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z1(boolean r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.y70.z1(boolean, boolean):void");
    }
}
