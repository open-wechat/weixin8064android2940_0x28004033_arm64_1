package com.tencent.mm.plugin.finder.ui.promotion;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.k2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import k32.u0;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import pp2.f5;
import rg0.j1;
import wq4.ba2;
import wq4.s01;
import wq4.t51;

/* loaded from: classes9.dex */
public final class t extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public WxRecyclerView f121960d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f121961e;

    /* renamed from: f, reason: collision with root package name */
    public View f121962f;

    /* renamed from: g, reason: collision with root package name */
    public View f121963g;

    /* renamed from: h, reason: collision with root package name */
    public View f121964h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f121965i;

    /* renamed from: m, reason: collision with root package name */
    public MMSwitchBtn f121966m;

    /* renamed from: n, reason: collision with root package name */
    public final qp2.f f121967n;

    /* renamed from: o, reason: collision with root package name */
    public WxRecyclerAdapter f121968o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f121969p;

    /* renamed from: q, reason: collision with root package name */
    public long f121970q;

    /* renamed from: r, reason: collision with root package name */
    public String f121971r;

    /* renamed from: s, reason: collision with root package name */
    public final x0 f121972s;

    /* renamed from: t, reason: collision with root package name */
    public String f121973t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f121974u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f121975v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f121976w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f121977x;

    /* renamed from: y, reason: collision with root package name */
    public final int f121978y;

    /* renamed from: z, reason: collision with root package name */
    public final i f121979z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f121967n = qp2.c.a(qp2.f.f338740d, getContext(), null, 200L, null, 8, null);
        this.f121969p = new ArrayList();
        this.f121970q = -1L;
        this.f121972s = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        this.f121978y = 9;
        this.f121979z = new i(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B3(com.tencent.mm.plugin.finder.ui.promotion.t r8, kotlin.coroutines.Continuation r9) {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof com.tencent.mm.plugin.finder.ui.promotion.h
            if (r0 == 0) goto L16
            r0 = r9
            com.tencent.mm.plugin.finder.ui.promotion.h r0 = (com.tencent.mm.plugin.finder.ui.promotion.h) r0
            int r1 = r0.f121940f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f121940f = r1
            goto L1b
        L16:
            com.tencent.mm.plugin.finder.ui.promotion.h r0 = new com.tencent.mm.plugin.finder.ui.promotion.h
            r0.<init>(r8, r9)
        L1b:
            r5 = r0
            java.lang.Object r9 = r5.f121938d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f121940f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L59
            goto L52
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L59
            g32.m0 r1 = new g32.m0     // Catch: java.lang.Throwable -> L59
            long r3 = r8.f121970q     // Catch: java.lang.Throwable -> L59
            java.lang.String r8 = r8.f121973t     // Catch: java.lang.Throwable -> L59
            r9 = 150(0x96, float:2.1E-43)
            r1.<init>(r3, r9, r8)     // Catch: java.lang.Throwable -> L59
            r8 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f121940f = r2     // Catch: java.lang.Throwable -> L59
            r2 = r8
            java.lang.Object r9 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L59
            if (r9 != r0) goto L52
            goto L65
        L52:
            wq4.s01 r9 = (wq4.s01) r9     // Catch: java.lang.Throwable -> L59
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r9)     // Catch: java.lang.Throwable -> L59
            goto L64
        L59:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r8)
        L64:
            r0 = r8
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.promotion.t.B3(com.tencent.mm.plugin.finder.ui.promotion.t, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void C3(t tVar) {
        if (tVar.f121974u && tVar.f121975v && !tVar.f121976w) {
            m2.j(d05.o.TAG, "requestLoadMore CgiGetFinderPromotionUser", null);
            tVar.f121976w = true;
            kotlinx.coroutines.l.d(tVar.f121972s, null, null, new r(tVar, null), 3, null);
        }
    }

    public static final List D3(t tVar, s01 s01Var) {
        tVar.getClass();
        LinkedList<t51> list = s01Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getHelp_promotion_infos(...)");
        ArrayList arrayList = new ArrayList();
        for (t51 t51Var : list) {
            kotlin.jvm.internal.o.d(t51Var);
            arrayList.add(new e(t51Var));
        }
        return arrayList;
    }

    public final View E3() {
        View view = this.f121964h;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("retryView");
        throw null;
    }

    public final void F3() {
        m2.j(d05.o.TAG, "requestInit CgiGetFinderPromotionUser", null);
        this.f121973t = null;
        G3(false);
        kotlinx.coroutines.l.d(this.f121972s, null, null, new o(this, null), 3, null);
    }

    public final void G3(boolean z16) {
        this.f121974u = z16;
        m2.j(d05.o.TAG, "set continueFlag " + z16, null);
    }

    public final void I3() {
        FrameLayout frameLayout = this.f121961e;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(0);
        View view = this.f121962f;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f121963g;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("nothingView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewE3 = E3();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewE3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewE3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewE3, "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getRecyclerView().setVisibility(8);
        MMSwitchBtn mMSwitchBtn = this.f121966m;
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setEnabled(false);
        } else {
            kotlin.jvm.internal.o.o("switchBtn");
            throw null;
        }
    }

    public final void J3(boolean z16) {
        this.f121967n.a();
        if (z16) {
            ((f5) n0.c(f5.class)).getClass();
            Activity context = getContext();
            i iVar = this.f121979z;
            kotlin.jvm.internal.o.g(context, "context");
            k32.g gVar = k32.g.f286006e;
            gVar.getClass();
            ba2 ba2Var = new ba2();
            ba2Var.set(0, 1);
            u0.r(gVar, ba2Var, iVar, false, false, null, null, 60, null);
            return;
        }
        ((f5) n0.c(f5.class)).getClass();
        Activity context2 = getContext();
        i iVar2 = this.f121979z;
        kotlin.jvm.internal.o.g(context2, "context");
        k32.g gVar2 = k32.g.f286006e;
        gVar2.getClass();
        ba2 ba2Var2 = new ba2();
        ba2Var2.set(0, 2);
        u0.r(gVar2, ba2Var2, iVar2, false, false, null, null, 60, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.du9;
    }

    public final WxRecyclerView getRecyclerView() {
        WxRecyclerView wxRecyclerView = this.f121960d;
        if (wxRecyclerView != null) {
            return wxRecyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f121970q = getIntent().getLongExtra("promotion_feed_id", 0L);
        this.f121971r = getIntent().getStringExtra("promotion_author_finder_username");
        boolean booleanExtra = getIntent().getBooleanExtra("promotion_update_switch", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("promotion_update_switch_value", false);
        View viewFindViewById = getRootView().findViewById(R.id.ssb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f121965i = (TextView) viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(R.id.ssd);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f121966m = (MMSwitchBtn) viewFindViewById2;
        ViewGroup viewGroup = (ViewGroup) getRootView().findViewById(R.id.sse);
        View viewFindViewById3 = getRootView().findViewById(R.id.s1j);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f121960d = (WxRecyclerView) viewFindViewById3;
        View viewFindViewById4 = getRootView().findViewById(R.id.s1i);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f121961e = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = getRootView().findViewById(R.id.oai);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f121962f = viewFindViewById5;
        View viewFindViewById6 = getRootView().findViewById(R.id.oao);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f121963g = viewFindViewById6;
        View viewFindViewById7 = getRootView().findViewById(R.id.oav);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f121964h = viewFindViewById7;
        ((NestedScrollView) getRootView().findViewById(R.id.ssc)).setOnScrollChangeListener(new j(this, viewGroup));
        TextView textView = this.f121965i;
        if (textView == null) {
            kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            throw null;
        }
        sj.b(textView);
        getRecyclerView().setHasFixedSize(true);
        getRecyclerView().setItemViewCacheSize(50);
        getRecyclerView().setNestedScrollingEnabled(false);
        k2 itemAnimator = getRecyclerView().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        MMSwitchBtn mMSwitchBtn = this.f121966m;
        if (mMSwitchBtn == null) {
            kotlin.jvm.internal.o.o("switchBtn");
            throw null;
        }
        mMSwitchBtn.setSwitchListener(new k(this));
        I3();
        if (booleanExtra) {
            MMSwitchBtn mMSwitchBtn2 = this.f121966m;
            if (mMSwitchBtn2 == null) {
                kotlin.jvm.internal.o.o("switchBtn");
                throw null;
            }
            mMSwitchBtn2.setCheck(booleanExtra2);
            this.f121977x = true;
            J3(booleanExtra2);
            return;
        }
        MMSwitchBtn mMSwitchBtn3 = this.f121966m;
        if (mMSwitchBtn3 == null) {
            kotlin.jvm.internal.o.o("switchBtn");
            throw null;
        }
        mMSwitchBtn3.setCheck(!j1.u().d().o(y2.USERINFO_FINDER_PROMOTION_HIDE_BOOLEAN_SYNC, false));
        this.f121977x = false;
        F3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        y0.e(this.f121972s, null, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f121967n = qp2.c.a(qp2.f.f338740d, getContext(), null, 200L, null, 8, null);
        this.f121969p = new ArrayList();
        this.f121970q = -1L;
        this.f121972s = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        this.f121978y = 9;
        this.f121979z = new i(this);
    }
}
