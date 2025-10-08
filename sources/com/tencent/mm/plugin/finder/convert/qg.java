package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class qg extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.j8 f98645e;

    /* renamed from: f, reason: collision with root package name */
    public final al2 f98646f;

    /* renamed from: g, reason: collision with root package name */
    public final int f98647g;

    /* renamed from: m, reason: collision with root package name */
    public boolean f98650m;

    /* renamed from: n, reason: collision with root package name */
    public WxRecyclerAdapter f98651n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayoutManager f98652o;

    /* renamed from: p, reason: collision with root package name */
    public androidx.recyclerview.widget.t2 f98653p;

    /* renamed from: r, reason: collision with root package name */
    public boolean f98655r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f98656s;

    /* renamed from: t, reason: collision with root package name */
    public long f98657t;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f98648h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public sf2.g1 f98649i = new sf2.g1();

    /* renamed from: q, reason: collision with root package name */
    public final ig f98654q = new ig(this);

    /* renamed from: u, reason: collision with root package name */
    public final c75.s f98658u = new c75.s() { // from class: com.tencent.mm.plugin.finder.convert.FinderFeedLiveListConvert$itemConvertFactory$1
        @Override // c75.s
        public c75.r getItemConvert(int type) {
            if (type == 2004) {
                return new rg(this.this$0.f98647g);
            }
            if (type == 2005) {
                return new sg(this.this$0.f98647g);
            }
            qg.n(this.this$0);
            j42.k.a("FinderFeedLiveListConvert", type);
            return new l2();
        }
    };

    /* renamed from: v, reason: collision with root package name */
    public final ng f98659v = new ng(this);

    public qg(com.tencent.mm.plugin.finder.feed.j8 j8Var, al2 al2Var, int i16) {
        this.f98645e = j8Var;
        this.f98646f = al2Var;
        this.f98647g = i16;
    }

    public static final /* synthetic */ String n(qg qgVar) {
        qgVar.getClass();
        return "FinderFeedLiveListConvert";
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43947q;
    }

    @Override // c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        FinderHomeTabFragment finderHomeTabFragment;
        ViewTreeObserver viewTreeObserver;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
        ig igVar = this.f98654q;
        igVar.f98015b = recyclerView;
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98645e;
        yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
        if (yxVar != null && (finderHomeTabFragment = yxVar.f105315h) != null) {
            com.tencent.mm.plugin.finder.viewmodel.component.l1 l1Var = (com.tencent.mm.plugin.finder.viewmodel.component.l1) d05.z.f207384a.b(finderHomeTabFragment).a(com.tencent.mm.plugin.finder.viewmodel.component.l1.class);
            l1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.DoubleClickTipUIC", "registActionBarLayoutChangeListener, actionBarLayoutChangeListener:" + igVar + '!', null);
            l1Var.f126964n = igVar;
            ViewGroup viewGroupB3 = l1Var.B3();
            if (viewGroupB3 != null && (viewTreeObserver = viewGroupB3.getViewTreeObserver()) != null) {
                viewTreeObserver.addOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) ((oh5.n) l1Var.f126968r).getValue());
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListConvert", "[onAttachedToRecyclerView]", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01f9 A[EDGE_INSN: B:172:0x01f9->B:78:0x01f9 BREAK  A[LOOP:2: B:60:0x01c3->B:76:0x01f3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f3 A[LOOP:2: B:60:0x01c3->B:76:0x01f3, LOOP_END] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27, types: [com.tencent.mm.view.recyclerview.WxRecyclerAdapter] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r21, c75.c r22, int r23, int r24, boolean r25, java.util.List r26) {
        /*
            Method dump skipped, instructions count: 1168
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.qg.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        p(holder);
        recyclerView.f(this.f98659v);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) holder.n(R.id.icm);
        kotlin.jvm.internal.o.d(wxRecyclerView);
        s65.a1.g(wxRecyclerView, new pg(this));
    }

    @Override // c75.r
    public void j(RecyclerView recyclerView) {
        FinderHomeTabFragment finderHomeTabFragment;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListConvert", "[onDetachedFromRecyclerView]", null);
        recyclerView.U0(this.f98659v);
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98645e;
        yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
        if (yxVar == null || (finderHomeTabFragment = yxVar.f105315h) == null) {
            return;
        }
        ((com.tencent.mm.plugin.finder.viewmodel.component.l1) d05.z.f207384a.b(finderHomeTabFragment).a(com.tencent.mm.plugin.finder.viewmodel.component.l1.class)).J3();
    }

    public final void o(c75.s0 s0Var, int i16) {
        View viewN = s0Var.n(R.id.ian);
        if (viewN != null) {
            viewN.setPadding(viewN.getPaddingLeft(), i16, viewN.getPaddingRight(), viewN.getPaddingBottom());
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListConvert", "adjustLayoutPadding newHeight:" + i16, null);
        }
    }

    public final void p(c75.s0 s0Var) {
        WxRecyclerView wxRecyclerView = (WxRecyclerView) s0Var.n(R.id.icm);
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(this.f98658u, this.f98648h, false);
        this.f98651n = wxRecyclerAdapter;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(s65.x.a(context, 10.0f), 1));
        c75.n0.Q(wxRecyclerAdapter, view, 1, false, 4, null);
        View view2 = new View(context);
        view2.setLayoutParams(new LinearLayout.LayoutParams(s65.x.a(context, 10.0f), 1));
        c75.n0.L(wxRecyclerAdapter, view2, 2, false, 4, null);
        wxRecyclerAdapter.f20416o = new jg(wxRecyclerAdapter, this);
        this.f98652o = new LinearLayoutManager(context, 0, false);
        this.f98653p = new kg(this);
        wxRecyclerView.setAdapter(this.f98651n);
        wxRecyclerView.setLayoutManager(this.f98652o);
        androidx.recyclerview.widget.t2 t2Var = this.f98653p;
        if (t2Var != null) {
            wxRecyclerView.f(t2Var);
        }
        wxRecyclerView.setHasFixedSize(true);
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98645e;
        yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
        FinderHomeTabFragment finderHomeTabFragment = yxVar != null ? yxVar.f105315h : null;
        if (!(finderHomeTabFragment instanceof Fragment)) {
            finderHomeTabFragment = null;
        }
        if (finderHomeTabFragment != null) {
            ((com.tencent.mm.plugin.finder.viewmodel.component.eh) d05.z.f207384a.b(finderHomeTabFragment).a(com.tencent.mm.plugin.finder.viewmodel.component.eh.class)).f126243h = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListConvert", "[bindAdapter] tabType:" + this.f98647g + ",innderAdapter:" + this.f98651n, null);
    }

    public final String q() {
        int i16 = this.f98647g;
        if (i16 == 1) {
            yc2.m1 m1Var = yc2.m1.f434097d;
            return "temp_9";
        }
        if (i16 != 3 && i16 == 2) {
            yc2.m1 m1Var2 = yc2.m1.f434097d;
            return "temp_10";
        }
        yc2.m1 m1Var3 = yc2.m1.f434097d;
        return "temp_1";
    }
}
