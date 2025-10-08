package uk2;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveFixClickIssueRecyclerView;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingPanel;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import md2.k4;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.j9;
import pp2.qa;
import qb2.dd;
import qb2.e4;
import qb2.ge;
import sf2.j5;
import wk2.d4;
import wk2.g4;
import wk2.h4;
import wk2.u5;
import wq4.ao1;
import wq4.gu2;
import wq4.in2;
import wq4.kn2;
import wq4.la0;
import wq4.ym2;
import x52.nl;
import yc2.i4;
import yc2.u3;
import zd2.c6;
import zk2.b5;

/* loaded from: classes3.dex */
public final class h1 implements View.OnClickListener {
    public RecyclerView A;
    public View B;
    public View C;
    public View D;
    public View E;
    public View F;
    public final oh5.g G;
    public zk2.r2 H;
    public o2 I;

    /* renamed from: J */
    public s1 f373695J;
    public final oh5.g K;
    public boolean L;
    public final vk2.l1 M;
    public final vk2.a N;
    public final vk2.l1 P;
    public v1 Q;
    public int R;
    public boolean S;
    public final Set T;
    public i1 U;
    public final oh5.g V;
    public boolean W;
    public final di5.p X;
    public androidx.recyclerview.widget.s2 Y;
    public final HashMap Z;

    /* renamed from: d */
    public final ViewGroup f373696d;

    /* renamed from: e */
    public final aj0.c f373697e;

    /* renamed from: f */
    public final tb2.e f373698f;

    /* renamed from: g */
    public final dd f373699g;

    /* renamed from: h */
    public final com.tencent.mm.plugin.finder.live.plugin.i f373700h;

    /* renamed from: i */
    public u5 f373701i;

    /* renamed from: m */
    public wk2.i0 f373702m;

    /* renamed from: n */
    public wk2.m0 f373703n;

    /* renamed from: o */
    public d4 f373704o;

    /* renamed from: p */
    public h4 f373705p;

    /* renamed from: p0 */
    public final List f373706p0;

    /* renamed from: q */
    public View f373707q;

    /* renamed from: r */
    public FinderLiveShoppingPanel f373708r;

    /* renamed from: s */
    public FinderLiveFixClickIssueRecyclerView f373709s;

    /* renamed from: t */
    public final oh5.g f373710t;

    /* renamed from: u */
    public final oh5.g f373711u;

    /* renamed from: v */
    public ViewGroup f373712v;

    /* renamed from: w */
    public ViewGroup f373713w;

    /* renamed from: x */
    public TextView f373714x;

    /* renamed from: y */
    public View f373715y;

    /* renamed from: z */
    public RecyclerView f373716z;

    /* JADX WARN: Removed duplicated region for block: B:159:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public h1(android.view.ViewGroup r9, aj0.c r10, tb2.e r11, qb2.dd r12, com.tencent.mm.plugin.finder.live.plugin.i r13) {
        /*
            Method dump skipped, instructions count: 1223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.h1.<init>(android.view.ViewGroup, aj0.c, tb2.e, qb2.dd, com.tencent.mm.plugin.finder.live.plugin.i):void");
    }

    public static /* synthetic */ void O(h1 h1Var, Bundle bundle, int i16, boolean z16, boolean z17, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        if ((i17 & 4) != 0) {
            z16 = false;
        }
        if ((i17 & 8) != 0) {
            z17 = false;
        }
        h1Var.N(bundle, i16, z16, z17);
    }

    public static final void a(h1 h1Var, View view, boolean z16) {
        h1Var.getClass();
        if (z16) {
            view.animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationX(h1Var.p().getWidth()).setListener(new j(view, h1Var)).start();
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ArrayList) h1Var.f373706p0).remove(view);
    }

    public static final int[] b(h1 h1Var) {
        return (int[]) ((oh5.n) h1Var.V).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(uk2.h1 r6, j11.w0 r7) {
        /*
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r6.f373700h
            if (r0 == 0) goto Lc
            boolean r1 = r0.v0()
            r2 = 1
            if (r1 != r2) goto Lc
            goto Ld
        Lc:
            r2 = 0
        Ld:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "openFullScreenMiniprogram isLandscape:"
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r3 = 0
            java.lang.String r4 = "Finder.LiveShoppingListPlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r3)
            if (r2 == 0) goto L37
            md2.k4 r1 = md2.k4.f304092a
            boolean r1 = r1.B1()
            if (r1 != 0) goto L37
            if (r0 == 0) goto L3a
            java.lang.String r1 = "PORTRAIT_ACTION_FULL_SCREEN_MINIPRO"
            r3 = 0
            r4 = 4
            r5 = 0
            r2 = r7
            com.tencent.mm.plugin.finder.live.plugin.i.q1(r0, r1, r2, r3, r4, r5)
            goto L3a
        L37:
            r6.D(r7)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.h1.c(uk2.h1, j11.w0):void");
    }

    public final void A(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "refresh shop page,view visibility:" + this.f373696d.getVisibility(), null);
        int i16 = v() ? 0 : 3;
        if (!(bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_SHOPPING_REFRESH_WHEN_OPEN", false) : false) || h().isShowing) {
            O(this, bundle, i16, true, false, 8, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "onLiveShoppingRefresh, try to refresh when shopping list is not opened", null);
        }
    }

    public final void B(Bundle bundle) throws JSONException {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f373700h;
        if (iVar != null) {
            iVar.K0(8);
        }
        if (v()) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Zb((yc2.p0) mVarC, u3.f434619q, null, null, null, null, null, 0, 0L, null, null, null, null, false, null, 16376, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x029e  */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(android.os.Bundle r48) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 689
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.h1.C(android.os.Bundle):void");
    }

    public final void D(j11.w0 w0Var) {
        g2 g2Var;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarX0;
        qb2.d4 d4Var = qb2.d4.f334257a;
        Context context = this.f373696d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        tb2.e eVar = this.f373698f;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f373700h;
        if (iVar == null || (k0VarX0 = iVar.X0()) == null) {
            g2Var = null;
        } else {
            String appId = w0Var.f275952b;
            kotlin.jvm.internal.o.f(appId, "appId");
            g2Var = new g2(k0VarX0, appId);
        }
        d4Var.m(context, eVar, w0Var, true, g2Var);
    }

    public final void E(j11.w0 w0Var) {
        qb2.d4 d4Var = qb2.d4.f334257a;
        Context context = this.f373696d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f373700h;
        d4Var.o(context, this.f373698f, w0Var, iVar != null ? iVar.X0() : null);
    }

    public final void F() {
        Context context = this.f373696d.getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveShoppingListPlugin", "refreshCouponList, context is not MMActivity", null);
            return;
        }
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f373700h;
        if (iVar != null) {
            ld2.u.n(iVar, null, null, new o0(mMActivity, this, null), 3, null);
        }
    }

    public final void G(vk2.l1 adapter) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        adapter.f383837x = this.X;
        adapter.f383838y = new q0(this);
        adapter.f383839z = new r0(this, adapter);
        adapter.A = new s0(this);
        adapter.B = new m(this);
    }

    public final void H(boolean z16) {
        String string;
        if (o().getVisibility() != 0 || z16) {
            if (j().getVisibility() != 0 || z16) {
                View viewFindViewById = k().A().findViewById(R.id.flt);
                TextView textView = (TextView) viewFindViewById;
                kotlin.jvm.internal.o.d(textView);
                textView.setTextSize(1, (js4.e.g() * 12.0f) / 400);
                kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
                TextView textView2 = (TextView) viewFindViewById;
                if (v()) {
                    View viewQ = k().q();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewQ, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "setMainListTopButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewQ.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewQ, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "setMainListTopButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    string = "";
                } else {
                    h12.f fVar = h12.f.f257991a;
                    View viewFindViewById2 = k().q().findViewById(R.id.fls);
                    kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                    fVar.j(viewFindViewById2, 20.0f, 20.0f);
                    View viewFindViewById3 = k().q().findViewById(R.id.flt);
                    kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
                    fVar.g((TextView) viewFindViewById3, 12.0f);
                    View viewQ2 = k().q();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewQ2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "setMainListTopButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewQ2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewQ2, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "setMainListTopButton", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    string = this.f373696d.getContext().getString(R.string.eec);
                }
                textView2.setText(string);
            }
        }
    }

    public final void I() {
        LinkedList linkedList = ((c6) this.f373698f.a(c6.class)).f443656q;
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        s(false, false);
        h4 h4Var = this.f373705p;
        if (h4Var != null) {
            h4Var.a(false, v(), false);
        }
        l().setVisibility(8);
        View viewA = k().A();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showCanUseCouponProductList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showCanUseCouponProductList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        p().setVisibility(0);
        n().setVisibility(8);
        H(false);
        e(Boolean.TRUE);
        h().post(new w0(this));
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f373700h;
        if (iVar != null) {
            iVar.K0(0);
        }
    }

    public final void J(boolean z16) {
        RecyclerView recyclerView = this.f373716z;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("couponList");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showCouponList", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showCouponList", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
        RecyclerView recyclerView2 = this.f373716z;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("couponList");
            throw null;
        }
        recyclerView2.setVisibility(0);
        P();
        boolean z17 = !z16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "showSecondaryPage " + z17, null);
        o().setVisibility(0);
        if (z17) {
            o().setTranslationX(0.0f);
        } else {
            o().setTranslationX(p().getWidth());
            o().animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationX(0.0f).setListener(null).start();
        }
        if (w()) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).lb(1, 3, 0);
        }
    }

    public final void K() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "showEmptyShoppingPanel", null);
        l().setVisibility(8);
        n().setVisibility(8);
        h4 h4Var = this.f373705p;
        if (h4Var != null) {
            h4Var.a(false, v(), false);
        }
        View viewA = k().A();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showEmptyShoppingPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showEmptyShoppingPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        p().setVisibility(8);
        View view = this.F;
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showEmptyShoppingPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showEmptyShoppingPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        h().post(new w0(this));
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f373700h;
        if (iVar != null) {
            iVar.K0(0);
        }
    }

    public final void L(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "showEmptyContent", null);
        View viewT = k().t();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewT, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showGoodsEmptyContent", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewT.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewT, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showGoodsEmptyContent", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        try {
            if (this.f373705p == null) {
                i3 i3Var = i3.f373753a;
                ViewGroup root = this.f373696d;
                kotlin.jvm.internal.o.g(root, "root");
                View viewInflate = ((ViewStub) root.findViewById(R.id.flj)).inflate();
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                this.f373705p = new h4(viewInflate, this);
            }
        } catch (Exception e16) {
            j42.c.a(e16, "Finder.LiveShoppingListPlugin-initEmptyHolder");
        }
        h4 h4Var = this.f373705p;
        if (h4Var != null) {
            h4Var.a(true, v(), z16);
        }
        l().setVisibility(8);
        View viewA = k().A();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewA, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showGoodsEmptyContent", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "showGoodsEmptyContent", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        H(false);
        n().setVisibility(8);
        h4 h4Var2 = this.f373705p;
        if (h4Var2 == null || h4Var2.f392904c.getVisibility() != 0) {
            return;
        }
        h4Var2.f392903b.h().getViewTreeObserver().addOnGlobalLayoutListener(new g4(h4Var2));
    }

    /* JADX WARN: Removed duplicated region for block: B:403:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x0a7f  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x0a84  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x0b9d  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x0ba2  */
    /* JADX WARN: Removed duplicated region for block: B:705:0x0bc7  */
    /* JADX WARN: Removed duplicated region for block: B:706:0x0bcb  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x0bcf  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x0c50  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M(bh0.a r33, android.os.Bundle r34) {
        /*
            Method dump skipped, instructions count: 3166
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.h1.M(bh0.a, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N(android.os.Bundle r20, int r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.h1.N(android.os.Bundle, int, boolean, boolean):void");
    }

    public final void P() {
        List listQ0;
        kn2 kn2Var;
        LinkedList<ym2> list;
        tb2.e eVar = this.f373698f;
        List listB3 = ((c6) eVar.a(c6.class)).B3();
        List instantDiscountList = ((c6) eVar.a(c6.class)).f443658r;
        ao1 ao1Var = ((c6) eVar.a(c6.class)).N;
        if (ao1Var == null || (kn2Var = (kn2) ao1Var.getCustom(34)) == null || (list = kn2Var.getList(0)) == null) {
            listQ0 = ph5.p0.f327427d;
        } else {
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (ym2 ym2Var : list) {
                kotlin.jvm.internal.o.d(ym2Var);
                arrayList.add(new qd2.k0(ym2Var));
            }
            listQ0 = ph5.n0.Q0(arrayList);
        }
        vk2.a aVar = this.N;
        aVar.getClass();
        kotlin.jvm.internal.o.g(instantDiscountList, "instantDiscountList");
        ArrayList arrayList2 = (ArrayList) aVar.f383705f;
        arrayList2.clear();
        arrayList2.addAll(listB3);
        aVar.f383706g = instantDiscountList;
        aVar.f383707h = listQ0;
        LinkedList linkedList = aVar.f383708i;
        linkedList.clear();
        linkedList.addAll(aVar.v());
        aVar.notifyDataSetChanged();
    }

    public final void Q() {
        Object next;
        tb2.e eVar = this.f373698f;
        j5 j5Var = ((c6) eVar.a(c6.class)).f443668w;
        if (j5Var instanceof qd2.k0) {
            aj0.b bVar = aj0.b.G2;
            Bundle bundle = new Bundle();
            Iterator it = ((c6) eVar.a(c6.class)).B3().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                j5 j5Var2 = (j5) next;
                if ((j5Var2 instanceof qd2.k0) && kotlin.jvm.internal.o.b(((qd2.k0) j5Var2).f335600x, ((qd2.k0) j5Var).f335600x)) {
                    break;
                }
            }
            j5 j5Var3 = (j5) next;
            if (j5Var3 != null) {
                bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", ((qd2.k0) j5Var3).f335598v.toByteArray());
            }
            this.f373697e.statusChange(bVar, bundle);
        }
    }

    public final void d() throws JSONException {
        String string;
        String string2;
        gu2 gu2Var;
        gu2 gu2Var2;
        gu2 gu2Var3;
        gu2 gu2Var4;
        StringBuilder sb6 = new StringBuilder("add product appId:");
        tb2.e eVar = this.f373698f;
        ao1 ao1Var = ((c6) eVar.a(c6.class)).f443651n;
        sb6.append((ao1Var == null || (gu2Var4 = (gu2) ao1Var.getCustom(2)) == null) ? null : gu2Var4.getString(0));
        sb6.append(",path:");
        ao1 ao1Var2 = ((c6) eVar.a(c6.class)).f443651n;
        sb6.append((ao1Var2 == null || (gu2Var3 = (gu2) ao1Var2.getCustom(2)) == null) ? null : gu2Var3.getString(1));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", sb6.toString(), null);
        e eVar2 = new e(this);
        String string3 = x8.r0().toString();
        j11.w0 w0Var = new j11.w0();
        ao1 ao1Var3 = ((c6) eVar.a(c6.class)).f443651n;
        if (ao1Var3 == null || (gu2Var2 = (gu2) ao1Var3.getCustom(2)) == null || (string = gu2Var2.getString(0)) == null) {
            string = "";
        }
        w0Var.f275952b = string;
        b2 b2Var = b2.f373613a;
        ao1 ao1Var4 = ((c6) eVar.a(c6.class)).f443651n;
        if (ao1Var4 == null || (gu2Var = (gu2) ao1Var4.getCustom(2)) == null || (string2 = gu2Var.getString(1)) == null) {
            string2 = "";
        }
        w0Var.f275960f = b2Var.a(string2, ((zd2.x0) eVar.a(zd2.x0.class)).f444313m);
        w0Var.f275965i = new ge();
        w0Var.f275967k = 1176;
        String str = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0) == 0 ? "pre_live_add" : "post_live_add";
        w0Var.f275968l = str + ':' + ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0) + ':' + ((zd2.v0) eVar.a(zd2.v0.class)).f444185n + "::" + ((zd2.v0) eVar.a(zd2.v0.class)).f444144f2 + ':' + string3 + ':' + ((zd2.v0) eVar.a(zd2.v0.class)).E3 + ':' + ((zd2.v0) eVar.a(zd2.v0.class)).T2;
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h4 h4Var = yc2.h0.f433913i;
        String sceneNote = w0Var.f275968l;
        kotlin.jvm.internal.o.f(sceneNote, "sceneNote");
        h4Var.getClass();
        h4Var.f433959n = sceneNote;
        ux1.i iVar = ux1.o.f376758a;
        kotlin.jvm.internal.o.g(string3, "<set-?>");
        ux1.o.f376774q = string3;
        j9 j9Var = (j9) bv4.n0.c(j9.class);
        String appId = w0Var.f275952b;
        kotlin.jvm.internal.o.f(appId, "appId");
        ((fk2.f3) j9Var).Xe(3L, appId, string3, 1176L, String.valueOf(((zd2.v0) eVar.a(zd2.v0.class)).f444144f2), str, ((zd2.v0) eVar.a(zd2.v0.class)).E3);
        eVar2.invoke(Boolean.FALSE, w0Var);
        aj0.c statusMonitor = this.f373697e;
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        if (statusMonitor.getLiveRole() != 1) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        yc2.p2[] p2VarArr = yc2.p2.f434243d;
        jSONObject.put("type", 2);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        jSONObject.put("sessionid", h4Var.f433959n);
        jSONObject.put("shopwindowid", "");
        if (((zd2.v0) eVar.a(zd2.v0.class)).P4()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 6L, jSONObject.toString(), null, 4, null);
            return;
        }
        if (((zd2.v0) eVar.a(zd2.v0.class)).W4()) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            h4Var.Y = true;
            jSONObject.put("appid", ((c6) eVar.a(c6.class)).A);
            long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
            if (j16 < 0) {
                jSONObject.put("liveid", "");
            } else {
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                jSONObject.put("liveid", fx1.b.s(j16));
            }
            jSONObject.put("clickid", ux1.o.f376774q);
            ux1.o.f376774q = "";
            j5 j5Var = ((c6) eVar.a(c6.class)).f443668w;
            jSONObject.put("productid", j5Var != null ? Long.valueOf(j5Var.getItemId()) : "");
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.L6((qa) mVarC2, i4.f434010o, jSONObject.toString(), null, 4, null);
        }
    }

    public final void e(Boolean bool) {
        Context context = this.f373696d.getContext();
        tb2.e eVar = this.f373698f;
        String string = context.getString(R.string.dkg, ((c6) eVar.a(c6.class)).V);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        TextView textView = this.f373714x;
        if (textView == null) {
            kotlin.jvm.internal.o.o("goodsOfCouponTitleTxt");
            throw null;
        }
        textView.setText(string);
        vk2.l1 l1Var = this.P;
        LinkedList productList = ((c6) eVar.a(c6.class)).f443656q;
        l1Var.getClass();
        kotlin.jvm.internal.o.g(productList, "productList");
        LinkedList linkedList = l1Var.f383828o;
        linkedList.clear();
        linkedList.addAll(productList);
        l1Var.notifyDataSetChanged();
        RecyclerView recyclerView = this.A;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("goodListOfCoupon");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "animateShowGoodListOfCoupon", "(Ljava/lang/Boolean;)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "animateShowGoodListOfCoupon", "(Ljava/lang/Boolean;)V", "Undefined", "scrollToPosition", "(I)V");
        RecyclerView recyclerView2 = this.A;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("goodListOfCoupon");
            throw null;
        }
        recyclerView2.setVisibility(0);
        boolean zB = kotlin.jvm.internal.o.b(bool, Boolean.TRUE);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "showSecondaryPage " + zB, null);
        j().setVisibility(0);
        if (zB) {
            j().setTranslationX(0.0f);
        } else {
            j().setTranslationX(p().getWidth());
            j().animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationX(0.0f).setListener(null).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            r11 = this;
            android.view.View r8 = r11.D
            if (r8 != 0) goto L6
            goto L7d
        L6:
            md2.k4 r0 = md2.k4.f304092a
            boolean r0 = r0.A1()
            r9 = 0
            if (r0 == 0) goto L39
            tb2.e r0 = r11.f373698f
            java.lang.Class<zd2.c6> r1 = zd2.c6.class
            androidx.lifecycle.c1 r2 = r0.a(r1)
            zd2.c6 r2 = (zd2.c6) r2
            long r2 = r2.F
            int r2 = (int) r2
            r3 = 1
            boolean r2 = ah0.v.y(r2, r3)
            if (r2 != 0) goto L37
            androidx.lifecycle.c1 r0 = r0.a(r1)
            zd2.c6 r0 = (zd2.c6) r0
            wq4.wx0 r0 = r0.Z
            if (r0 == 0) goto L34
            int r0 = r0.getInteger(r9)
            if (r0 != r3) goto L34
            goto L35
        L34:
            r3 = r9
        L35:
            if (r3 == 0) goto L39
        L37:
            r0 = r9
            goto L3b
        L39:
            r0 = 8
        L3b:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r10.add(r0)
            java.util.Collections.reverse(r10)
            java.lang.Object[] r1 = r10.toArray()
            java.lang.String r2 = "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal"
            java.lang.String r3 = "checkOptionVisibility"
            java.lang.String r4 = "()V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setVisibility"
            java.lang.String r7 = "(I)V"
            r0 = r8
            ie0.a.d(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r0 = r10.get(r9)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r8.setVisibility(r0)
            java.lang.String r1 = "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal"
            java.lang.String r2 = "checkOptionVisibility"
            java.lang.String r3 = "()V"
            java.lang.String r4 = "android/view/View_EXEC_"
            java.lang.String r5 = "setVisibility"
            java.lang.String r6 = "(I)V"
            r0 = r8
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.h1.f():void");
    }

    public final void g() {
        tb2.e eVar = this.f373698f;
        if (!ah0.v.y(((zd2.v0) eVar.a(zd2.v0.class)).f444195p, 16) && ((zd2.v0) eVar.a(zd2.v0.class)).W4() && ah0.v.y((int) ((zd2.v0) eVar.a(zd2.v0.class)).f444208r, 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "checkShoppingAvailableAnchorStatus backEndAnchorStatusFlag:" + ((zd2.v0) eVar.a(zd2.v0.class)).f444208r, null);
            int i16 = ((zd2.v0) eVar.a(zd2.v0.class)).f444195p | 16;
            dd ddVar = this.f373699g;
            if (ddVar != null) {
                dd.a(ddVar, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, i16, 16L, 2, null, 32, null);
            }
        }
    }

    public final FinderLiveShoppingPanel h() {
        FinderLiveShoppingPanel finderLiveShoppingPanel = this.f373708r;
        if (finderLiveShoppingPanel != null) {
            return finderLiveShoppingPanel;
        }
        kotlin.jvm.internal.o.o("contentGroup");
        throw null;
    }

    public final ViewGroup i() {
        Object value = ((oh5.n) this.G).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup j() {
        ViewGroup viewGroup = this.f373713w;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("goodListOfCouponContainer");
        throw null;
    }

    public final u5 k() {
        u5 u5Var = this.f373701i;
        if (u5Var != null) {
            return u5Var;
        }
        kotlin.jvm.internal.o.o("headerHolder");
        throw null;
    }

    public final ProgressBar l() {
        Object value = ((oh5.n) this.f373710t).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ProgressBar) value;
    }

    public final d4 m() {
        d4 d4Var = this.f373704o;
        if (d4Var != null) {
            return d4Var;
        }
        kotlin.jvm.internal.o.o("productLabelsHolder");
        throw null;
    }

    public final TextView n() {
        Object value = ((oh5.n) this.f373711u).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final ViewGroup o() {
        ViewGroup viewGroup = this.f373712v;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("secondaryPageContainer");
        throw null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.g2y) {
            t();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.flu) {
            O(this, null, v() ? 0 : 4, true, false, 8, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.flq) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "[onClickOptionView]", null);
            t();
            int iN = (int) (nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * (nl.f420402a.n() / 100.0f));
            Context context = this.f373696d.getContext();
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity != null) {
                b5 b5Var = new b5(mMActivity, this.f373698f, iN);
                b5Var.F = new i0(this);
                b5Var.f111735g.f(iN);
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.rqm) {
            r(true);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.s47) {
            s(true, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final FinderLiveFixClickIssueRecyclerView p() {
        FinderLiveFixClickIssueRecyclerView finderLiveFixClickIssueRecyclerView = this.f373709s;
        if (finderLiveFixClickIssueRecyclerView != null) {
            return finderLiveFixClickIssueRecyclerView;
        }
        kotlin.jvm.internal.o.o("shoppingList");
        throw null;
    }

    public final void q() {
        this.H = null;
        i().removeAllViews();
        i().setVisibility(8);
    }

    public final void r(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "hideSecondaryPage " + z16, null);
        if (z16) {
            j().animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationX(p().getWidth()).setListener(new p(this)).start();
        } else {
            j().setVisibility(8);
        }
    }

    public final void s(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "hideSecondaryPage " + z16 + ",visibility:" + o().getVisibility(), null);
        if (z16) {
            if (o().getVisibility() == 8) {
                return;
            }
            this.L = true;
            o().animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationX(p().getWidth()).setListener(new q(this)).start();
        } else if (!this.L) {
            o().setVisibility(8);
        }
        if (z17) {
            N(null, 0, true, false);
        }
    }

    public final void t() throws JSONException {
        StringBuilder sb6 = new StringBuilder("hideShoppingContent:");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", sb6.toString(), null);
        tb2.e eVar = this.f373698f;
        ((c6) eVar.a(c6.class)).f443656q.clear();
        ((c6) eVar.a(c6.class)).C = null;
        h().post(new s(this));
        u5 u5VarK = k();
        kotlinx.coroutines.q2 q2Var = u5VarK.I;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        zk2.m mVar = u5VarK.G;
        if (mVar != null) {
            mVar.dismiss();
        }
        zk2.m mVar2 = k().H;
        if (mVar2 != null) {
            mVar2.dismiss();
        }
        pa paVar = (pa) bv4.n0.c(pa.class);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f373700h;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = iVar != null ? iVar.R0() : null;
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = k0VarR0 instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) k0VarR0 : null;
        ((dz0.d2) paVar).yc(finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.getReportObj() : null, 18054, k4.m0(k4.f304092a, this.f373698f, 30, null, 0, 12, null));
        xk2.m.f424448d.clear();
        q();
        s1 s1Var = this.f373695J;
        if (s1Var != null) {
            s1Var.b(false);
        } else {
            kotlin.jvm.internal.o.o("searchProductPage");
            throw null;
        }
    }

    public final boolean u(boolean z16) {
        return v() && z16;
    }

    public final boolean v() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    public final boolean w() {
        return ((zd2.v0) this.f373698f.a(zd2.v0.class)).Q;
    }

    public final boolean x() {
        in2 in2Var = m().f392855g;
        return in2Var != null && in2Var.getInteger(4) == 1;
    }

    public final boolean y() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f373700h;
        return (iVar != null && iVar.u0() == 0) && h().getVisibility() == 0 && j().getVisibility() != 0 && o().getVisibility() != 0;
    }

    public final void z() {
        if (!v() || this.S) {
            return;
        }
        tb2.e eVar = this.f373698f;
        if (((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0) == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "has notify visitor shopping:" + this.S, null);
        int i16 = this.R + 1;
        this.R = i16;
        if (i16 >= 3) {
            this.R = 0;
            return;
        }
        int i17 = ((zd2.v0) eVar.a(zd2.v0.class)).f444195p;
        Pattern pattern = ah0.v.f3296a;
        int i18 = i17 | 16;
        dd ddVar = this.f373699g;
        if (ddVar != null) {
            ((e4) ddVar).k0(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, i18, 16L, 2, new h0(this));
        }
    }

    public final void F(bh0.a aVar) {
        int i16;
        HashMap map = this.Z;
        map.clear();
        Iterator it = aVar.b(n0.f373786d).iterator();
        j11.w0 w0VarT0 = null;
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            j5 j5Var = (j5) it.next();
            kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowShelfProductItem");
            qd2.m0 m0Var = (qd2.m0) j5Var;
            if (m0Var.G == 1) {
                la0 la0Var = m0Var.F;
                if (la0Var != null) {
                    w0VarT0 = k4.f304092a.T0(la0Var, 3);
                }
            } else {
                la0 la0Var2 = m0Var.F;
                if (la0Var2 != null) {
                    String string = la0Var2.getString(0);
                    if (string == null) {
                        string = "";
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "prehotMiniprogram promotingBundle:" + w0VarT0 + ",bundle size:" + map.size() + ",MAX_PREHOT_SIZE:3", null);
        if (w0VarT0 != null) {
            e2.d(e2.f373655a, this.f373698f, w0VarT0, false, 4, null);
        }
        for (Map.Entry entry : map.entrySet()) {
            int i17 = i16 + 1;
            if (i16 < 3) {
                e2.d(e2.f373655a, this.f373698f, (j11.w0) entry.getValue(), false, 4, null);
            }
            i16 = i17;
        }
        e2.f373655a.a(this.f373698f);
    }
}
