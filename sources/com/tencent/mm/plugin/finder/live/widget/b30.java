package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import wq4.a52;
import wq4.sq1;
import wq4.z42;

/* loaded from: classes3.dex */
public final class b30 extends zk2.l implements e72.o, e72.l, e72.m {

    /* renamed from: n, reason: collision with root package name */
    public final ViewGroup f111307n;

    /* renamed from: o, reason: collision with root package name */
    public final ImageView f111308o;

    /* renamed from: p, reason: collision with root package name */
    public final View f111309p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f111310q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f111311r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b30(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(root, statusMonitor, basePlugin);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f111307n = root;
        this.f111311r = true;
        View viewFindViewById = root.findViewById(R.id.f0o);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f111308o = imageView;
        View viewFindViewById2 = root.findViewById(R.id.f2j);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f111309p = viewFindViewById2;
        imageView.setImageDrawable(com.tencent.mm.ui.gk.e(root.getContext(), R.raw.finder_icons_filled_gift, root.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8)));
        lq1.a.h(root, "finder_live_room_gift_icon");
        lq1.a.k(root, 8, 25561);
        root.setOnClickListener(new y20(this));
        s();
    }

    @Override // e72.l
    public void F(int i16) throws JSONException {
        v();
    }

    public final void a(boolean z16) {
        this.f111311r = z16;
        boolean zR = r(z16);
        ViewGroup viewGroup = this.f111307n;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f445631f;
        if (zR && !((zd2.x0) iVar.P0(zd2.x0.class)).f444326z) {
            ((zd2.x0) iVar.P0(zd2.x0.class)).f444326z = true;
            qb2.dd ddVarJ = qb2.nc.f334681a.j(iVar.R0());
            if (ddVarJ != null) {
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                qb2.e4 e4Var = (qb2.e4) ddVarJ;
                com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "[WeCoin] initEngine", null);
                af4.i iVar2 = (af4.i) rg0.j1.s(af4.i.class);
                qb2.g2 g2Var = new qb2.g2(e4Var, null, null);
                ((df4.y) iVar2).getClass();
                df4.i0.f210986e.b(context, g2Var);
            }
        }
        if (viewGroup.getVisibility() != 0) {
            if (this.f111310q) {
                qb2.nc.f334695h.f(17);
                this.f111310q = false;
                return;
            }
            return;
        }
        if (this.f111310q) {
            return;
        }
        h62.w wVar = (h62.w) iVar.P0(h62.w.class);
        qb2.p9 p9Var = qb2.nc.f334695h;
        p9Var.f(17);
        z42 z42Var = new z42();
        z42Var.set(0, wVar.f259318i);
        p9Var.e(17, z42Var, new h62.v(wVar, a52.class), false);
        this.f111310q = true;
    }

    @Override // e72.o
    public void c() throws JSONException {
        ViewGroup viewGroup = this.f111307n;
        if (viewGroup.getVisibility() != 0) {
            v();
        }
        viewGroup.setVisibility(0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.finder_icons_outlined_gift), Integer.valueOf(R.string.mip));
    }

    @Override // e72.o
    public void e() {
        this.f111307n.setVisibility(8);
    }

    @Override // e72.m
    public void f(int i16) {
        t();
    }

    @Override // e72.o
    public boolean g() {
        return r(this.f111311r);
    }

    @Override // zk2.r6
    public View i() {
        return this.f111307n.findViewById(R.id.ezy);
    }

    @Override // zk2.r6
    public ImageView j() {
        return this.f111308o;
    }

    @Override // zk2.l
    public String k() {
        return "";
    }

    @Override // zk2.l
    public String l() {
        return "FinderLiveVisitorGiftWidget";
    }

    @Override // zk2.l
    public MMPAGView m() {
        View viewFindViewById = this.f111307n.findViewById(R.id.f41213f34);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (MMPAGView) viewFindViewById;
    }

    public final boolean r(boolean z16) {
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
            if (!(bVarV2 != null && bVarV2.E0())) {
                if (!z16) {
                    return false;
                }
                md2.k4 k4Var = md2.k4.f304092a;
                com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f445631f;
                return !k4Var.P1(iVar.S0()) && !((zd2.v0) iVar.P0(zd2.v0.class)).Q && ((zd2.v0) iVar.P0(zd2.v0.class)).a4() && ((zd2.v0) iVar.P0(zd2.v0.class)).W4();
            }
        }
        this.f111307n.setVisibility(8);
        com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveVisitorGiftWidget", "setVisible return for isTeenMode or accountLimit", null);
        return false;
    }

    public final void s() {
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_NEED_SHOW_PKG_REDDOT_BOOLEAN_SYNC, false);
        View view = this.f111309p;
        int i16 = zO ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGiftWidget", "checkPkgRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGiftWidget", "checkPkgRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void t() {
        ul2.t tVar;
        ul2.u uVar;
        sq1 sq1VarD3;
        Object next;
        xd2.p pVarM3;
        x52.nl nlVar = x52.nl.f420402a;
        oh5.g gVar = x52.nl.f420440e5;
        if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != -1) {
            int iIntValue = ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue();
            if (iIntValue == 1) {
                md2.k4 k4Var = md2.k4.f304092a;
                Context context = this.f111307n.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                if (k4Var.x(context, "FinderLiveLegalPromot1", z20.f113758d)) {
                    return;
                }
            } else if (iIntValue == 2) {
                md2.k4 k4Var2 = md2.k4.f304092a;
                Context context2 = this.f111307n.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                if (k4Var2.x(context2, "FinderLiveLegalPromot2", a30.f111215d)) {
                    return;
                }
            }
        }
        aj0.c cVar = this.f445630e;
        aj0.b bVar = aj0.b.M1;
        Bundle bundle = new Bundle();
        if (((zd2.x0) this.f445631f.P0(zd2.x0.class)).N3() && (sq1VarD3 = ((ae2.g) this.f445631f.P0(ae2.g.class)).D3()) != null && !kotlin.jvm.internal.o.b(sq1VarD3.f410103r, ((zd2.v0) this.f445631f.P0(zd2.v0.class)).k5())) {
            String str = sq1VarD3.f410103r;
            if (str == null) {
                str = "";
            }
            if (kotlin.jvm.internal.o.b(str, ((zd2.d4) this.f445631f.P0(zd2.d4.class)).M3().f422719a)) {
                pVarM3 = ((zd2.d4) this.f445631f.P0(zd2.d4.class)).M3();
            } else {
                List list = ((zd2.d4) this.f445631f.P0(zd2.d4.class)).f443714w;
                kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
                synchronized (list) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, str)) {
                                break;
                            }
                        }
                    }
                }
                pVarM3 = (xd2.p) next;
            }
            if (pVarM3 != null) {
                bundle.putString("PARAM_FINDER_LIVE_LINK_USERNAME", pVarM3.f422721c);
                bundle.putString("PARAM_FINDER_LIVE_LINK_NICKNAME", pVarM3.f422722d);
                bundle.putString("PARAM_FINDER_LIVE_LINK_AVATAR", pVarM3.f422720b);
            }
        }
        cVar.statusChange(bVar, bundle);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434313r, null, null, null, null, null, false, 126, null);
        if (!((zd2.v0) this.f445631f.P0(zd2.v0.class)).C4() || (tVar = (ul2.t) this.f445631f.W0(ul2.t.class)) == null || (uVar = tVar.f374017r) == null) {
            return;
        }
        uVar.a();
        uVar.c(2017);
    }

    @Override // e72.o
    public int type() {
        return 15;
    }

    public final void v() throws JSONException {
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.w4((pp2.qa) mVarC, yc2.r1.f434470x, null, null, null, null, null, false, 126, null);
        boolean z16 = ((yc2.p0) bv4.n0.c(yc2.p0.class)).G1;
        ViewGroup viewGroup = this.f111307n;
        if (!z16) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_exp", viewGroup, null, 25561);
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434139n, "", viewGroup.getVisibility());
    }
}
