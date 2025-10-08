package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveHonorView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.dz1;
import wq4.jo1;
import wq4.m21;
import wq4.th1;
import wq4.tj3;

/* loaded from: classes3.dex */
public final class yw extends i {
    public final Resources A;
    public final View B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final View F;
    public final RecyclerView G;
    public final LiveBottomSheetPanel H;
    public final ProgressBar I;

    /* renamed from: J */
    public final View f109172J;
    public final View K;
    public final FinderLiveHonorView L;
    public final TextView M;
    public final TextView N;
    public final View P;
    public final View Q;
    public final od2.f6 R;
    public final RoundCornerRelativeLayout S;
    public final ImageView T;
    public final TextView U;
    public th1 V;
    public com.tencent.mm.ui.widget.dialog.i1 W;
    public com.tencent.mm.ui.widget.dialog.i1 X;
    public ArrayList Y;
    public final tw4.t4 Z;

    /* renamed from: l1 */
    public final Map f109173l1;

    /* renamed from: p */
    public final aj0.c f109174p;

    /* renamed from: p0 */
    public final AppBarLayout f109175p0;

    /* renamed from: q */
    public final String f109176q;

    /* renamed from: r */
    public final String f109177r;

    /* renamed from: s */
    public final String f109178s;

    /* renamed from: t */
    public final int f109179t;

    /* renamed from: u */
    public final int f109180u;

    /* renamed from: v */
    public final int f109181v;

    /* renamed from: w */
    public final int f109182w;

    /* renamed from: x */
    public final int f109183x;

    /* renamed from: x0 */
    public final int f109184x0;

    /* renamed from: y */
    public final int f109185y;

    /* renamed from: y0 */
    public final int f109186y0;

    /* renamed from: z */
    public int f109187z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw(ViewGroup root, md2.n4 uiMode, aj0.c statusMonitor) throws Resources.NotFoundException {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f109174p = statusMonitor;
        this.f109176q = "Finder.FinderLiveMemberListPlugin";
        this.f109177r = "PORTRAIT_ACTION_GOTO_PROFILE_MEMBERLIST";
        this.f109178s = "PORTRAIT_ACTION_KEY_FINDER_USERNAME";
        this.f109179t = 1;
        this.f109180u = 10;
        this.f109181v = 11;
        this.f109182w = 12;
        this.f109183x = 13;
        this.f109185y = 14;
        int iN = (int) (com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * (x52.nl.f420402a.n() / 100.0f));
        Resources resources = root.getContext().getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        this.A = resources;
        View viewFindViewById = root.findViewById(R.id.f9p);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.B = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.f9w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.C = textView;
        View viewFindViewById3 = root.findViewById(R.id.f9r);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.D = (TextView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.f9l);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = root.findViewById(R.id.f9k);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.E = (TextView) viewFindViewById5;
        View viewFindViewById6 = root.findViewById(R.id.f9m);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.F = viewFindViewById6;
        View viewFindViewById7 = root.findViewById(R.id.f9j);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById7;
        this.G = recyclerView;
        View viewFindViewById8 = root.findViewById(R.id.f9h);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) viewFindViewById8;
        this.H = liveBottomSheetPanel;
        View viewFindViewById9 = root.findViewById(R.id.f9i);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById9;
        View viewFindViewById10 = root.findViewById(R.id.f9q);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.I = (ProgressBar) viewFindViewById10;
        View viewFindViewById11 = root.findViewById(R.id.f9g);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f109172J = viewFindViewById11;
        View viewFindViewById12 = root.findViewById(R.id.f9n);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.K = viewFindViewById12;
        View viewFindViewById13 = root.findViewById(R.id.f4r);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.L = (FinderLiveHonorView) viewFindViewById13;
        View viewFindViewById14 = root.findViewById(R.id.f9x);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.M = (TextView) viewFindViewById14;
        View viewFindViewById15 = root.findViewById(R.id.f9v);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.N = (TextView) viewFindViewById15;
        View viewFindViewById16 = root.findViewById(R.id.r6h);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.P = viewFindViewById16;
        View viewFindViewById17 = root.findViewById(R.id.f9d);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.Q = viewFindViewById17;
        Context context = R0().getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Resources resources2 = root.getContext().getResources();
        kotlin.jvm.internal.o.f(resources2, "getResources(...)");
        od2.f6 f6Var = new od2.f6(uiMode, context, resources2, recyclerView, viewFindViewById17, liveBottomSheetPanel, (zd2.v0) P0(zd2.v0.class), (zd2.b5) P0(zd2.b5.class), this);
        this.R = f6Var;
        View viewFindViewById18 = root.findViewById(R.id.f9u);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) viewFindViewById18;
        this.S = roundCornerRelativeLayout;
        View viewFindViewById19 = root.findViewById(R.id.f9f);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.T = (ImageView) viewFindViewById19;
        View viewFindViewById20 = root.findViewById(R.id.eqh);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        this.U = (TextView) viewFindViewById20;
        this.Y = new ArrayList();
        this.Z = new lw(this);
        this.f109175p0 = (AppBarLayout) root.findViewById(R.id.f9b);
        this.f109184x0 = is4.a.b(root.getContext(), 64);
        resources.getColor(R.color.a9e);
        this.f109186y0 = resources.getColor(R.color.f);
        ViewGroup.LayoutParams layoutParams = roundCornerRelativeLayout.getLayoutParams();
        int i16 = layoutParams != null ? layoutParams.height : 0;
        this.f109187z = i16;
        if (i16 <= 0) {
            this.f109187z = resources.getDimensionPixelOffset(R.dimen.dn);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMemberListPlugin", "initTitleGroupHeight:" + this.f109187z, null);
        recyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));
        recyclerView.setAdapter(f6Var);
        int i17 = this.f109187z;
        ViewGroup viewGroup = this.f3734d;
        int iC = com.tencent.mm.ui.nk.c(viewGroup.getContext());
        if (v0()) {
            liveBottomSheetPanel.getLayoutParams().width = com.tencent.mm.ui.nk.b(viewGroup.getContext()).y;
            liveBottomSheetPanel.setTranslationX(com.tencent.mm.ui.nk.b(viewGroup.getContext()).x);
            liveBottomSheetPanel.setForbidNestScroll(true);
            liveBottomSheetPanel.setOnClickListener(uv.f108597d);
            relativeLayout.getLayoutParams().height = com.tencent.mm.ui.nk.b(viewGroup.getContext()).y - i17;
            recyclerView.getLayoutParams().height = com.tencent.mm.ui.nk.b(viewGroup.getContext()).y - i17;
        } else {
            liveBottomSheetPanel.setTranslationY(com.tencent.mm.ui.nk.b(viewGroup.getContext()).y);
            liveBottomSheetPanel.getLayoutParams().height = iN;
            ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin += iC;
            int i18 = (iN - i17) - iC;
            relativeLayout.getLayoutParams().height = i18;
            recyclerView.getLayoutParams().height = i18;
        }
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        this.f109173l1 = new LinkedHashMap();
    }

    public static final void s1(yw ywVar, boolean z16) {
        FinderContact finderContact;
        FinderContact finderContact2;
        StringBuilder sb6 = new StringBuilder("kickMember:");
        th1 th1Var = ywVar.V;
        String username = null;
        sb6.append((th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getUsername());
        com.tencent.mm.sdk.platformtools.m2.j(ywVar.f109176q, sb6.toString(), null);
        qb2.dd ddVarV0 = ywVar.V0();
        if (ddVarV0 != null) {
            th1 th1Var2 = ywVar.V;
            if (th1Var2 != null && (finderContact = (FinderContact) th1Var2.getCustom(0)) != null) {
                username = finderContact.getUsername();
            }
            ((qb2.e4) ddVarV0).v(username, z16, 2, new bw(ywVar));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void B(Bundle bundle, Object obj, long j16) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", this.f109177r)) {
            pw pwVar = new pw(this, bundle, obj, j16);
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.i(pwVar, j16);
        }
    }

    @Override // aj0.a
    public boolean B0() {
        if (u0() != 0) {
            return false;
        }
        LiveBottomSheetPanel.b(this.H, null, 1, null);
        if (this.f109174p.getLiveRole() != 1) {
            return true;
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.A;
        yc2.i3 i3Var = yc2.i3.f433986e;
        pp2.qa.L6(qaVar, i4Var, String.valueOf(3), null, 4, null);
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        if (i16 != 0) {
            ((zd2.x0) P0(zd2.x0.class)).C = "";
            this.R.w();
        } else {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((yc2.p0) mVarC).Ke(3, (24 & 2) != 0 ? null : null, (24 & 4) != 0 ? null : null, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.L.getClass();
        od2.f6 f6Var = this.R;
        f6Var.w();
        this.B.setOnClickListener(null);
        this.f109172J.setOnClickListener(null);
        this.E.setOnClickListener(null);
        this.K.setOnClickListener(null);
        this.H.setOnVisibilityListener(null);
        f6Var.D = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // aj0.a
    public void q0(int i16, int i17, Bundle bundle) {
        boolean z16 = (((zd2.x0) P0(zd2.x0.class)).N3() && ((ae2.j) P0(ae2.j.class)).f2644g) ? false : true;
        if (!ah0.v.y(i17, 16) || !z16) {
            K0(8);
            return;
        }
        if (u0() != 0) {
            K0(0);
            ac2.l.f2427a.b(ac2.a.f2357d);
            boolean z17 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_MEMBER_SKIP_LOADING") : false;
            LiveBottomSheetPanel liveBottomSheetPanel = this.H;
            od2.f6 f6Var = this.R;
            if (z17) {
                liveBottomSheetPanel.post(new rw(this));
                f6Var.x();
                return;
            }
            this.I.setVisibility(0);
            this.D.setVisibility(8);
            View view = this.F;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberListPlugin", "showMembersListLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberListPlugin", "showMembersListLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.S.setVisibility(8);
            this.G.setVisibility(8);
            f6Var.x();
            liveBottomSheetPanel.post(new sw(this));
            int i18 = t1() ? 1 : 2;
            qb2.dd ddVarV0 = V0();
            if (ddVarV0 != null) {
                ((qb2.e4) ddVarV0).A(i18, new uw(this));
            }
            boolean zW1 = md2.k4.f304092a.W1(S0());
            FinderLiveHonorView finderLiveHonorView = this.L;
            if (!zW1 || !((zd2.v0) P0(zd2.v0.class)).f444217s3) {
                finderLiveHonorView.setVisibility(8);
            } else {
                finderLiveHonorView.b();
                ld2.u.n(this, null, null, new qw(this, null), 3, null);
            }
        }
    }

    public final boolean t1() {
        return md2.k4.f304092a.A1() || ((zd2.v0) P0(zd2.v0.class)).Q;
    }

    public final void u1(m21 m21Var, boolean z16) throws JSONException, Resources.NotFoundException {
        String str;
        int i16;
        Object[] objArr;
        String string;
        Iterator it;
        String str2;
        Object next;
        int i17;
        Iterator it5;
        dz1 dz1Var;
        int i18;
        int i19;
        Object next2;
        String username;
        String username2;
        FinderContact finderContact;
        FinderContact finderContact2;
        ArrayList arrayList = ((zd2.b5) P0(zd2.b5.class)).f443607f;
        ArrayList arrayList2 = ((zd2.b5) P0(zd2.b5.class)).f443609h;
        int i26 = ((zd2.b5) P0(zd2.b5.class)).f443610i;
        int i27 = ((zd2.b5) P0(zd2.b5.class)).f443611m;
        boolean z17 = arrayList == null || arrayList.isEmpty();
        LinkedList<dz1> linkedList = ((zd2.v0) P0(zd2.v0.class)).f444121a5;
        String str3 = ((zd2.b5) P0(zd2.b5.class)).f443612n;
        Long lValueOf = m21Var != null ? Long.valueOf(m21Var.getLong(14)) : null;
        if (TextUtils.isEmpty(str3)) {
            this.U.setVisibility(8);
        } else if (!md2.k4.f304092a.A1()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f109176q, "loadAdBg url:" + str3, null);
            int width = this.H.getWidth();
            ImageView imageView = this.T;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = (int) (width * 0.5625f);
            imageView.requestLayout();
            imageView.post(new jw(this, str3));
        }
        if (z17 && z16) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f109176q, "onGetLiveOnlineMemberSuccess autoRefresh but onlineMembers Is Empty!", null);
            return;
        }
        float dimension = this.S.getContext().getResources().getDimension(R.dimen.c9);
        this.S.c(dimension, dimension, 0.0f, 0.0f);
        ((LinkedHashMap) this.f109173l1).clear();
        if (z17) {
            View view = this.F;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberListPlugin", "onGetLiveOnlineMemberSuccess", "(Lcom/tencent/mm/protocal/protobuf/FinderGetLiveOnlineMemberResp;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberListPlugin", "onGetLiveOnlineMemberSuccess", "(Lcom/tencent/mm/protocal/protobuf/FinderGetLiveOnlineMemberResp;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.I.setVisibility(8);
            this.S.setVisibility(0);
            this.G.setVisibility(8);
            this.D.setVisibility(8);
            x1(m21Var);
            w1(lValueOf);
            objArr = null;
        } else {
            View view2 = this.F;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberListPlugin", "onGetLiveOnlineMemberSuccess", "(Lcom/tencent/mm/protocal/protobuf/FinderGetLiveOnlineMemberResp;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberListPlugin", "onGetLiveOnlineMemberSuccess", "(Lcom/tencent/mm/protocal/protobuf/FinderGetLiveOnlineMemberResp;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.I.setVisibility(8);
            this.S.setVisibility(0);
            this.G.setVisibility(0);
            this.D.setVisibility(8);
            x1(m21Var);
            ArrayList arrayList5 = new ArrayList();
            for (dz1 dz1Var2 : linkedList) {
                dz1 dz1Var3 = new dz1();
                dz1Var3.parseFrom(dz1Var2.toByteArray());
                arrayList5.add(dz1Var3);
            }
            String str4 = "";
            if (!((zd2.v0) P0(zd2.v0.class)).Z4.isEmpty()) {
                Iterator it6 = ((zd2.v0) P0(zd2.v0.class)).Z4.iterator();
                while (it6.hasNext()) {
                    dz1 dz1Var4 = (dz1) it6.next();
                    Iterator it7 = arrayList5.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            it = it6;
                            str2 = str4;
                            next = null;
                            break;
                        }
                        next = it7.next();
                        it = it6;
                        th1 th1Var = (th1) ((dz1) next).getCustom(0);
                        if (th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null || (username = finderContact2.getUsername()) == null) {
                            username = str4;
                        }
                        str2 = str4;
                        th1 th1Var2 = (th1) dz1Var4.getCustom(0);
                        if (th1Var2 == null || (finderContact = (FinderContact) th1Var2.getCustom(0)) == null || (username2 = finderContact.getUsername()) == null) {
                            username2 = str2;
                        }
                        if (kotlin.jvm.internal.o.b(username, username2)) {
                            break;
                        }
                        it6 = it;
                        str4 = str2;
                    }
                    dz1 dz1Var5 = (dz1) next;
                    if (dz1Var5 != null) {
                        int i28 = 1;
                        LinkedList list = dz1Var5.getList(1);
                        kotlin.jvm.internal.o.f(list, "getItems(...)");
                        Iterator it8 = list.iterator();
                        while (it8.hasNext()) {
                            tj3 tj3Var = (tj3) it8.next();
                            LinkedList list2 = dz1Var4.getList(i28);
                            if (list2 != null) {
                                Iterator it9 = list2.iterator();
                                while (true) {
                                    if (!it9.hasNext()) {
                                        it5 = it8;
                                        dz1Var = dz1Var4;
                                        i18 = i27;
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it9.next();
                                    Iterator it10 = it9;
                                    tj3 tj3Var2 = (tj3) next2;
                                    it5 = it8;
                                    dz1Var = dz1Var4;
                                    jo1 jo1Var = (jo1) tj3Var2.getCustom(0);
                                    String string2 = jo1Var != null ? jo1Var.getString(0) : null;
                                    i18 = i27;
                                    jo1 jo1Var2 = (jo1) tj3Var.getCustom(0);
                                    if (kotlin.jvm.internal.o.b(string2, jo1Var2 != null ? jo1Var2.getString(0) : null) && tj3Var.getInteger(1) >= tj3Var2.getInteger(1)) {
                                        break;
                                    }
                                    it9 = it10;
                                    it8 = it5;
                                    dz1Var4 = dz1Var;
                                    i27 = i18;
                                }
                                tj3 tj3Var3 = (tj3) next2;
                                if (tj3Var3 != null) {
                                    i19 = 1;
                                    tj3Var.set(1, Integer.valueOf(tj3Var.getInteger(1) - tj3Var3.getInteger(1)));
                                }
                                i28 = i19;
                                it8 = it5;
                                dz1Var4 = dz1Var;
                                i27 = i18;
                            } else {
                                it5 = it8;
                                dz1Var = dz1Var4;
                                i18 = i27;
                            }
                            i19 = 1;
                            i28 = i19;
                            it8 = it5;
                            dz1Var4 = dz1Var;
                            i27 = i18;
                        }
                        i17 = i27;
                        LinkedList list3 = dz1Var5.getList(i28);
                        kotlin.jvm.internal.o.f(list3, "getItems(...)");
                        ah0.v.c0(list3, zv.f109335d);
                    } else {
                        i17 = i27;
                    }
                    it6 = it;
                    str4 = str2;
                    i27 = i17;
                }
                str = str4;
                i16 = i27;
                ah0.v.a0(arrayList5, aw.f106028d);
            } else {
                str = "";
                i16 = i27;
            }
            if (arrayList5.size() > 0) {
                x52.nl nlVar = x52.nl.f420402a;
                int iIntValue = ((Number) ((o32.g) ((oh5.n) x52.nl.S2).getValue()).p()).intValue();
                if (iIntValue == 1) {
                    for (int i29 = 0; i29 < 2; i29++) {
                        arrayList5.add(arrayList5.get(0));
                    }
                } else if (iIntValue == 2) {
                    for (int i36 = 0; i36 < 13; i36++) {
                        arrayList5.add(arrayList5.get(0));
                    }
                } else if (iIntValue == 3) {
                    for (int i37 = 0; i37 < 39; i37++) {
                        arrayList5.add(arrayList5.get(0));
                    }
                }
            }
            this.Y = arrayList5;
            w1(lValueOf);
            for (dz1 dz1Var6 : ((zd2.v0) P0(zd2.v0.class)).f444121a5) {
                ah0.v.c0(((zd2.v0) P0(zd2.v0.class)).Z4, new mw(dz1Var6));
                ((zd2.v0) P0(zd2.v0.class)).Z4.add(dz1Var6);
            }
            ((rd5.t0) rd5.t0.f344539d).p(new nw(this));
            boolean z18 = t1() ? ((zd2.v0) P0(zd2.v0.class)).f444145f3 : ((zd2.v0) P0(zd2.v0.class)).f444151g3;
            this.R.K = ((zd2.v0) P0(zd2.v0.class)).f444178l4;
            this.R.L = ((zd2.v0) P0(zd2.v0.class)).f444183m4;
            od2.f6 f6Var = this.R;
            ArrayList arrayList6 = this.Y;
            th1 th1Var3 = ((zd2.b5) P0(zd2.b5.class)).f443608g;
            long j16 = m21Var != null ? m21Var.getLong(12) : 0L;
            String str5 = (m21Var == null || (string = m21Var.getString(15)) == null) ? str : string;
            objArr = null;
            f6Var.I(arrayList6, arrayList, th1Var3, arrayList2, i26, i16, j16, str5, z18);
            od2.f6 f6Var2 = this.R;
            boolean z19 = ((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) P0(zd2.z0.class)).f444372s).getValue()).f444036i;
            f6Var2.getClass();
            this.R.notifyDataSetChanged();
            this.G.getViewTreeObserver().addOnGlobalLayoutListener(new ow(this));
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f109176q, "onGetLiveOnlineByRoomSuccess onlineCnt:" + arrayList.size() + " offlineCnt:" + arrayList2.size() + ",amount count:" + md2.k4.f304092a.I0(((zd2.x0) P0(zd2.x0.class)).f444317q), objArr);
    }

    public final void v1(int i16, Integer num) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put(oa.b.SOURCE, 2);
        jSONObject.put("identity", num);
        qb2.nc ncVar = qb2.nc.f334681a;
        tb2.e eVar = qb2.nc.E;
        int i17 = 0;
        if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).E3()) {
            i17 = 1;
        }
        jSONObject.put("display_type", i17 ^ 1);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        if (md2.k4.f304092a.A1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.Y1, string, null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0.Ma((yc2.p0) mVarC2, yc2.q3.A2, string, 0L, null, null, null, null, null, 252, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x03c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w1(java.lang.Long r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1078
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.yw.w1(java.lang.Long):void");
    }

    public final void x1(m21 m21Var) throws Resources.NotFoundException {
        String string;
        StringBuilder sb6 = new StringBuilder("");
        if (m21Var == null || (string = m21Var.getString(15)) == null) {
            string = null;
        } else {
            if (string.length() == 0) {
                string = md2.k4.f304092a.T(m21Var.getLong(12), 4);
            }
        }
        String str = string != null ? string : "";
        String string2 = m21Var != null ? m21Var.getString(17) : null;
        String string3 = m21Var != null ? m21Var.getString(18) : null;
        boolean zA3 = ((zd2.b5) P0(zd2.b5.class)).A3();
        StringBuilder sb7 = new StringBuilder("heatlimit showTitle isAnchorOrAssistant ");
        sb7.append(t1());
        sb7.append(", svrHeatStr:");
        sb7.append(str);
        sb7.append(", heatValue:");
        sb7.append(m21Var != null ? Long.valueOf(m21Var.getLong(12)) : null);
        sb7.append(", svrViewedMemberCountStr ");
        sb7.append(string2);
        sb7.append(", svrOnlineCountStr ");
        sb7.append(string3);
        sb7.append(", boardNewVersion: ");
        sb7.append(zA3);
        com.tencent.mm.sdk.platformtools.m2.j(this.f109176q, sb7.toString(), null);
        if (u0() == 0 && ((zd2.x0) P0(zd2.x0.class)).f4()) {
            if (string3 != null) {
                zd2.x0 x0Var = (zd2.x0) P0(zd2.x0.class);
                x0Var.C = string3;
                x0Var.e4();
            }
            sg sgVar = (sg) W0(sg.class);
            if (sgVar != null) {
                sgVar.z1(ph5.b0.c(new oh5.l(3, null)), false, false);
            }
        }
        if (t1() || zA3) {
            if (string3 != null) {
                if (!(string3.length() > 0)) {
                    string3 = null;
                }
                if (string3 != null) {
                    sb6.append(string3);
                }
            }
            boolean zT1 = t1();
            ViewGroup viewGroup = this.f3734d;
            if (zT1 && string2 != null) {
                if (!(string2.length() > 0)) {
                    string2 = null;
                }
                if (string2 != null) {
                    if (sb6.length() > 0) {
                        sb6.append(" \u00b7 ");
                    }
                    sb6.append(viewGroup.getContext().getString(R.string.m9k, string2));
                }
            }
            String str2 = (wk5.n0.K(str) ^ true) && (!kotlin.jvm.internal.o.b(str, "0") || t1()) ? str : null;
            if (str2 != null) {
                if (sb6.length() > 0) {
                    sb6.append(" \u00b7 ");
                }
                sb6.append(viewGroup.getContext().getString(R.string.ek4, str2));
            }
        }
        this.C.setText(sb6.toString());
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        this.B.setOnClickListener(new cw(this));
        this.f109172J.setOnClickListener(new dw(this));
        this.E.setOnClickListener(new ew(this));
        this.K.setOnClickListener(new fw(this));
        this.H.setOnVisibilityListener(new gw(this));
        this.R.D = new hw(this);
        AppBarLayout appBarLayout = this.f109175p0;
        if (appBarLayout != null) {
            sv svVar = new sv(this);
            svVar.a(appBarLayout, 0);
            appBarLayout.a(svVar);
        }
    }
}
