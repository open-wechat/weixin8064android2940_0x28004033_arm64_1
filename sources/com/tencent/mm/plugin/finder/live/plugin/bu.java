package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import wq4.dz1;
import wq4.jo1;
import wq4.m21;
import wq4.th1;
import wq4.tj3;

/* loaded from: classes3.dex */
public final class bu extends i {
    public int A;
    public final Resources B;
    public final Activity C;
    public final View D;
    public final ImageView E;
    public final TabLayout F;
    public final View G;
    public final TextView H;
    public final TextView I;

    /* renamed from: J */
    public final TextView f106146J;
    public final TextView K;
    public final View L;
    public final RecyclerView M;
    public final LiveBottomSheetPanel N;
    public final ProgressBar P;
    public final View Q;
    public final View R;
    public final TextView S;
    public final TextView T;
    public final View U;
    public final View V;
    public final od2.f6 W;
    public final oh5.g X;
    public final RoundCornerRelativeLayout Y;
    public final View Z;

    /* renamed from: l1 */
    public com.tencent.mm.ui.widget.dialog.i1 f106147l1;

    /* renamed from: p */
    public final md2.n4 f106148p;

    /* renamed from: p0 */
    public final ImageView f106149p0;

    /* renamed from: p1 */
    public com.tencent.mm.ui.widget.dialog.i1 f106150p1;

    /* renamed from: q */
    public final aj0.c f106151q;

    /* renamed from: q1 */
    public ArrayList f106152q1;

    /* renamed from: r */
    public final String f106153r;

    /* renamed from: r1 */
    public final tw4.t4 f106154r1;

    /* renamed from: s */
    public final String f106155s;

    /* renamed from: s1 */
    public final AppBarLayout f106156s1;

    /* renamed from: t */
    public final String f106157t;

    /* renamed from: t1 */
    public final int f106158t1;

    /* renamed from: u */
    public final int f106159u;

    /* renamed from: u1 */
    public final int f106160u1;

    /* renamed from: v */
    public final int f106161v;

    /* renamed from: v1 */
    public final Map f106162v1;

    /* renamed from: w */
    public final int f106163w;

    /* renamed from: x */
    public final int f106164x;

    /* renamed from: x0 */
    public final TextView f106165x0;

    /* renamed from: y */
    public final int f106166y;

    /* renamed from: y0 */
    public th1 f106167y0;

    /* renamed from: z */
    public final int f106168z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu(ViewGroup root, md2.n4 uiMode, aj0.c statusMonitor) throws Resources.NotFoundException {
        View viewInflate;
        ViewGroup.LayoutParams layoutParams;
        int i16;
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106148p = uiMode;
        this.f106151q = statusMonitor;
        this.f106153r = "Finder.FinderLiveMemberListPlugin";
        this.f106155s = "PORTRAIT_ACTION_GOTO_PROFILE_MEMBERLIST";
        this.f106157t = "PORTRAIT_ACTION_KEY_FINDER_USERNAME";
        this.f106159u = 1;
        this.f106161v = 10;
        this.f106163w = 11;
        this.f106164x = 12;
        this.f106166y = 13;
        this.f106168z = 14;
        int iN = (int) (com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * (x52.nl.f420402a.n() / 100.0f));
        Resources resources = root.getContext().getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        this.B = resources;
        Context context = R0().getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        this.C = activity;
        if (Build.VERSION.SDK_INT > 25) {
            md2.p4 p4Var = md2.p4.f304158a;
            LayoutInflater layoutInflater = activity.getLayoutInflater();
            kotlin.jvm.internal.o.f(layoutInflater, "getLayoutInflater(...)");
            viewInflate = (ViewGroup) p4Var.b(R.layout.e4n, root, false, uiMode, activity, layoutInflater);
        } else {
            viewInflate = LayoutInflater.from(root.getContext()).inflate(R.layout.e4n, root, false);
            kotlin.jvm.internal.o.d(viewInflate);
        }
        View view = viewInflate;
        this.D = view;
        View viewFindViewById = root.findViewById(R.id.agx);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.E = imageView;
        View viewFindViewById2 = root.findViewById(R.id.nv8);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TabLayout tabLayout = (TabLayout) viewFindViewById2;
        this.F = tabLayout;
        View viewFindViewById3 = root.findViewById(R.id.s_m);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ViewPager viewPager = (ViewPager) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.f9p);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.G = viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R.id.f9w);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.H = textView;
        View viewFindViewById6 = view.findViewById(R.id.f9r);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.I = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.f9l);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f106146J = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.f9k);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.K = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R.id.f9m);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.L = viewFindViewById9;
        View viewFindViewById10 = view.findViewById(R.id.f9j);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById10;
        this.M = recyclerView;
        View viewFindViewById11 = root.findViewById(R.id.f9h);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) viewFindViewById11;
        this.N = liveBottomSheetPanel;
        View viewFindViewById12 = view.findViewById(R.id.f9i);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById12;
        View viewFindViewById13 = view.findViewById(R.id.f9q);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.P = (ProgressBar) viewFindViewById13;
        View viewFindViewById14 = root.findViewById(R.id.f9g);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.Q = viewFindViewById14;
        View viewFindViewById15 = root.findViewById(R.id.f9n);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.R = viewFindViewById15;
        View viewFindViewById16 = root.findViewById(R.id.f9x);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.S = (TextView) viewFindViewById16;
        View viewFindViewById17 = root.findViewById(R.id.f9v);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.T = (TextView) viewFindViewById17;
        View viewFindViewById18 = root.findViewById(R.id.r6h);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.U = viewFindViewById18;
        View viewFindViewById19 = root.findViewById(R.id.f9d);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.V = viewFindViewById19;
        Context context2 = R0().getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        Resources resources2 = root.getContext().getResources();
        kotlin.jvm.internal.o.f(resources2, "getResources(...)");
        od2.f6 f6Var = new od2.f6(uiMode, context2, resources2, recyclerView, viewFindViewById19, liveBottomSheetPanel, (zd2.v0) P0(zd2.v0.class), (zd2.b5) P0(zd2.b5.class), this);
        this.W = f6Var;
        oh5.g gVarA = oh5.h.a(new au(this));
        this.X = gVarA;
        View viewFindViewById20 = root.findViewById(R.id.f9u);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) viewFindViewById20;
        this.Y = roundCornerRelativeLayout;
        View viewFindViewById21 = root.findViewById(R.id.f9t);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        this.Z = viewFindViewById21;
        View viewFindViewById22 = root.findViewById(R.id.f9f);
        kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
        this.f106149p0 = (ImageView) viewFindViewById22;
        View viewFindViewById23 = root.findViewById(R.id.eqh);
        kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
        this.f106165x0 = (TextView) viewFindViewById23;
        this.f106152q1 = new ArrayList();
        this.f106154r1 = new mt(this);
        this.f106156s1 = (AppBarLayout) root.findViewById(R.id.f9b);
        this.f106158t1 = is4.a.b(root.getContext(), 64);
        resources.getColor(R.color.a9e);
        this.f106160u1 = resources.getColor(R.color.f);
        ViewGroup.LayoutParams layoutParams2 = roundCornerRelativeLayout.getLayoutParams();
        int i17 = layoutParams2 != null ? layoutParams2.height : 0;
        this.A = i17;
        if (i17 <= 0) {
            this.A = resources.getDimensionPixelOffset(R.dimen.dn);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMemberListPlugin", "initTitleGroupHeight:" + this.A, null);
        recyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));
        recyclerView.setAdapter(f6Var);
        int i18 = this.A;
        ViewGroup viewGroup = this.f3734d;
        int iC = com.tencent.mm.ui.nk.c(viewGroup.getContext());
        if (v0()) {
            liveBottomSheetPanel.getLayoutParams().width = com.tencent.mm.ui.nk.b(viewGroup.getContext()).y;
            liveBottomSheetPanel.setTranslationX(com.tencent.mm.ui.nk.b(viewGroup.getContext()).x);
            liveBottomSheetPanel.setForbidNestScroll(true);
            liveBottomSheetPanel.setOnClickListener(os.f107751d);
            relativeLayout.getLayoutParams().height = com.tencent.mm.ui.nk.b(viewGroup.getContext()).y - i18;
            recyclerView.getLayoutParams().height = com.tencent.mm.ui.nk.b(viewGroup.getContext()).y - i18;
        } else {
            liveBottomSheetPanel.setTranslationY(com.tencent.mm.ui.nk.b(viewGroup.getContext()).y);
            liveBottomSheetPanel.getLayoutParams().height = iN;
            ViewGroup.LayoutParams layoutParams3 = relativeLayout.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin += iC;
            int i19 = (iN - i18) - iC;
            relativeLayout.getLayoutParams().height = i19;
            recyclerView.getLayoutParams().height = i19;
        }
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        List listI = ph5.c0.i(view, ((com.tencent.mm.plugin.finder.live.widget.hw) ((oh5.n) gVarA).getValue()).f112015d);
        ViewGroup viewGroup2 = this.f3734d;
        List listI2 = ph5.c0.i(viewGroup2.getContext().getString(R.string.nkk), viewGroup2.getContext().getString(R.string.nkl));
        tabLayout.setTabRippleColor(ColorStateList.valueOf(0));
        tabLayout.setVisibility(0);
        viewPager.clearOnPageChangeListeners();
        viewPager.addOnPageChangeListener(new ht(this));
        Context context3 = viewGroup2.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        viewPager.setAdapter(new vl0(context3, listI, listI2));
        tabLayout.t(viewGroup2.getContext().getColor(R.color.FG_1), viewGroup2.getContext().getColor(R.color.ai5));
        tabLayout.a(new ms(this));
        tabLayout.setupWithViewPager(viewPager);
        if (!v0() && (layoutParams = imageView.getLayoutParams()) != null) {
            com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
            System.nanoTime();
            boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            int i26 = pgVarA.f196354a;
            if (!z16 && i26 > (i16 = pgVarA.f196355b)) {
                i26 = i16;
            }
            layoutParams.height = (int) ((i26 * CdnLogic.kAppTypeTingImage) / 390.0f);
        }
        this.f106162v1 = new LinkedHashMap();
    }

    public static final void s1(bu buVar, boolean z16) {
        FinderContact finderContact;
        FinderContact finderContact2;
        StringBuilder sb6 = new StringBuilder("kickMember:");
        th1 th1Var = buVar.f106167y0;
        String username = null;
        sb6.append((th1Var == null || (finderContact2 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact2.getUsername());
        com.tencent.mm.sdk.platformtools.m2.j(buVar.f106153r, sb6.toString(), null);
        qb2.dd ddVarV0 = buVar.V0();
        if (ddVarV0 != null) {
            th1 th1Var2 = buVar.f106167y0;
            if (th1Var2 != null && (finderContact = (FinderContact) th1Var2.getCustom(0)) != null) {
                username = finderContact.getUsername();
            }
            ((qb2.e4) ddVarV0).v(username, z16, 2, new ws(buVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object t1(com.tencent.mm.plugin.finder.live.plugin.bu r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.bu.t1(com.tencent.mm.plugin.finder.live.plugin.bu, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void u1(bu buVar, int i16) throws JSONException {
        if (buVar.f106147l1 == null) {
            buVar.f106147l1 = new com.tencent.mm.ui.widget.dialog.i1(buVar.R0().getContext(), 1, false);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = buVar.f106147l1;
        if (i1Var != null) {
            i1Var.s(true);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = buVar.f106147l1;
        if (i1Var2 != null) {
            i1Var2.f198461i = new xt(buVar, i16);
        }
        if (i1Var2 != null) {
            i1Var2.f198469q = buVar.f106154r1;
        }
        if (i1Var2 != null) {
            i1Var2.p(new yt(buVar));
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var3 = buVar.f106147l1;
        if (i1Var3 != null) {
            i1Var3.u();
        }
        if (i16 == 3) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ad(yc2.m4.f434145t, "", 0);
        }
    }

    public static final void v1(bu buVar, String str) {
        buVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("PARAM_MEMBERS_PROFILE_USERNAME", str);
        bundle.putBoolean("PARAM_MEMBERS_PROFILE_NEED_NOTIFY_CLOSE", false);
        bundle.putInt("PARAM_MEMBERS_PROFILE_SOURCE_TYPE", 1);
        aj0.b bVar = aj0.b.f3794p1;
        aj0.c cVar = buVar.f106151q;
        cVar.statusChange(bVar, bundle);
        buVar.x1();
        if (cVar.getLiveRole() == 1) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ad(yc2.i3.f433987f);
        }
    }

    public final void A1(int i16) {
        od2.f6 f6Var = this.W;
        if (i16 == 0) {
            ld2.u.n(this, null, null, new qt(this, null), 3, null);
            View view = this.Z;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onPageSelect", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onPageSelect", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = f6Var.G;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onPageSelect", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onPageSelect", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        if (i16 != 1) {
            return;
        }
        View view3 = f6Var.G;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onPageSelect", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onPageSelect", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.E.setImageResource(R.drawable.d5h);
        View view4 = this.Z;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onPageSelect", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onPageSelect", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.M2, "", 0L, null, null, null, null, null, 252, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void B(Bundle bundle, Object obj, long j16) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", this.f106155s)) {
            rt rtVar = new rt(this, bundle, obj, j16);
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.i(rtVar, j16);
        }
    }

    @Override // aj0.a
    public boolean B0() {
        if (u0() != 0) {
            return false;
        }
        x1();
        if (this.f106151q.getLiveRole() != 1) {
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

    /* JADX WARN: Removed duplicated region for block: B:134:0x038b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B1(java.lang.Long r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1017
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.bu.B1(java.lang.Long):void");
    }

    public final void C1(m21 m21Var) throws Resources.NotFoundException {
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
        sb7.append(y1());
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
        com.tencent.mm.sdk.platformtools.m2.j(this.f106153r, sb7.toString(), null);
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
        if (y1() || zA3) {
            if (string3 != null) {
                if (!(string3.length() > 0)) {
                    string3 = null;
                }
                if (string3 != null) {
                    sb6.append(string3);
                }
            }
            boolean zY1 = y1();
            ViewGroup viewGroup = this.f3734d;
            if (zY1 && string2 != null) {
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
            String str2 = (wk5.n0.K(str) ^ true) && (!kotlin.jvm.internal.o.b(str, "0") || y1()) ? str : null;
            if (str2 != null) {
                if (sb6.length() > 0) {
                    sb6.append(" \u00b7 ");
                }
                sb6.append(viewGroup.getContext().getString(R.string.ek4, str2));
            }
        }
        this.H.setText(sb6.toString());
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
            this.W.w();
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
        od2.f6 f6Var = this.W;
        f6Var.w();
        this.G.setOnClickListener(null);
        this.Q.setOnClickListener(null);
        this.K.setOnClickListener(null);
        this.R.setOnClickListener(null);
        this.N.setOnVisibilityListener(null);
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
        if (!ah0.v.y(i17, 16) || !((zd2.x0) P0(zd2.x0.class)).N3() || !((ae2.j) P0(ae2.j.class)).f2644g) {
            K0(8);
            return;
        }
        if (u0() != 0) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.q3 q3Var = yc2.q3.L2;
            lf0.g gVar = new lf0.g();
            gVar.h("type", "2");
            yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
            K0(0);
            ac2.l.f2427a.b(ac2.a.f2357d);
            boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_MEMBER_SKIP_LOADING") : false;
            LiveBottomSheetPanel liveBottomSheetPanel = this.N;
            od2.f6 f6Var = this.W;
            if (z16) {
                liveBottomSheetPanel.post(new tt(this));
                f6Var.x();
                w1();
                A1(this.F.getSelectedTabPosition());
                return;
            }
            this.P.setVisibility(0);
            this.I.setVisibility(8);
            View view = this.L;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "showMembersListLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "showMembersListLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.Y.setVisibility(8);
            this.M.setVisibility(8);
            f6Var.x();
            liveBottomSheetPanel.post(new ut(this));
            int i18 = y1() ? 1 : 2;
            qb2.dd ddVarV0 = V0();
            if (ddVarV0 != null) {
                ((qb2.e4) ddVarV0).A(i18, new wt(this));
            }
            if (md2.k4.f304092a.W1(S0()) && ((zd2.v0) P0(zd2.v0.class)).f444217s3) {
                ld2.u.n(this, null, null, new st(this, null), 3, null);
            } else {
                f6Var.Q = null;
                f6Var.y();
                f6Var.notifyDataSetChanged();
            }
            if (qh0.g.f336979a.f()) {
                w1();
            }
        }
    }

    public final void w1() {
        if (((zd2.x0) P0(zd2.x0.class)).N3()) {
            ld2.u.n(this, null, null, new ts(this, null), 3, null);
        }
    }

    public final void x1() {
        LiveBottomSheetPanel.b(this.N, null, 1, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.L2;
        lf0.g gVar = new lf0.g();
        gVar.h("type", "1");
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        this.G.setOnClickListener(new at(this));
        this.Q.setOnClickListener(new bt(this));
        this.K.setOnClickListener(new ct(this));
        this.R.setOnClickListener(new dt(this));
        this.N.setOnVisibilityListener(new et(this));
        this.W.D = new ft(this);
        com.tencent.mm.plugin.finder.live.widget.hw hwVar = (com.tencent.mm.plugin.finder.live.widget.hw) ((oh5.n) this.X).getValue();
        gt gtVar = new gt(this);
        hwVar.getClass();
        hwVar.f112014c.f113393g = gtVar;
        AppBarLayout appBarLayout = this.f106156s1;
        if (appBarLayout != null) {
            ls lsVar = new ls(this);
            lsVar.a(appBarLayout, 0);
            appBarLayout.a(lsVar);
        }
    }

    public final boolean y1() {
        return md2.k4.f304092a.A1() || ((zd2.v0) P0(zd2.v0.class)).Q;
    }

    public final void z1(m21 m21Var, boolean z16) throws JSONException, Resources.NotFoundException {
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
            this.f106165x0.setVisibility(8);
        } else if (!md2.k4.f304092a.A1()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f106153r, "loadAdBg url:" + str3, null);
            int width = this.N.getWidth();
            ImageView imageView = this.f106149p0;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = (int) (width * 0.5625f);
            imageView.requestLayout();
            imageView.post(new kt(this, str3));
        }
        if (z17 && z16) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f106153r, "onGetLiveOnlineMemberSuccess autoRefresh but onlineMembers Is Empty!", null);
            return;
        }
        float dimension = this.Y.getContext().getResources().getDimension(R.dimen.c9);
        this.Y.c(dimension, dimension, 0.0f, 0.0f);
        ((LinkedHashMap) this.f106162v1).clear();
        if (z17) {
            View view = this.L;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onGetLiveOnlineMemberSuccess", "(Lcom/tencent/mm/protocal/protobuf/FinderGetLiveOnlineMemberResp;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onGetLiveOnlineMemberSuccess", "(Lcom/tencent/mm/protocal/protobuf/FinderGetLiveOnlineMemberResp;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.P.setVisibility(8);
            this.Y.setVisibility(0);
            this.M.setVisibility(8);
            this.I.setVisibility(8);
            if (!y1()) {
                this.K.setVisibility(8);
                TextView textView = this.f106146J;
                textView.setText(textView.getContext().getText(R.string.nkh));
            }
            C1(m21Var);
            B1(lValueOf);
            objArr = null;
        } else {
            View view2 = this.L;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onGetLiveOnlineMemberSuccess", "(Lcom/tencent/mm/protocal/protobuf/FinderGetLiveOnlineMemberResp;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveKTVMemberListPlugin", "onGetLiveOnlineMemberSuccess", "(Lcom/tencent/mm/protocal/protobuf/FinderGetLiveOnlineMemberResp;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.P.setVisibility(8);
            this.Y.setVisibility(0);
            this.M.setVisibility(0);
            this.I.setVisibility(8);
            C1(m21Var);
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
                        ah0.v.c0(list3, us.f108591d);
                    } else {
                        i17 = i27;
                    }
                    it6 = it;
                    str4 = str2;
                    i27 = i17;
                }
                str = str4;
                i16 = i27;
                ah0.v.a0(arrayList5, vs.f108768d);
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
            this.f106152q1 = arrayList5;
            B1(lValueOf);
            for (dz1 dz1Var6 : ((zd2.v0) P0(zd2.v0.class)).f444121a5) {
                ah0.v.c0(((zd2.v0) P0(zd2.v0.class)).Z4, new nt(dz1Var6));
                ((zd2.v0) P0(zd2.v0.class)).Z4.add(dz1Var6);
            }
            ((rd5.t0) rd5.t0.f344539d).p(new ot(this));
            boolean z18 = y1() ? ((zd2.v0) P0(zd2.v0.class)).f444145f3 : ((zd2.v0) P0(zd2.v0.class)).f444151g3;
            this.W.K = ((zd2.v0) P0(zd2.v0.class)).f444178l4;
            this.W.L = ((zd2.v0) P0(zd2.v0.class)).f444183m4;
            od2.f6 f6Var = this.W;
            ArrayList arrayList6 = this.f106152q1;
            th1 th1Var3 = ((zd2.b5) P0(zd2.b5.class)).f443608g;
            long j16 = m21Var != null ? m21Var.getLong(12) : 0L;
            String str5 = (m21Var == null || (string = m21Var.getString(15)) == null) ? str : string;
            objArr = null;
            f6Var.I(arrayList6, arrayList, th1Var3, arrayList2, i26, i16, j16, str5, z18);
            od2.f6 f6Var2 = this.W;
            boolean z19 = ((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) P0(zd2.z0.class)).f444372s).getValue()).f444036i;
            f6Var2.getClass();
            this.W.notifyDataSetChanged();
            this.M.getViewTreeObserver().addOnGlobalLayoutListener(new pt(this));
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f106153r, "onGetLiveOnlineByRoomSuccess onlineCnt:" + arrayList.size() + " offlineCnt:" + arrayList2.size() + ",amount count:" + md2.k4.f304092a.I0(((zd2.x0) P0(zd2.x0.class)).f444317q), objArr);
    }
}
