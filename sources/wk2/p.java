package wk2;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.finder.live.view.FinderLiveProductRecordView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import wq4.bu2;
import wq4.f14;
import wq4.la0;
import wq4.pr0;

/* loaded from: classes3.dex */
public final class p extends c75.r0 {
    public final TextView A;
    public final ImageView B;
    public final View C;
    public final TextView D;
    public final TextView E;
    public final FinderLiveProductRecordView F;
    public final oh5.g G;
    public final oh5.g H;
    public final TextView I;

    /* renamed from: J, reason: collision with root package name */
    public final TextView f393012J;
    public final TextView K;
    public final View L;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f393013e;

    /* renamed from: f, reason: collision with root package name */
    public final vk2.l1 f393014f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f393015g;

    /* renamed from: h, reason: collision with root package name */
    public final MMRoundCornerImageView f393016h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f393017i;

    /* renamed from: m, reason: collision with root package name */
    public final FinderLiveShopPromoteContainer f393018m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f393019n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f393020o;

    /* renamed from: p, reason: collision with root package name */
    public final LinearLayout f393021p;

    /* renamed from: q, reason: collision with root package name */
    public final View f393022q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f393023r;

    /* renamed from: s, reason: collision with root package name */
    public final View f393024s;

    /* renamed from: t, reason: collision with root package name */
    public final LinearLayout f393025t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f393026u;

    /* renamed from: v, reason: collision with root package name */
    public final ImageView f393027v;

    /* renamed from: w, reason: collision with root package name */
    public final LinearLayout f393028w;

    /* renamed from: x, reason: collision with root package name */
    public final TextView f393029x;

    /* renamed from: y, reason: collision with root package name */
    public final ImageView f393030y;

    /* renamed from: z, reason: collision with root package name */
    public final LinearLayout f393031z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(View itemView, tb2.e liveData, vk2.l1 adapter, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f393013e = liveData;
        this.f393014f = adapter;
        this.f393015g = iVar;
        View viewFindViewById = itemView.findViewById(R.id.f42748l74);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f393016h = (MMRoundCornerImageView) viewFindViewById;
        this.f393017i = oh5.h.a(new i(itemView));
        View viewFindViewById2 = itemView.findViewById(R.id.lce);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f393018m = (FinderLiveShopPromoteContainer) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f393019n = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.f42776lc3);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f393020o = (TextView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.tpj);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f393021p = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.jqq);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f393022q = viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.jrw);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f393023r = (TextView) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.u5a);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f393024s = viewFindViewById8;
        View viewFindViewById9 = itemView.findViewById(R.id.f41803ta2);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f393025t = (LinearLayout) viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(R.id.f41805ta4);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f393026u = (TextView) viewFindViewById10;
        View viewFindViewById11 = itemView.findViewById(R.id.f41804ta3);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f393027v = (ImageView) viewFindViewById11;
        View viewFindViewById12 = itemView.findViewById(R.id.f40015se5);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f393028w = (LinearLayout) viewFindViewById12;
        View viewFindViewById13 = itemView.findViewById(R.id.se7);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f393029x = (TextView) viewFindViewById13;
        View viewFindViewById14 = itemView.findViewById(R.id.se6);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f393030y = (ImageView) viewFindViewById14;
        View viewFindViewById15 = itemView.findViewById(R.id.u4n);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f393031z = (LinearLayout) viewFindViewById15;
        View viewFindViewById16 = itemView.findViewById(R.id.u4p);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.A = (TextView) viewFindViewById16;
        View viewFindViewById17 = itemView.findViewById(R.id.u4o);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.B = (ImageView) viewFindViewById17;
        View viewFindViewById18 = itemView.findViewById(R.id.scj);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.C = viewFindViewById18;
        View viewFindViewById19 = itemView.findViewById(R.id.hbl);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.D = (TextView) viewFindViewById19;
        View viewFindViewById20 = itemView.findViewById(R.id.dke);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        this.E = (TextView) viewFindViewById20;
        View viewFindViewById21 = itemView.findViewById(R.id.l7m);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        this.F = (FinderLiveProductRecordView) viewFindViewById21;
        this.G = oh5.h.a(new j(itemView));
        this.H = oh5.h.a(new k(itemView));
        View viewFindViewById22 = itemView.findViewById(R.id.tvg);
        kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
        this.I = (TextView) viewFindViewById22;
        View viewFindViewById23 = itemView.findViewById(R.id.tvf);
        kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
        this.f393012J = (TextView) viewFindViewById23;
        View viewFindViewById24 = itemView.findViewById(R.id.scw);
        kotlin.jvm.internal.o.f(viewFindViewById24, "findViewById(...)");
        this.K = (TextView) viewFindViewById24;
        View viewFindViewById25 = itemView.findViewById(R.id.rc9);
        kotlin.jvm.internal.o.f(viewFindViewById25, "findViewById(...)");
        this.L = viewFindViewById25;
    }

    public static final void j(p pVar, pr0 pr0Var, tb2.e eVar) {
        pVar.getClass();
        la0 la0Var = (la0) pr0Var.getCustom(15);
        if (la0Var != null) {
            bv4.m mVarC = bv4.n0.c(pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = pVar.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            f14 f14Var = new f14();
            f14Var.set(1, (FinderJumpInfo) la0Var.getCustom(8));
            pa.Mf((pa) mVarC, context, f14Var, null, null, 8, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(wq4.pr0 r7, wq4.b15 r8, android.view.View r9, android.widget.TextView r10, android.widget.ImageView r11) {
        /*
            r6 = this;
            android.view.View r0 = r6.itemView
            android.content.Context r0 = r0.getContext()
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            r1.<init>()
            r2 = 0
            r1.setShape(r2)
            uk2.i3 r3 = uk2.i3.f373753a
            r4 = 4
            java.lang.String r4 = r8.getString(r4)
            java.lang.Integer r4 = r3.r(r4)
            if (r4 == 0) goto L21
            int r4 = r4.intValue()
            goto L28
        L21:
            r4 = 2131101201(0x7f060611, float:1.7814805E38)
            int r4 = r0.getColor(r4)
        L28:
            r1.setColor(r4)
            android.content.res.Resources r4 = r0.getResources()
            r5 = 2131165391(0x7f0700cf, float:1.7944998E38)
            float r4 = r4.getDimension(r5)
            r1.setCornerRadius(r4)
            java.lang.String r4 = r8.getString(r2)
            if (r4 == 0) goto L40
            goto L43
        L40:
            java.lang.String r4 = "\u53c2\u52a0"
        L43:
            r10.setText(r4)
            r4 = 3
            java.lang.String r4 = r8.getString(r4)
            java.lang.Integer r3 = r3.r(r4)
            if (r3 == 0) goto L56
            int r3 = r3.intValue()
            goto L5d
        L56:
            r3 = 2131100293(0x7f060285, float:1.7812963E38)
            int r3 = r0.getColor(r3)
        L5d:
            r10.setTextColor(r3)
            r9.setBackground(r1)
            r10 = 2
            com.tencent.mm.protobuf.f r10 = r8.getCustom(r10)
            wq4.la0 r10 = (wq4.la0) r10
            r1 = 1
            if (r10 != 0) goto L82
            r10 = 7
            java.lang.String r10 = r8.getString(r10)
            if (r10 == 0) goto L7c
            int r10 = r10.length()
            if (r10 <= 0) goto L7c
            r10 = r1
            goto L7d
        L7c:
            r10 = r2
        L7d:
            if (r10 == 0) goto L80
            goto L82
        L80:
            r10 = r2
            goto L83
        L82:
            r10 = r1
        L83:
            r9.setEnabled(r10)
            java.lang.String r10 = r8.getString(r1)
            if (r10 == 0) goto L95
            int r10 = r10.length()
            if (r10 != 0) goto L93
            goto L95
        L93:
            r10 = r2
            goto L96
        L95:
            r10 = r1
        L96:
            if (r10 == 0) goto L9e
            r10 = 8
            r11.setVisibility(r10)
            goto Ldd
        L9e:
            r11.setVisibility(r2)
            d05.u r10 = d05.u.f207372a
            java.lang.Class<pp2.f5> r3 = pp2.f5.class
            d05.v r10 = r10.e(r3)
            java.lang.Class<oe2.r4> r3 = oe2.r4.class
            d05.c r10 = r10.c(r3)
            oe2.r4 r10 = (oe2.r4) r10
            oe2.p3 r10 = (oe2.p3) r10
            oh5.g r10 = r10.H
            oh5.n r10 = (oh5.n) r10
            java.lang.Object r10 = r10.getValue()
            ij0.e r10 = (ij0.e) r10
            oe2.m1 r3 = new oe2.m1
            r3.<init>(r10)
            java.lang.Class<v52.d5> r10 = v52.d5.class
            bv4.m r10 = bv4.n0.c(r10)
            v52.d5 r10 = (v52.d5) r10
            java.lang.String r1 = r8.getString(r1)
            com.tencent.mm.plugin.finder.storage.f40 r4 = com.tencent.mm.plugin.finder.storage.f40.f119622f
            dz0.p7 r10 = (dz0.p7) r10
            oe2.q3 r10 = r10.aa(r1, r4)
            gj0.c r10 = r3.a(r10)
            r10.c(r11)
        Ldd:
            android.content.res.Resources r10 = r0.getResources()
            r11 = 2131165506(0x7f070142, float:1.7945231E38)
            float r10 = r10.getDimension(r11)
            int r10 = (int) r10
            r9.setPadding(r10, r2, r10, r2)
            wk2.e r10 = new wk2.e
            r10.<init>(r8, r6, r0, r7)
            r9.setOnClickListener(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wk2.p.k(wq4.pr0, wq4.b15, android.view.View, android.widget.TextView, android.widget.ImageView):void");
    }

    public final void l(qd2.i0 i0Var) {
        if (!((zd2.v0) this.f393013e.a(zd2.v0.class)).P) {
            View viewN = n();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder", "bindPromoteBtn", "(Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowBulkBuyItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder", "bindPromoteBtn", "(Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowBulkBuyItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN2 = n();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder", "bindPromoteBtn", "(Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowBulkBuyItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveBulkBuyViewHolder", "bindPromoteBtn", "(Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowBulkBuyItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (i0Var.f335592v.getInteger(14) == 1) {
            o().setText(this.itemView.getContext().getResources().getString(R.string.eep));
            o().setTextColor(this.itemView.getContext().getResources().getColor(R.color.f35933pz));
            n().setBackgroundResource(R.drawable.a2z);
        } else {
            o().setText(this.itemView.getContext().getResources().getString(R.string.eeo));
            o().setTextColor(this.itemView.getContext().getResources().getColor(R.color.f35393an));
            n().setBackgroundResource(R.drawable.a8d);
        }
        n().setOnClickListener(new h(this, i0Var));
    }

    public final View n() {
        Object value = ((oh5.n) this.G).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final TextView o() {
        Object value = ((oh5.n) this.H).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final boolean p() {
        if (!md2.k4.f304092a.A1()) {
            tb2.e eVar = tb2.e.f363001m;
            if (!(eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).Q : false)) {
                return false;
            }
        }
        return true;
    }

    public final void q(pr0 pr0Var, long j16, String str) {
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434379s;
        lf0.g gVar = new lf0.g();
        yc2.u3 u3Var = yc2.u3.f434607e;
        gVar.o("commerceAction", 1081);
        boolean z16 = false;
        gVar.p(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, pr0Var.getLong(0));
        gVar.h("request_id", pr0Var.getString(23));
        gVar.h("extra_report_json", pr0Var.getString(22));
        if (j16 > 0) {
            gVar.p("productId", j16);
        }
        if (str.length() > 0) {
            gVar.h("btn_word", str);
        }
        bu2 bu2Var = (bu2) pr0Var.getCustom(12);
        if (bu2Var != null && bu2Var.getInteger(0) == 2) {
            z16 = true;
        }
        gVar.r("if_require_explaining", z16);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void r(boolean z16, sf2.j5 j5Var, tb2.e liveData, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f393018m.f(z16, liveData, j5Var, iVar);
        if (z16) {
            View view = this.itemView;
            view.setBackground(view.getContext().getDrawable(R.drawable.cjx));
        } else {
            View view2 = this.itemView;
            view2.setBackground(view2.getContext().getDrawable(R.drawable.a8n));
        }
    }
}
