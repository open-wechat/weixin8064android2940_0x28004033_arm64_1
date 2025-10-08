package wk2;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveCartEduAnimView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPriceView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingSkuList;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.pa;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import tw4.u7;
import wq4.ax1;
import wq4.cu2;
import wq4.d15;
import wq4.dx1;
import wq4.f14;
import wq4.f15;
import wq4.la0;
import wq4.n15;
import wq4.q52;
import wq4.yw3;
import x52.nl;

/* loaded from: classes3.dex */
public final class b4 extends c75.r0 {

    /* renamed from: q1, reason: collision with root package name */
    public static final /* synthetic */ int f392800q1 = 0;
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public zk2.h2 E;
    public zk2.h2 F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J, reason: collision with root package name */
    public final oh5.g f392801J;
    public final oh5.g K;
    public final oh5.g L;
    public final oh5.g M;
    public final oh5.g N;
    public final oh5.g P;
    public final oh5.g Q;
    public final oh5.g R;
    public androidx.recyclerview.widget.c2 S;
    public final oh5.g T;
    public final oh5.g U;
    public final oh5.g V;
    public final oh5.g W;
    public final oh5.g X;
    public final oh5.g Y;
    public final oh5.g Z;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f392802e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f392803f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f392804g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f392805h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f392806i;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f392807l1;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f392808m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f392809n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f392810o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f392811p;

    /* renamed from: p0, reason: collision with root package name */
    public final oh5.g f392812p0;

    /* renamed from: p1, reason: collision with root package name */
    public final List f392813p1;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f392814q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f392815r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f392816s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f392817t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f392818u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f392819v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f392820w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f392821x;

    /* renamed from: x0, reason: collision with root package name */
    public final oh5.g f392822x0;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f392823y;

    /* renamed from: y0, reason: collision with root package name */
    public final oh5.g f392824y0;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f392825z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f392802e = oh5.h.a(new m2(itemView));
        this.f392803f = oh5.h.a(new o2(itemView));
        this.f392804g = oh5.h.a(new l2(itemView));
        this.f392805h = oh5.h.a(new k2(itemView));
        this.f392806i = oh5.h.a(new w3(itemView));
        this.f392808m = oh5.h.a(new z0(itemView));
        this.f392809n = oh5.h.a(new a4(itemView));
        this.f392810o = oh5.h.a(new x3(itemView));
        this.f392811p = oh5.h.a(new y3(itemView));
        this.f392814q = oh5.h.a(new z3(itemView));
        this.f392815r = oh5.h.a(new a1(itemView));
        this.f392816s = oh5.h.a(new h2(itemView));
        this.f392817t = oh5.h.a(new i2(itemView));
        this.f392818u = oh5.h.a(new j2(itemView));
        oh5.h.a(new x1(itemView));
        this.f392819v = oh5.h.a(new w2(itemView));
        this.f392820w = oh5.h.a(new r2(itemView));
        this.f392821x = oh5.h.a(new p2(itemView));
        this.f392823y = oh5.h.a(new j1(itemView));
        this.f392825z = oh5.h.a(new k1(itemView));
        this.A = oh5.h.a(new v3(itemView));
        this.B = oh5.h.a(new u2(itemView));
        this.C = oh5.h.a(new x2(itemView));
        this.D = oh5.h.a(new n2(itemView));
        this.G = oh5.h.a(new t2(itemView));
        oh5.h.a(new w1(itemView));
        oh5.h.a(new s2(itemView));
        oh5.h.a(new v2(itemView));
        this.H = oh5.h.a(new g1(itemView));
        this.I = oh5.h.a(new c1(itemView));
        this.f392801J = oh5.h.a(new d1(itemView));
        this.K = oh5.h.a(new p1(itemView));
        this.L = oh5.h.a(new r1(itemView));
        this.M = oh5.h.a(new q1(itemView));
        this.N = oh5.h.a(new s1(itemView));
        this.P = oh5.h.a(new y1(itemView));
        this.Q = oh5.h.a(new u3(itemView));
        this.R = oh5.h.a(new f1(itemView));
        this.T = oh5.h.a(new g2(itemView));
        this.U = oh5.h.a(new f2(itemView));
        this.V = oh5.h.a(new i1(itemView));
        this.W = oh5.h.a(new u1(itemView));
        oh5.g gVarA = oh5.h.a(new v1(itemView));
        this.X = gVarA;
        oh5.g gVarA2 = oh5.h.a(new q2(itemView));
        this.Y = gVarA2;
        this.Z = oh5.h.a(new e1(itemView));
        this.f392812p0 = oh5.h.a(new z1(itemView));
        this.f392822x0 = oh5.h.a(new p3(itemView));
        this.f392824y0 = oh5.h.a(new h1(itemView));
        Object value = ((oh5.n) gVarA2).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        LinearLayout linearLayoutF = F();
        kotlin.jvm.internal.o.f(linearLayoutF, "<get-promoteGroup>(...)");
        LinearLayout linearLayoutG = G();
        kotlin.jvm.internal.o.f(linearLayoutG, "<get-saleInfoGroup>(...)");
        this.f392813p1 = ph5.c0.i(s(), z(), (View) value, linearLayoutF, linearLayoutG, (TextView) ((oh5.n) gVarA).getValue());
        MapExpandKt.visitChild(itemView, w0.f393129d);
        itemView.setOnTouchListener(x0.f393135d);
    }

    public static final void j(b4 b4Var, qd2.m0 m0Var, tb2.e eVar, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        String string;
        String string2;
        b4Var.O(m0Var);
        la0 la0Var = (la0) m0Var.f335606v.getCustom(8);
        boolean z16 = la0Var != null && la0Var.getInteger(5) == 1;
        j11.w0 w0Var = new j11.w0();
        la0 la0Var2 = (la0) m0Var.f335606v.getCustom(41);
        String str = "";
        if (la0Var2 == null || (string = la0Var2.getString(0)) == null) {
            string = "";
        }
        w0Var.f275952b = string;
        la0 la0Var3 = (la0) m0Var.f335606v.getCustom(41);
        if (la0Var3 != null && (string2 = la0Var3.getString(1)) != null) {
            str = string2;
        }
        w0Var.f275960f = str;
        w0Var.f275967k = 1177;
        WeakReference weakReference = new WeakReference(b4Var);
        com.tencent.mm.plugin.finder.live.view.k0 k0VarX0 = iVar != null ? iVar.X0() : null;
        String appId = w0Var.f275952b;
        kotlin.jvm.internal.o.f(appId, "appId");
        w0Var.f275971o = new y0(weakReference, m0Var, k0VarX0, appId);
        float f16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y;
        if (com.tencent.mm.sdk.platformtools.a3.f181964e.getConfiguration().orientation == 2) {
            f16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
        }
        w0Var.G = new HalfScreenConfig(true, (int) ((nl.f420402a.n() / 100.0f) * f16), null, false, null, false, null, z16 ? h21.a2.f258101e : h21.a2.f258102f, false, z16, null, null, !z16, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, null, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -4740, 2047, null);
        qb2.d4 d4Var = qb2.d4.f334257a;
        Context context = b4Var.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d4Var.o(context, eVar, w0Var, null);
    }

    public static final void k(b4 b4Var, tb2.e eVar, qd2.m0 m0Var, boolean z16) {
        b4Var.getClass();
        cu2 cu2Var = m0Var.f335606v;
        q52 q52Var = new q52();
        q52Var.set(3, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
        ax1 ax1Var = new ax1();
        ax1Var.set(2, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
        ax1Var.set(0, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444313m));
        ax1Var.set(3, j42.b.a(cu2Var));
        ax1Var.set(4, Boolean.valueOf(z16));
        new i62.k0("/cgi-bin/mmbiz-bin/finderliveproductfavorites", 12907, ax1Var, q52Var, null).j().K(new m1(m0Var, b4Var, z16));
    }

    public static final void l(b4 b4Var, tb2.e eVar, qd2.m0 m0Var, boolean z16) {
        b4Var.getClass();
        cu2 cu2Var = m0Var.f335606v;
        q52 q52Var = new q52();
        q52Var.set(3, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
        dx1 dx1Var = new dx1();
        dx1Var.set(2, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
        dx1Var.set(0, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444313m));
        dx1Var.set(1, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0)));
        dx1Var.set(3, j42.b.a(cu2Var));
        dx1Var.set(4, Boolean.valueOf(z16));
        new i62.k0("/cgi-bin/mmbiz-bin/finderliveproductlike", 17107, dx1Var, q52Var, null).j().K(new n1(m0Var, b4Var, z16));
    }

    public static final void n(b4 b4Var, yw3 yw3Var) {
        b4Var.getClass();
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = b4Var.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f14 f14Var = new f14();
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setLite_app_info(yw3Var);
        finderJumpInfo.setJumpinfo_type(6);
        f14Var.set(1, finderJumpInfo);
        f14Var.set(2, Boolean.FALSE);
        f14Var.set(3, Boolean.TRUE);
        f14Var.set(4, 1);
        pa.Mf((pa) mVarC, context, f14Var, null, null, 8, null);
    }

    public static final void o(b4 b4Var, qd2.m0 m0Var) {
        b4Var.getClass();
        int i16 = m0Var.i() == 3 ? 1 : 0;
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434379s;
        lf0.g gVar = new lf0.g();
        gVar.o("commerceAction", 1032);
        gVar.h("btn_word", "\u8d2d\u7269\u8f66");
        gVar.p("productid", m0Var.f335607w);
        gVar.o("if_enable", i16 ^ 1);
        androidx.recyclerview.widget.c2 c2Var = b4Var.S;
        vk2.l1 l1Var = c2Var instanceof vk2.l1 ? (vk2.l1) c2Var : null;
        gVar.o("list_type", l1Var != null ? l1Var.f383827n : 0);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, m0Var.f335606v.getString(17), null, 188, null);
    }

    public static final void p(b4 b4Var, String str, qd2.m0 m0Var, boolean z16, boolean z17) {
        b4Var.getClass();
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434379s;
        lf0.g gVar = new lf0.g();
        gVar.o("commerceAction", z16 ? 1033 : 1032);
        gVar.p("productid", m0Var.f335607w);
        gVar.r("if_enable", true);
        androidx.recyclerview.widget.c2 c2Var = b4Var.S;
        vk2.l1 l1Var = c2Var instanceof vk2.l1 ? (vk2.l1) c2Var : null;
        gVar.o("list_type", l1Var != null ? l1Var.f383827n : 0);
        gVar.h("btn_word", str);
        gVar.r("if_cancel", z17);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, m0Var.f335606v.getString(17), null, 188, null);
    }

    public final View A() {
        return (View) ((oh5.n) this.f392816s).getValue();
    }

    public final FinderLiveShoppingPriceView B() {
        Object value = ((oh5.n) this.f392805h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FinderLiveShoppingPriceView) value;
    }

    public final TextView C() {
        return (TextView) ((oh5.n) this.f392804g).getValue();
    }

    public final MMRoundCornerImageView D() {
        return (MMRoundCornerImageView) ((oh5.n) this.f392802e).getValue();
    }

    public final TextView E() {
        return (TextView) ((oh5.n) this.f392803f).getValue();
    }

    public final LinearLayout F() {
        return (LinearLayout) this.B.getValue();
    }

    public final LinearLayout G() {
        return (LinearLayout) this.C.getValue();
    }

    public final View H() {
        Object value = ((oh5.n) this.f392822x0).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final FinderLiveShoppingSkuList I() {
        return (FinderLiveShoppingSkuList) ((oh5.n) this.Q).getValue();
    }

    public final View J() {
        return (View) ((oh5.n) this.f392806i).getValue();
    }

    public final View K() {
        return (View) ((oh5.n) this.f392810o).getValue();
    }

    public final TextView L() {
        return (TextView) ((oh5.n) this.f392809n).getValue();
    }

    public final void M(qd2.m0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        androidx.recyclerview.widget.c2 c2Var = this.S;
        if (!(c2Var instanceof vk2.m1)) {
            vk2.l1 l1Var = c2Var instanceof vk2.l1 ? (vk2.l1) c2Var : null;
            boolean z16 = false;
            if (l1Var != null && l1Var.P()) {
                z16 = true;
            }
            if (!z16) {
                androidx.recyclerview.widget.c2 c2Var2 = this.S;
                vk2.l1 l1Var2 = c2Var2 instanceof vk2.l1 ? (vk2.l1) c2Var2 : null;
                if (l1Var2 != null) {
                    LinkedList linkedList = item.f335609y;
                    kotlin.jvm.internal.o.f(linkedList, "<get-img_urls>(...)");
                    String str = (String) ph5.n0.X(linkedList);
                    if (str == null) {
                        str = "";
                    }
                    MMRoundCornerImageView mMRoundCornerImageViewD = D();
                    kotlin.jvm.internal.o.f(mMRoundCornerImageViewD, "<get-productImg>(...)");
                    l1Var2.I(str, mMRoundCornerImageViewD);
                    return;
                }
                return;
            }
        }
        u7.i(this.itemView.getContext(), this.itemView.getContext().getString(R.string.d37), R.raw.icons_filled_done);
    }

    public final void N(qd2.m0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        LinkedList list = item.f335606v.getList(29);
        if (list == null || list.isEmpty()) {
            F().setVisibility(8);
            zk2.h2 h2Var = this.E;
            if (h2Var != null) {
                LinearLayout linearLayoutF = F();
                kotlin.jvm.internal.o.f(linearLayoutF, "<get-promoteGroup>(...)");
                h2Var.b("MicroMsg.FinderLiveShoppingViewHolder", linearLayoutF);
                return;
            }
            return;
        }
        F().setVisibility(0);
        int measuredWidth = F().getMeasuredWidth();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        if (measuredWidth <= 0) {
            measuredWidth = (int) ((nk.b(this.itemView.getContext()).x - this.itemView.getContext().getResources().getDimension(R.dimen.f36532dd)) - s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 100.0f));
        }
        f0Var.f292775d = measuredWidth;
        if (this.E == null) {
            Context context = this.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.E = new zk2.h2(context, null, 2, null);
        }
        kotlinx.coroutines.x0 x0Var = this.f20430d;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new d2(this, item, f0Var, null), 3, null);
        }
    }

    public final void O(qd2.m0 m0Var) {
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434379s;
        lf0.g gVar = new lf0.g();
        gVar.o("commerceAction", 1033);
        gVar.h("btn_word", "\u8d2d\u7269\u8f66");
        gVar.p("productid", m0Var.f335607w);
        androidx.recyclerview.widget.c2 c2Var = this.S;
        vk2.l1 l1Var = c2Var instanceof vk2.l1 ? (vk2.l1) c2Var : null;
        gVar.o("list_type", l1Var != null ? l1Var.f383827n : 0);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, m0Var.f335606v.getString(17), null, 188, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P(qd2.m0 r22) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk2.b4.P(qd2.m0):void");
    }

    public final void Q(tb2.e buContext, qd2.m0 item) {
        boolean z16;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(item, "item");
        d15 d15Var = (d15) item.f335606v.getCustom(75);
        boolean z17 = d15Var != null && d15Var.getBoolean(0);
        oh5.g gVar = this.K;
        if (z17) {
            n15 n15Var = (n15) item.f335606v.getCustom(74);
            if (n15Var != null && n15Var.getBoolean(0)) {
                View view = (View) ((oh5.n) gVar).getValue();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                n15 n15Var2 = (n15) item.f335606v.getCustom(74);
                if (n15Var2 != null && n15Var2.getInteger(4) == 1) {
                    this.itemView.setOnLongClickListener(new f3(this, buContext, item));
                    return;
                }
                return;
            }
            View viewR = r();
            kotlin.jvm.internal.o.f(viewR, "<get-addToCartBtn>(...)");
            s65.a1.h(viewR, new k3(item, this, "\u6536\u85cf"));
            View view2 = (View) ((oh5.n) gVar).getValue();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewR2 = r();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewR2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewR2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewR2, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            d15 d15Var2 = (d15) item.f335606v.getCustom(75);
            z16 = d15Var2 != null && d15Var2.getBoolean(1);
            oh5.g gVar2 = this.M;
            if (z16) {
                ((WeImageView) ((oh5.n) gVar2).getValue()).setImageResource(R.raw.finder_live_filled_fav);
                ((WeImageView) ((oh5.n) gVar2).getValue()).setIconColor(Color.parseColor("#FF6146"));
            } else {
                ((WeImageView) ((oh5.n) gVar2).getValue()).setImageResource(R.raw.finder_live_outlined_fav);
                ((WeImageView) ((oh5.n) gVar2).getValue()).setIconColor(Color.parseColor("#8c000000"));
            }
            ((View) ((oh5.n) gVar).getValue()).setOnClickListener(new g3(this, buContext, item));
            return;
        }
        f15 f15Var = (f15) item.f335606v.getCustom(76);
        boolean z18 = f15Var != null && f15Var.getBoolean(0);
        oh5.g gVar3 = this.L;
        if (!z18) {
            View view3 = (View) ((oh5.n) gVar).getValue();
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = (View) ((oh5.n) gVar3).getValue();
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        n15 n15Var3 = (n15) item.f335606v.getCustom(74);
        if (n15Var3 != null && n15Var3.getBoolean(0)) {
            View view5 = (View) ((oh5.n) gVar3).getValue();
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view5, arrayList6.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            n15 n15Var4 = (n15) item.f335606v.getCustom(74);
            if (n15Var4 != null && n15Var4.getInteger(4) == 2) {
                this.itemView.setOnLongClickListener(new i3(this, buContext, item));
                return;
            }
            return;
        }
        View viewR3 = r();
        kotlin.jvm.internal.o.f(viewR3, "<get-addToCartBtn>(...)");
        s65.a1.h(viewR3, new k3(item, this, "\u62c7\u6307\u8d5e"));
        View view6 = (View) ((oh5.n) gVar3).getValue();
        ArrayList arrayList7 = new ArrayList();
        ThreadLocal threadLocal5 = je0.c.f279565a;
        arrayList7.add(0);
        Collections.reverse(arrayList7);
        ie0.a.d(view6, arrayList7.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewR4 = r();
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(8);
        Collections.reverse(arrayList8);
        ie0.a.d(viewR4, arrayList8.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewR4.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(viewR4, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveShoppingViewHolder", "setUpFavBtn", "(Lcom/tencent/mm/plugin/finder/live/model/context/LiveBuContext;Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowShelfProductItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        f15 f15Var2 = (f15) item.f335606v.getCustom(76);
        z16 = f15Var2 != null && f15Var2.getBoolean(1);
        oh5.g gVar4 = this.P;
        oh5.g gVar5 = this.N;
        if (z16) {
            ((WeImageView) ((oh5.n) gVar5).getValue()).setImageResource(R.raw.finder_live_thumb_filled);
            ((WeImageView) ((oh5.n) gVar5).getValue()).setIconColor(this.itemView.getResources().getColor(R.color.Red_100));
            ((TextView) ((oh5.n) gVar4).getValue()).setTextColor(this.itemView.getResources().getColor(R.color.Red_100));
        } else {
            ((WeImageView) ((oh5.n) gVar5).getValue()).setImageResource(R.raw.finder_live_thumb_outlined);
            ((WeImageView) ((oh5.n) gVar5).getValue()).setIconColor(this.itemView.getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
            ((TextView) ((oh5.n) gVar4).getValue()).setTextColor(this.itemView.getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
        }
        f15 f15Var3 = (f15) item.f335606v.getCustom(76);
        long j16 = f15Var3 != null ? f15Var3.getLong(2) : 0L;
        ((TextView) ((oh5.n) gVar4).getValue()).setText(j16 <= 0 ? this.itemView.getContext().getString(R.string.nmq) : String.valueOf(j16));
        ((View) ((oh5.n) gVar3).getValue()).setOnClickListener(new j3(this, buContext, item));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0a48  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0a4b  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0bd6  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0c47  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0250  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R(androidx.recyclerview.widget.c2 r56, qd2.m0 r57, zk2.j5 r58, tb2.e r59, uk2.h1 r60) {
        /*
            Method dump skipped, instructions count: 3377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk2.b4.R(androidx.recyclerview.widget.c2, qd2.m0, zk2.j5, tb2.e, uk2.h1):void");
    }

    public final void S(boolean z16, sf2.j5 j5Var, tb2.e liveData, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        ((FinderLiveShopPromoteContainer) ((oh5.n) this.G).getValue()).f(z16, liveData, j5Var, iVar);
        if (z16) {
            View view = this.itemView;
            view.setBackground(view.getContext().getDrawable(R.drawable.cjx));
        } else {
            View view2 = this.itemView;
            view2.setBackground(view2.getContext().getDrawable(R.drawable.a8n));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T(qd2.m0 r21, uk2.h1 r22) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk2.b4.T(qd2.m0, uk2.h1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final zk2.j5 q(qd2.m0 r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 605
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk2.b4.q(qd2.m0):zk2.j5");
    }

    public final View r() {
        return (View) ((oh5.n) this.I).getValue();
    }

    public final View s() {
        Object value = this.Z.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final FinderLiveCartEduAnimView v() {
        Object value = ((oh5.n) this.f392824y0).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FinderLiveCartEduAnimView) value;
    }

    public final View w() {
        Object value = ((oh5.n) this.W).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View x() {
        Object value = ((oh5.n) this.f392812p0).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final TextView y() {
        Object value = ((oh5.n) this.U).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final View z() {
        Object value = this.T.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }
}
