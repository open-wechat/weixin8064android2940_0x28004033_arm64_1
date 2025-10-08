package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import java.util.WeakHashMap;
import org.json.JSONException;
import wq4.kg1;

/* loaded from: classes3.dex */
public final class oz extends i {
    public final String A;
    public final androidx.lifecycle.k0 B;

    /* renamed from: p */
    public final aj0.c f107760p;

    /* renamed from: q */
    public final String f107761q;

    /* renamed from: r */
    public final View f107762r;

    /* renamed from: s */
    public final TextView f107763s;

    /* renamed from: t */
    public final RelativeLayout f107764t;

    /* renamed from: u */
    public final RelativeLayout f107765u;

    /* renamed from: v */
    public String f107766v;

    /* renamed from: w */
    public final String f107767w;

    /* renamed from: x */
    public final String f107768x;

    /* renamed from: y */
    public final String f107769y;

    /* renamed from: z */
    public final String f107770z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz(ViewGroup root, aj0.c statusMonitor) throws Resources.NotFoundException {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107760p = statusMonitor;
        this.f107761q = "Finder.FinderLiveNewVisitorPostPlugin";
        View viewFindViewById = root.findViewById(R.id.fq6);
        this.f107762r = viewFindViewById;
        TextView postHint = (TextView) root.findViewById(R.id.fq3);
        this.f107763s = postHint;
        RelativeLayout relativeLayout = (RelativeLayout) root.findViewById(R.id.fq2);
        this.f107764t = relativeLayout;
        RelativeLayout relativeLayout2 = (RelativeLayout) root.findViewById(R.id.t2x);
        this.f107765u = relativeLayout2;
        this.f107766v = "";
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dae);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f107767w = string;
        String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cle);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        this.f107768x = string2;
        String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cl_);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        this.f107769y = string3;
        String string4 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cy_);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        this.f107770z = string4;
        String string5 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.evd);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        this.A = string5;
        this.B = new iz(this);
        viewFindViewById.setOnClickListener(new dz(this, root));
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new ez(this));
        }
        if (relativeLayout2 != null) {
            s65.a1.h(relativeLayout2, new fz(this));
        }
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new gz(this));
        }
        md2.k4 k4Var = md2.k4.f304092a;
        k4Var.f(this, true);
        kotlin.jvm.internal.o.f(postHint, "postHint");
        com.tencent.mm.ui.sj.a(postHint);
        postHint.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_5));
        k4Var.l3(root, "Finder.FinderLiveNewVisitorPostPlugin", false, true);
        if (k4Var.A1()) {
            ViewGroup viewGroup = this.f3734d;
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            hz hzVar = new hz(this, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.d1.u(viewGroup, hzVar);
            viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), y1((int) viewGroup.getContext().getResources().getDimension(R.dimen.dv)));
        }
    }

    public static final boolean s1(oz ozVar) throws Resources.NotFoundException {
        String string;
        kg1 kg1Var = (kg1) ((zd2.e0) ozVar.P0(zd2.e0.class)).f443734m.getValue();
        if (kg1Var == null || (string = kg1Var.getString(1)) == null) {
            string = "";
        }
        boolean z16 = string.length() == 0;
        ViewGroup viewGroup = ozVar.f3734d;
        if (z16) {
            tw4.u7.makeText(viewGroup.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cya), 0).show();
        } else {
            ld2.t tVar = ld2.t.f297797a;
            if (tVar.h(string)) {
                tw4.u7.makeText(viewGroup.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cyb), 0).show();
            } else if (tVar.i(string)) {
                tw4.u7.makeText(viewGroup.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cyc), 0).show();
            } else {
                if (((zd2.e0) ozVar.P0(zd2.e0.class)).f443733i) {
                    return true;
                }
                String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eby);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                tw4.u7.g(viewGroup.getContext(), string2);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean A1() {
        /*
            r4 = this;
            boolean r0 = r4.C1()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L1a
            x52.nl r0 = x52.nl.f420402a
            o32.g r0 = x52.nl.Z2
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r2) goto L1a
            r0 = r2
            goto L1b
        L1a:
            r0 = r1
        L1b:
            boolean r3 = r4.z1()
            if (r3 != 0) goto L27
            boolean r3 = r4.B1()
            if (r3 == 0) goto L2a
        L27:
            if (r0 == 0) goto L2a
            r1 = r2
        L2a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.oz.A1():boolean");
    }

    public final boolean B1() {
        return com.tencent.mm.plugin.finder.assist.p0.f96971a.a(S0()) && ((zd2.e0) P0(zd2.e0.class)).D3();
    }

    public final boolean C1() {
        return (md2.k4.f304092a.N1(S0()) || !kotlin.jvm.internal.o.b(((zd2.k4) P0(zd2.k4.class)).f443879m.getValue(), Boolean.TRUE) || ((zd2.v0) P0(zd2.v0.class)).Q) ? false : true;
    }

    public final void D1() throws JSONException {
        ad2.d dVar;
        zc2.g gVar = (zc2.g) T0(zc2.g.class);
        if (gVar == null || (dVar = gVar.f443535o) == null || !x1()) {
            return;
        }
        String str = dVar.f2526a;
        if (str == null) {
            str = "";
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Jd(2, 10, ph5.c1.j(new oh5.l("recommend_comment_type", "2"), new oh5.l("recommend_comment", str), new oh5.l(oa.b.SOURCE, "1")));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            super.K0(i16);
        } else {
            this.f3734d.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.s(this.f107761q, "setVisible return for isTeenMode", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0047  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M0(aj0.b r3, android.os.Bundle r4) throws org.json.JSONException {
        /*
            r2 = this;
            java.lang.String r0 = "status"
            kotlin.jvm.internal.o.g(r3, r0)
            super.M0(r3, r4)
            int r3 = r3.ordinal()
            r0 = 7
            if (r3 == r0) goto La1
            java.lang.String r0 = ""
            r1 = 123(0x7b, float:1.72E-43)
            if (r3 == r1) goto L9d
            r1 = 127(0x7f, float:1.78E-43)
            if (r3 == r1) goto L6c
            r1 = 235(0xeb, float:3.3E-43)
            if (r3 == r1) goto L5c
            r1 = 237(0xed, float:3.32E-43)
            if (r3 == r1) goto L3b
            r4 = 240(0xf0, float:3.36E-43)
            if (r3 == r4) goto L36
            r4 = 27
            if (r3 == r4) goto L2f
            r4 = 28
            if (r3 == r4) goto L2f
            goto Lb3
        L2f:
            r3 = 8
            r2.K0(r3)
            goto Lb3
        L36:
            r2.w1(r0)
            goto Lb3
        L3b:
            if (r4 == 0) goto L47
            java.lang.String r3 = "isShow"
            boolean r3 = r4.getBoolean(r3)
            r4 = 1
            if (r3 != r4) goto L47
            goto L48
        L47:
            r4 = 0
        L48:
            if (r4 == 0) goto L4e
            r2.t1()
            goto Lb3
        L4e:
            boolean r3 = r2.C1()
            if (r3 == 0) goto L58
            r2.u1()
            goto Lb3
        L58:
            r2.v1()
            goto Lb3
        L5c:
            java.lang.Class<zd2.e0> r3 = zd2.e0.class
            androidx.lifecycle.c1 r3 = r2.P0(r3)
            zd2.e0 r3 = (zd2.e0) r3
            androidx.lifecycle.j0 r3 = r3.f443734m
            androidx.lifecycle.k0 r4 = r2.B
            r3.observe(r2, r4)
            goto Lb3
        L6c:
            if (r4 == 0) goto L75
            java.lang.String r3 = "PARAM_FINDER_LIVE_AUTO_INPUT_MSG"
            java.lang.String r3 = r4.getString(r3)
            goto L76
        L75:
            r3 = 0
        L76:
            if (r3 != 0) goto L79
            goto L7a
        L79:
            r0 = r3
        L7a:
            r2.f107766v = r0
            com.tencent.mm.plugin.finder.assist.p0 r3 = com.tencent.mm.plugin.finder.assist.p0.f96971a
            tb2.e r4 = r2.S0()
            boolean r3 = r3.a(r4)
            if (r3 == 0) goto L97
            java.lang.Class<d62.q> r3 = d62.q.class
            com.tencent.mm.plugin.finder.live.plugin.i r3 = r2.W0(r3)
            d62.q r3 = (d62.q) r3
            if (r3 == 0) goto L97
            java.lang.String r4 = r2.f107761q
            r3.v1(r4)
        L97:
            android.view.View r3 = r2.f107762r
            r3.performClick()
            goto Lb3
        L9d:
            r2.w1(r0)
            goto Lb3
        La1:
            java.lang.Class<zd2.k4> r3 = zd2.k4.class
            androidx.lifecycle.c1 r3 = r2.P0(r3)
            zd2.k4 r3 = (zd2.k4) r3
            com.tencent.mm.plugin.finder.live.plugin.nz r4 = new com.tencent.mm.plugin.finder.live.plugin.nz
            r4.<init>(r2)
            o82.d r3 = r3.f443879m
            r3.observe(r2, r4)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.oz.M0(aj0.b, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        v1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.g0) P0(zd2.g0.class)).I3();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void t1() {
        RelativeLayout relativeLayout = this.f107764t;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.f107765u;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(A1() ? 0 : 8);
        }
        this.f107762r.requestLayout();
    }

    public final void u1() {
        if (md2.k4.f304092a.A1()) {
            return;
        }
        this.f107762r.requestLayout();
        RelativeLayout relativeLayout = this.f107764t;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        RelativeLayout relativeLayout2 = this.f107765u;
        if (relativeLayout2 == null) {
            return;
        }
        relativeLayout2.setVisibility(8);
    }

    public final void v1() {
        RelativeLayout relativeLayout = this.f107764t;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.f107765u;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(A1() ? 0 : 8);
        }
        this.f3734d.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w1(java.lang.String r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.oz.w1(java.lang.String):void");
    }

    public final boolean x1() {
        ad2.d dVar;
        zc2.g gVar = (zc2.g) T0(zc2.g.class);
        String str = (gVar == null || (dVar = gVar.f443535o) == null) ? null : dVar.f2526a;
        if (str == null || str.length() == 0) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f107763s.getText(), str);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        LiveMutableData liveMutableData;
        super.y0();
        ld2.u.n(this, null, null, new kz(this, null), 3, null);
        e72.d0 d0Var = (e72.d0) T0(e72.d0.class);
        if (d0Var == null || (liveMutableData = d0Var.f219527s) == null) {
            return;
        }
        liveMutableData.f105769d = true;
        liveMutableData.observe(this, new lz(this));
    }

    public final int y1(int i16) {
        ViewGroup viewGroup = this.f3734d;
        if (is4.a.q(viewGroup.getContext()) <= 1.0f) {
            return i16;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return (int) k4Var.u0(context, i16);
    }

    public final boolean z1() {
        return !md2.k4.f304092a.J1(S0()) && ((zd2.v0) P0(zd2.v0.class)).f444214s && ((zd2.v0) P0(zd2.v0.class)).f444232v && ((zd2.v0) P0(zd2.v0.class)).f444226u;
    }
}
