package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams;
import com.tencent.mm.repairer.config.openway.RepairerConfigMsgMenuOpenDisable;
import dl.jx;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class eh extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f190934s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44618vj);
        kh khVar = new kh();
        khVar.a(ziVar, true);
        ziVar.setTag(khVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 111) {
            return false;
        }
        x1.d(cVar, i8Var, w(cVar, i8Var), -1, null);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        int iC = ((gt) view.getTag()).c();
        rn0.q qVarU = rn0.q.u(nt0.g9.l(this.f190934s.B(), i8Var.j(), i8Var.J0()));
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ra(com.tencent.mm.pluginsdk.model.app.w.i(str, false, false)) && !com.tencent.mm.ui.chatting.j3.h(i8Var)) {
            if (qVarU.f347435i == 6) {
                com.tencent.mm.pluginsdk.model.app.d dVarG = com.tencent.mm.pluginsdk.model.app.t0.g(qVarU.f347459o);
                if ((dVarG == null || !com.tencent.mm.ui.chatting.component.w3.b(i8Var, dVarG.field_fileFullPath)) && !i8Var.C2()) {
                    g4Var.c(iC, 111, 0, this.f190934s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
                }
            } else {
                g4Var.c(iC, 111, 0, this.f190934s.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
            }
        }
        int i16 = bs.x.f17578h0;
        if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMsgMenuOpenDisable()) == 0) && !((u60.n) ((t60.k) bv4.n0.c(t60.k.class))).da(i8Var)) {
            ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
            long msgId = i8Var.getMsgId();
            dl.d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
            d6Var.f212577a = msgId;
            d6Var.f212578b = i8Var.V0();
            exDeviceHaveBindNetworkDeviceEvent.e();
            if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                g4Var.c(iC, 129, 0, view.getContext().getString(R.string.b3x), R.raw.icons_filled_open);
            }
        }
        if (!this.f190934s.D()) {
            g4Var.c(iC, 100, 0, this.f190934s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        com.tencent.mm.modelstat.b.c(i8Var, com.tencent.mm.modelstat.a.Click);
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        if (i8Var.j() == null || (qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()))) == null) {
            return false;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        if (mVarI != null) {
            com.tencent.mm.ui.chatting.l5.d(cVar, qVarU, a0.p(cVar, i8Var), mVarI, i8Var.P0(), cVar.v());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgWxaDynamicFrom", "username: %s , path: %s ,appid %s ,url : %s, pkgType : %s, md5 : %s", qVarU.f347430g2, qVarU.f347426f2, qVarU.f347434h2, qVarU.f347439j, Integer.valueOf(qVarU.f347494w2), qVarU.f347442j2);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        String str2 = qVarU.f347434h2;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213343h = str2;
        jxVar.f213336a = qVarU.f347430g2;
        jxVar.f213337b = qVarU.f347426f2;
        int i16 = qVarU.f347494w2;
        jxVar.f213338c = i16;
        jxVar.f213347l = qVarU.f347442j2;
        jxVar.f213344i = qVarU.f347498x2;
        jxVar.f213348m = i16 != 0;
        jxVar.f213350o.f66309d = cVar.v();
        jxVar.f213350o.f66310e = qVarU.f347450l2;
        String str3 = qVarU.f347446k2;
        if (cVar.B()) {
            jxVar.f213339d = 1044;
            jxVar.f213340e = cVar.v() + ":" + w(cVar, i8Var) + ":" + str3;
        } else {
            jxVar.f213339d = 1007;
            jxVar.f213340e = w(cVar, i8Var) + ":" + str3;
        }
        mh.c(startAppBrandUIFromOuterEvent, qVarU);
        jxVar.f213353r = qg.a(cVar, cVar.v());
        jxVar.f213354s = cVar.v();
        jxVar.f213356u = String.valueOf(i8Var.getMsgId());
        jxVar.f213358w = 1;
        jxVar.f213357v = cVar.v();
        String strB = pz4.x0.b(i8Var);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strB) && pz4.x0.a(cVar.v(), strB)) {
            jxVar.f213355t = strB;
            if (jxVar.f213350o == null) {
                jxVar.f213350o = new LaunchParamsOptional();
            }
            jxVar.f213350o.f66314i = new AppBrandLaunchModeParams("subpackage");
        }
        startAppBrandUIFromOuterEvent.e();
        mh.d(cVar, qVarU);
        com.tencent.mm.ui.chatting.component.g0.s0(cVar, view, i8Var);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return new jh(lh.a(this.f190934s), i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        int i16;
        this.f190934s = cVar;
        kh khVar = (kh) g0Var;
        com.tencent.mm.ui.chatting.component.d6 d6Var = (com.tencent.mm.ui.chatting.component.d6) ((hx4.y) cVar.f315255c.a(hx4.y.class));
        d6Var.i0(i8Var);
        d6Var.l0(i8Var);
        d6Var.j0(i8Var);
        com.tencent.mm.ui.chatting.component.g0.u0(cVar, g0Var.convertView, i8Var);
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        gt gtVar = new gt(i8Var, cVar.B(), g0Var, null);
        if (qVarU != null) {
            khVar.f191653d.setVisibility(8);
            khVar.f191652c.setVisibility(8);
            khVar.f191664o.setVisibility(8);
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            String str2 = qVarU.f347415d;
            int i17 = qVarU.F;
            ((cs.c) i0Var).getClass();
            com.tencent.mm.pluginsdk.model.app.m mVarH = com.tencent.mm.pluginsdk.model.app.w.h(str2, i17);
            if (mVarH != null) {
                n(cVar, qVarU, i8Var);
            }
            String str3 = qVarU.f347495x;
            if (str3 == null || str3.length() == 0) {
                khVar.f191654e.setVisibility(8);
            } else {
                khVar.f191654e.setVisibility(0);
                C(cVar, khVar.f191654e, gt.a(qVarU.f347495x));
            }
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(qVarU.f347430g2);
            khVar.f191656g.setVisibility(0);
            khVar.f191651b.setVisibility(8);
            khVar.f191658i.setVisibility(0);
            khVar.f191657h.setVisibility(8);
            khVar.f191662m.setText(b5VarDa != null ? b5VarDa.field_nickname : qVarU.f347491w);
            String str4 = b5VarDa != null ? b5VarDa.field_smallHeadURL : qVarU.f347502y2;
            vu0.a aVarB = vu0.a.b();
            ImageView imageView = khVar.f191661l;
            wu0.g gVar = kh.f191650t;
            aVarB.h(str4, imageView, gVar);
            khVar.f191664o.setVisibility(0);
            khVar.f191659j.setVisibility(8);
            khVar.f191659j.setText(qVarU.f347427g);
            khVar.f191667r.setText(qVarU.f347423f);
            int i18 = qVarU.f347494w2;
            if (i18 == 1) {
                khVar.f191663n.setText(R.string.f46263qt);
            } else if (i18 != 2) {
                khVar.f191663n.setText(R.string.f46089lc);
            } else {
                khVar.f191663n.setText(R.string.f46262qs);
            }
            vu0.a.b().h(str4, khVar.f191661l, gVar);
            if (cVar.B() || !((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Pa(mVarH)) {
                khVar.f191655f.setVisibility(8);
            } else {
                khVar.f191655f.setVisibility(0);
                ImageView imageView2 = khVar.f191655f;
                gt gtVar2 = new gt();
                gtVar2.f191165w = qVarU;
                gtVar2.f180291a = i8Var;
                com.tencent.mm.ui.chatting.l5.l(cVar, imageView2, gtVar2);
            }
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            String strP3 = com.tencent.mm.modelimage.c2.ya().p3(i8Var, i8Var.I0(), true);
            khVar.f191665p.setImageBitmap(null);
            khVar.f191665p.setVisibility(4);
            khVar.f191666q.setVisibility(0);
            wt0.d0.f417016a.n(new ch(this, khVar), "file://" + strP3, null, ((yb1.j) ((vt0.n0) bv4.n0.c(vt0.n0.class))).fa(240, 192));
            khVar.f191660k.setVisibility(8);
            TextView textView = khVar.f191660k;
            String str5 = qVarU.f347450l2;
            if (str5 == null) {
                str5 = "";
            }
            textView.setTag(str5);
            khVar.f191668s.setVisibility(8);
            rn0.a aVar = (rn0.a) qVarU.x(rn0.a.class);
            if (aVar != null && (aVar.f347165e || aVar.O)) {
                String str6 = qVarU.f347450l2;
                vn0.e eVarDa = ((ca1.k2) ((vt0.q0) bv4.n0.c(vt0.q0.class))).da(str6);
                mh.a(cVar, khVar, aVar, eVarDa);
                mh.b(cVar, khVar, aVar, qVarU, eVarDa);
                int i19 = (eVarDa == null || (i16 = eVarDa.field_updatePeroid) == 0) ? aVar.f347172l : i16;
                if (i19 > 0) {
                    ((ca1.k2) ((vt0.q0) bv4.n0.c(vt0.q0.class))).aa(lh.a(cVar), qVarU.f347434h2, str6, i19, aVar.f347174n, pz4.x0.b(i8Var), new dh(this, khVar, aVar));
                }
            }
            vt0.f.c(qVarU.f347430g2, b5VarDa, qVarU);
        }
        khVar.clickArea.setTag(gtVar);
        khVar.clickArea.setOnClickListener(s(cVar));
        nt0.i2 i2VarC = nt0.k2.d().c(lh.a(cVar), true);
        ih ihVar = (ih) i2VarC.c(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, null);
        if (ihVar == null) {
            ihVar = new ih();
            i2VarC.i(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, ihVar);
            if (cVar.f315261i) {
                ihVar.w();
            }
        }
        ihVar.f191495d = new WeakReference(cVar);
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        ((com.tencent.mm.ui.chatting.component.v3) ((ym.j) iVar.a(ym.j.class))).b(ihVar);
        khVar.clickArea.setOnLongClickListener(q(cVar));
        khVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) iVar.a(hx4.w.class))).f186784s1);
    }
}
