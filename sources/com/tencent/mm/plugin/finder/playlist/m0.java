package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import fk2.f3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import pp2.ia;
import wq4.al2;
import wq4.om2;
import wq4.ss0;

/* loaded from: classes2.dex */
public class m0 implements w65.d {
    public Button A;
    public Button B;
    public View C;
    public Context D;
    public z12.g E;

    /* renamed from: d, reason: collision with root package name */
    public final t1 f115441d;

    /* renamed from: e, reason: collision with root package name */
    public FinderPlayListDrawer f115442e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f115443f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f115444g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f115445h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f115446i;

    /* renamed from: m, reason: collision with root package name */
    public View f115447m;

    /* renamed from: n, reason: collision with root package name */
    public FinderCollapsibleTextView f115448n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f115449o;

    /* renamed from: p, reason: collision with root package name */
    public View f115450p;

    /* renamed from: q, reason: collision with root package name */
    public View f115451q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f115452r;

    /* renamed from: s, reason: collision with root package name */
    public FrameLayout f115453s;

    /* renamed from: t, reason: collision with root package name */
    public View f115454t;

    /* renamed from: u, reason: collision with root package name */
    public View f115455u;

    /* renamed from: v, reason: collision with root package name */
    public View f115456v;

    /* renamed from: w, reason: collision with root package name */
    public RefreshLoadMoreLayout f115457w;

    /* renamed from: x, reason: collision with root package name */
    public View f115458x;

    /* renamed from: y, reason: collision with root package name */
    public View f115459y;

    /* renamed from: z, reason: collision with root package name */
    public View f115460z;

    public m0(t1 presenter) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f115441d = presenter;
    }

    public static final om2 g(m0 m0Var) {
        FinderAuthInfo finderAuthInfo;
        FinderAuthInfo finderAuthInfo2;
        String authIconUrl;
        m0Var.getClass();
        b32.g gVar = b32.h.f11556a;
        t1 t1Var = m0Var.f115441d;
        b32.s1 s1VarB = gVar.b(t1Var.h().f115394f);
        int authIconType = 0;
        qi2.m mVar = t1Var.h().f115393e;
        if (mVar != null) {
            om2 om2Var = new om2();
            om2Var.set(0, Long.valueOf(mVar.m()));
            om2Var.set(1, mVar.k());
            om2Var.set(2, mVar.e());
            om2Var.set(3, mVar.c());
            om2Var.set(4, Integer.valueOf(mVar.f()));
            om2Var.set(6, Integer.valueOf(mVar.n()));
            om2Var.set(7, Integer.valueOf(mVar.i()));
            om2Var.set(8, mVar.o());
            om2Var.set(13, 345);
            return om2Var;
        }
        ss0 ss0Var = t1Var.h().f115392d;
        if (ss0Var == null) {
            return null;
        }
        om2 om2Var2 = new om2();
        om2Var2.set(0, Long.valueOf(ss0Var.getLong(0)));
        om2Var2.set(1, ss0Var.getString(1));
        om2Var2.set(2, ss0Var.getString(2));
        om2Var2.set(3, ss0Var.getString(3));
        om2Var2.set(4, Integer.valueOf(ss0Var.getInteger(4)));
        om2Var2.set(5, Integer.valueOf(ss0Var.getInteger(21)));
        om2Var2.set(8, t1Var.h().f115394f);
        om2Var2.set(9, s1VarB != null ? s1VarB.G0() : null);
        String str = "";
        om2Var2.set(10, s1VarB != null ? s1VarB.getAvatarUrl() : "");
        if (s1VarB != null && (finderAuthInfo2 = s1VarB.field_authInfo) != null && (authIconUrl = finderAuthInfo2.getAuthIconUrl()) != null) {
            str = authIconUrl;
        }
        om2Var2.set(11, str);
        if (s1VarB != null && (finderAuthInfo = s1VarB.field_authInfo) != null) {
            authIconType = finderAuthInfo.getAuthIconType();
        }
        om2Var2.set(12, Integer.valueOf(authIconType));
        om2Var2.set(13, Integer.valueOf(u51.p.CTRL_INDEX));
        return om2Var2;
    }

    public static /* synthetic */ Map r(m0 m0Var, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getReportSdkFeedInfo");
        }
        if ((i16 & 1) != 0) {
            str = null;
        }
        return m0Var.q(str);
    }

    public static /* synthetic */ void x(m0 m0Var, String str, boolean z16, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportViewEvent");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        m0Var.w(str, z16, str2);
    }

    public final void A(di5.a onClick) {
        kotlin.jvm.internal.o.g(onClick, "onClick");
        n().setVisibility(0);
        View view = this.f115454t;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewO = o();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewO, arrayList2.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewO, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewS = s();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewS, arrayList3.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewS.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewS, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showRetryView", "(Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        s().setOnClickListener(new k0(onClick));
    }

    @Override // w65.d
    public void a(float f16) {
        float f17 = f16 * 2.5f;
        float f18 = f17 < 0.0f ? 0.0f : f17;
        if (f18 > 1.0f) {
            f18 = 1.0f;
        }
        if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        float f19 = 0.0f < f17 ? f17 : 0.0f;
        int iB = is4.a.b(k(), 16);
        int iB2 = is4.a.b(k(), 4);
        View view = this.f115450p;
        if (view == null) {
            kotlin.jvm.internal.o.o("headerLine");
            throw null;
        }
        if (view == null) {
            kotlin.jvm.internal.o.o("headerLine");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = (int) (iB2 + (f19 * (iB - iB2)));
        view.setLayoutParams(layoutParams);
        View view2 = this.f115451q;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("headerArrow");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f18));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "onDrawerTranslation", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "onDrawerTranslation", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // w65.d
    public void b() {
        z12.g gVar = this.E;
        if (gVar != null) {
            gVar.o();
        }
        this.E = null;
        t1 t1Var = this.f115441d;
        t1Var.l();
        kotlinx.coroutines.y0.d(t1Var.f115530g, t1Var + " onDetach", null, 2, null);
        p().t(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x084e  */
    @Override // w65.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(boolean r40, boolean r41, int r42) {
        /*
            Method dump skipped, instructions count: 2365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.playlist.m0.c(boolean, boolean, int):void");
    }

    public final void h(boolean z16) {
        if (!z16) {
            t().setEnableRefresh(false);
            return;
        }
        t().setEnableRefresh(true);
        if (t().getRefreshHeader() == null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutT = t();
            View viewInflate = ad.b(k()).inflate(R.layout.f45119b51, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            refreshLoadMoreLayoutT.setRefreshHeaderView(viewInflate);
        }
    }

    public final Context k() {
        Context context = this.D;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.o.o("context");
        throw null;
    }

    public final View l() {
        View view = this.f115459y;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("headerDescContainer");
        throw null;
    }

    public final FrameLayout n() {
        FrameLayout frameLayout = this.f115453s;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("loadingLayout");
        throw null;
    }

    public final View o() {
        View view = this.f115455u;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("nothingView");
        throw null;
    }

    public final FinderPlayListDrawer p() {
        FinderPlayListDrawer finderPlayListDrawer = this.f115442e;
        if (finderPlayListDrawer != null) {
            return finderPlayListDrawer;
        }
        kotlin.jvm.internal.o.o("playListDrawer");
        throw null;
    }

    public final Map q(String str) {
        Context contextK = k();
        jz jzVar = contextK instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) contextK).a(jz.class) : null;
        if (jzVar == null) {
            return null;
        }
        al2 al2VarJ3 = jzVar.J3();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        t1 t1Var = this.f115441d;
        linkedHashMap.put("source_feedid", ah0.v.t(t1Var.h().f115389a));
        linkedHashMap.put("session_buffer", ((f3) bv4.n0.c(f3.class)).Md(t1Var.h().f115389a, al2VarJ3.getInteger(5)));
        linkedHashMap.put("finder_tab_context_id", al2VarJ3.getString(2));
        linkedHashMap.put("finder_context_id", al2VarJ3.getString(1));
        linkedHashMap.put("ref_commentscene", Integer.valueOf(al2VarJ3.getInteger(5)));
        if (str != null) {
            linkedHashMap.put("avatar_finder_username", str);
        }
        if (v()) {
            linkedHashMap.put("comment_scene", 345);
            qi2.m mVar = t1Var.h().f115393e;
            linkedHashMap.put("collection_id", ah0.v.t(mVar != null ? mVar.m() : 0L));
            qi2.m mVar2 = t1Var.h().f115393e;
            linkedHashMap.put("collection_feed_num", Integer.valueOf(mVar2 != null ? mVar2.f() : 0));
            linkedHashMap.put("author_finder_username", t1Var.h().f115394f);
            linkedHashMap.put("is_intelligent_collection", 0);
        } else {
            linkedHashMap.put("comment_scene", Integer.valueOf(u51.p.CTRL_INDEX));
            ss0 ss0Var = t1Var.h().f115392d;
            linkedHashMap.put("collection_id", ah0.v.t(ss0Var != null ? ss0Var.getLong(0) : 0L));
            ss0 ss0Var2 = t1Var.h().f115392d;
            linkedHashMap.put("collection_feed_num", Integer.valueOf(ss0Var2 != null ? ss0Var2.getInteger(4) : 0));
            linkedHashMap.put("author_finder_username", t1Var.h().f115394f);
            linkedHashMap.put("is_intelligent_collection", Integer.valueOf(j42.p.b(t1Var.h().f115392d) ? 1 : 0));
        }
        return linkedHashMap;
    }

    public final View s() {
        View view = this.f115456v;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("retryView");
        throw null;
    }

    public final RefreshLoadMoreLayout t() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f115457w;
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout;
        }
        kotlin.jvm.internal.o.o("rlLayout");
        throw null;
    }

    public final void u() {
        n().setVisibility(8);
        s().setOnClickListener(null);
    }

    public final boolean v() {
        return this.f115441d.h().f115393e != null;
    }

    public final void w(String str, boolean z16, String str2) {
        Map mapQ = q(str2);
        if (mapQ != null) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc(str, z16 ? "view_clk" : "view_exp", mapQ, 1, false);
        }
    }

    public final void y() {
        if (((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawerBuilder", "showLoading return for teen mode.", null);
            return;
        }
        n().setVisibility(0);
        View view = this.f115454t;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewO = o();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewO, arrayList2.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewO, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewS = s();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewS, arrayList3.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewS.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewS, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void z() {
        n().setVisibility(0);
        View view = this.f115454t;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewO = o();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewO, arrayList2.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewO, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewS = s();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewS, arrayList3.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewS.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewS, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
