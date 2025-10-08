package r93;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyMulitTaskIconShowEvent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.ui.minusscreen.MinusScreenGridLayoutManager;
import com.tencent.mm.plugin.multitask.ui.minusscreen.view.MinusScreenRoundFrameLayout;
import com.tencent.mm.plugin.multitask.ui.panel.MultiTaskCoordinatorLayout;
import com.tencent.mm.plugin.multitask.ui.panel.OverScrollMultiTaskRecyclerView;
import com.tencent.mm.plugin.multitask.ui.panel.OverScrollMultiTaskVerticalBehavior;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p93.j;
import p93.k;
import p93.o;
import p93.p;
import p93.v;
import p93.w;

/* loaded from: classes9.dex */
public final class e0 extends h93.h implements zh1.b0 {

    /* renamed from: d */
    public final long f343563d;

    /* renamed from: e */
    public long f343564e;

    /* renamed from: f */
    public volatile boolean f343565f;

    /* renamed from: g */
    public final ArrayList f343566g;

    /* renamed from: h */
    public final Rect f343567h;

    /* renamed from: i */
    public WxRecyclerView f343568i;

    /* renamed from: m */
    public MultiTaskCoordinatorLayout f343569m;

    /* renamed from: n */
    public TextView f343570n;

    /* renamed from: o */
    public ImageView f343571o;

    /* renamed from: p */
    public View f343572p;

    /* renamed from: q */
    public f f343573q;

    /* renamed from: r */
    public final oh5.g f343574r;

    /* renamed from: s */
    public final com.tencent.mm.plugin.multitask.ui.minusscreen.b f343575s;

    /* renamed from: t */
    public WxRecyclerAdapter f343576t;

    /* renamed from: u */
    public int f343577u;

    /* renamed from: v */
    public Point f343578v;

    /* renamed from: w */
    public final Handler f343579w;

    /* renamed from: x */
    public final i f343580x;

    /* renamed from: y */
    public final v f343581y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f343563d = 1000L;
        ArrayList arrayList = new ArrayList();
        this.f343566g = arrayList;
        this.f343567h = new Rect();
        this.f343574r = oh5.h.a(new w(this, activity));
        this.f343575s = new com.tencent.mm.plugin.multitask.ui.minusscreen.e(arrayList, 0, 2, null);
        this.f343577u = -1;
        this.f343578v = new Point();
        this.f343579w = new Handler(Looper.getMainLooper());
        this.f343580x = new i(this);
        this.f343581y = new v(this);
    }

    public static final void J3(e0 e0Var, List list, boolean z16, boolean z17, boolean z18) {
        e0Var.getClass();
        ah0.v.V(new r(e0Var, list, z18, z16, z17));
    }

    @Override // h93.h
    public void B3(Object obj) {
        String strC;
        WxRecyclerAdapter wxRecyclerAdapter;
        OverScrollMultiTaskVerticalBehavior f141770c2;
        ViewTreeObserver viewTreeObserver;
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().s(this);
        RelativeLayout relativeLayout = (RelativeLayout) getRootView().findViewById(R.id.jxt);
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = nk.i(getActivity(), -1);
        relativeLayout.setLayoutParams(layoutParams2);
        TextView textView = (TextView) getRootView().findViewById(R.id.jxu);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        if (((p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).da()) {
            strC = u3.j.c(context, R.string.c0x);
            kotlin.jvm.internal.o.d(strC);
        } else {
            strC = u3.j.c(context, R.string.h0u);
            kotlin.jvm.internal.o.d(strC);
        }
        textView.setText(strC);
        ImageView imageView = (ImageView) getRootView().findViewById(R.id.jxs);
        this.f343571o = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new s(this));
        }
        this.f343570n = (TextView) getRootView().findViewById(R.id.jkv);
        com.tencent.mm.plugin.multitask.ui.minusscreen.b bVar = this.f343575s;
        final com.tencent.mm.plugin.multitask.ui.minusscreen.e eVar = (com.tencent.mm.plugin.multitask.ui.minusscreen.e) bVar;
        v vVar = this.f343581y;
        eVar.f141750c = vVar;
        this.f343568i = (WxRecyclerView) getRootView().findViewById(R.id.jxp);
        MultiTaskCoordinatorLayout multiTaskCoordinatorLayout = (MultiTaskCoordinatorLayout) getRootView().findViewById(R.id.jxq);
        this.f343569m = multiTaskCoordinatorLayout;
        if (multiTaskCoordinatorLayout != null && (viewTreeObserver = multiTaskCoordinatorLayout.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new u(this));
        }
        FrameLayout frameLayout = new FrameLayout(getActivity());
        f0 f0Var = MultiTaskUIC.C;
        frameLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, 0));
        this.f343572p = frameLayout;
        RecyclerView.LayoutManager layoutManager = (RecyclerView.LayoutManager) ((oh5.n) this.f343574r).getValue();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.multitask.ui.minusscreen.MinusScreenGridLayoutManager");
        WxRecyclerView wxRecyclerView = this.f343568i;
        ((MinusScreenGridLayoutManager) layoutManager).D = wxRecyclerView;
        final di5.l lVar = null;
        OverScrollMultiTaskRecyclerView overScrollMultiTaskRecyclerView = wxRecyclerView instanceof OverScrollMultiTaskRecyclerView ? (OverScrollMultiTaskRecyclerView) wxRecyclerView : null;
        if (overScrollMultiTaskRecyclerView != null && (f141770c2 = overScrollMultiTaskRecyclerView.getF141770c2()) != null) {
            f141770c2.f141771d = vVar;
        }
        k kVar = new k(this, new c75.s() { // from class: com.tencent.mm.plugin.multitask.ui.minusscreen.MinusScreenGridLayoutConfig$getItemConvertFactory$1
            @Override // c75.s
            public r getItemConvert(int type) {
                r rVar;
                if (type == 1) {
                    return new p93.a(eVar.f141750c);
                }
                if (type != 2) {
                    if (type == 3) {
                        return new j(eVar.f141750c);
                    }
                    if (type == 4) {
                        return new p93.b(eVar.f141750c);
                    }
                    if (type == 5) {
                        return new p93.d(eVar.f141750c);
                    }
                    if (type == 8) {
                        return new p(eVar.f141750c);
                    }
                    switch (type) {
                        case 22:
                        case 25:
                        case 27:
                            return new v(eVar.f141750c);
                        case 23:
                            return new o(eVar.f141750c, true);
                        case 24:
                            return new o(eVar.f141750c, false);
                        case 26:
                            break;
                        case 28:
                        case 29:
                            return new p93.c(eVar.f141750c);
                        case 30:
                            return new k(eVar.f141750c);
                        default:
                            l lVar2 = lVar;
                            if (lVar2 != null && (rVar = (r) lVar2.invoke(Integer.valueOf(type))) != null) {
                                return rVar;
                            }
                            eVar.getClass();
                            String str = z.f182616a;
                            m2.o("FinderGridLayoutConfig", "type invalid", new Object[0]);
                            return new c();
                    }
                }
                return new w(eVar.f141750c);
            }
        }, this.f343566g);
        this.f343576t = kVar;
        kVar.registerAdapterDataObserver(this.f343580x);
        WxRecyclerView wxRecyclerView2 = this.f343568i;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setLayoutManager((RecyclerView.LayoutManager) ((oh5.n) this.f343574r).getValue());
            wxRecyclerView2.setItemAnimator(new l(this));
            wxRecyclerView2.setAdapter(this.f343576t);
        }
        bVar.getClass();
        View view = this.f343572p;
        if (view != null && (wxRecyclerAdapter = this.f343576t) != null) {
            c75.n0.Q(wxRecyclerAdapter, view, 0, false, 4, null);
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f343576t;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.f20416o = new m(this);
        }
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.E = new n(this);
        }
        WxRecyclerView wxRecyclerView3 = this.f343568i;
        if (wxRecyclerView3 != null) {
            wxRecyclerView3.f(new o(this));
        }
        this.f343565f = false;
        ah0.v.N("MultiTask_Thread", new q(this));
    }

    @Override // zh1.b0
    public void D(List ballInfoList, BallInfo ballInfo) {
        kotlin.jvm.internal.o.g(ballInfoList, "ballInfoList");
        m2.j("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "dataChanged", null);
    }

    @Override // h93.b
    public boolean F4(int i16) {
        return i16 == 0;
    }

    @Override // h93.b
    public void G4(kt4.c event) {
        HashMap map;
        kotlin.jvm.internal.o.g(event, "event");
        MultiTaskInfo multiTaskInfo = (MultiTaskInfo) event.f294028d;
        StringBuilder sb6 = new StringBuilder("onMultiTaskChange eventId:");
        sb6.append(event.f294025a);
        sb6.append(" id:");
        sb6.append(multiTaskInfo != null ? multiTaskInfo.field_id : null);
        sb6.append(" type:");
        sb6.append(multiTaskInfo != null ? Integer.valueOf(multiTaskInfo.field_type) : null);
        m2.j("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", sb6.toString(), null);
        kt4.b bVar = event.f294025a;
        if (kotlin.jvm.internal.o.b(bVar, kt4.b.f294020c)) {
            ah0.v.V(new x(multiTaskInfo, this));
            return;
        }
        if (kotlin.jvm.internal.o.b(bVar, kt4.b.f294022e)) {
            if (multiTaskInfo != null) {
                String field_id = multiTaskInfo.field_id;
                kotlin.jvm.internal.o.f(field_id, "field_id");
                ah0.v.V(new j(this, field_id, multiTaskInfo.field_type, multiTaskInfo));
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.o.b(bVar, kt4.b.f294021d)) {
            ah0.v.V(new y(multiTaskInfo, this));
            return;
        }
        if (kotlin.jvm.internal.o.b(bVar, d93.c.f209241g)) {
            this.f343565f = false;
            ((i1) bv4.n0.c(i1.class)).Ca(new a0(this));
        } else {
            if (!kotlin.jvm.internal.o.b(bVar, kt4.b.f294023f) || (map = event.f294029e) == null) {
                return;
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                G4((kt4.c) ((Map.Entry) it.next()).getValue());
            }
        }
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260154d;
    }

    public final void K3() {
        if (((i1) ((com.tencent.mm.plugin.multitask.j0) bv4.n0.c(com.tencent.mm.plugin.multitask.j0.class))).ga()) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((MultiTaskUIC) d05.z.f207384a.a(activity).a(MultiTaskUIC.class)).h4(0);
            return;
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        d05.z zVar = d05.z.f207384a;
        if (((MultiTaskUIC) zVar.a(activity2).a(MultiTaskUIC.class)).M3()) {
            AppCompatActivity activity3 = getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            ((MultiTaskUIC) zVar.a(activity3).a(MultiTaskUIC.class)).h4(0);
            return;
        }
        if (this.f343566g.size() == 0) {
            AppCompatActivity activity4 = getActivity();
            kotlin.jvm.internal.o.g(activity4, "activity");
            ((MultiTaskUIC) zVar.a(activity4).a(MultiTaskUIC.class)).h4(1);
            return;
        }
        AppCompatActivity activity5 = getActivity();
        kotlin.jvm.internal.o.g(activity5, "activity");
        if (((MultiTaskUIC) zVar.a(activity5).a(MultiTaskUIC.class)).Q3()) {
            return;
        }
        AppCompatActivity activity6 = getActivity();
        kotlin.jvm.internal.o.g(activity6, "activity");
        ((MultiTaskUIC) zVar.a(activity6).a(MultiTaskUIC.class)).h4(2);
    }

    public final void L3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        boolean zM3 = ((MultiTaskUIC) zVar.a(activity).a(MultiTaskUIC.class)).M3();
        ArrayList arrayList = this.f343566g;
        if (zM3) {
            if (arrayList.size() == 0) {
                AppCompatActivity activity2 = getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                c1 c1VarA = zVar.a(activity2).a(MultiTaskUIC.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                MultiTaskUIC.b4((MultiTaskUIC) c1VarA, true, false, false, false, false, false, true, false, 128, null);
            } else {
                AppCompatActivity activity3 = getActivity();
                kotlin.jvm.internal.o.g(activity3, "activity");
                ((MultiTaskUIC) zVar.a(activity3).a(MultiTaskUIC.class)).G3(true);
            }
        }
        K3();
        if (zM3) {
            return;
        }
        NotifyMulitTaskIconShowEvent notifyMulitTaskIconShowEvent = new NotifyMulitTaskIconShowEvent();
        notifyMulitTaskIconShowEvent.f51894g.f214165a = arrayList.size() != 0;
        notifyMulitTaskIconShowEvent.e();
    }

    public final void M3(boolean z16, boolean z17) {
        if (z17) {
            m2.j("MicroMsg.MultiTaskTipsHelper", "setMultiTaskPaneExitDragFlag, flag: true", null);
            r4.H("multitask_tips_config").putBoolean("multitask_panel_exit_drag_flag", true);
            return;
        }
        boolean z18 = r4.H("multitask_tips_config").getBoolean("multitask_panel_exit_drag_flag", false);
        m2.j("MicroMsg.MultiTaskTipsHelper", "isMultiTaskPanelExitDrag, flag: " + z18, null);
        if (z18 || !z16) {
            TextView textView = this.f343570n;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView2 = this.f343570n;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.f343570n;
        if (textView3 != null) {
            textView3.setAlpha(1.0f);
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((MultiTaskUIC) d05.z.f207384a.a(activity).a(MultiTaskUIC.class)).N3(2);
    }

    public final void N3(RecyclerView recyclerView, MinusScreenGridLayoutManager layoutManager) {
        int iW;
        int iY;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        if (layoutManager.getItemCount() <= 3 || (iW = layoutManager.w()) > (iY = layoutManager.y())) {
            return;
        }
        int i16 = iW;
        while (true) {
            int i17 = 0;
            h3 h3VarP0 = recyclerView.p0(i16, false);
            c75.s0 s0Var = h3VarP0 instanceof c75.s0 ? (c75.s0) h3VarP0 : null;
            if (s0Var != null) {
                View viewFindViewById = s0Var.itemView.findViewById(R.id.jvf);
                View viewFindViewById2 = s0Var.itemView.findViewById(R.id.jvd);
                if (viewFindViewById != null && viewFindViewById2 != null) {
                    Rect rect = this.f343567h;
                    viewFindViewById2.getLocalVisibleRect(rect);
                    int i18 = layoutManager.getItemCount() == 2 ? MultiTaskUIC.S : MultiTaskUIC.Q;
                    int iHeight = i18 - rect.height();
                    if (iHeight <= i18 * 0.8f && i16 <= iW + 1) {
                        i17 = iHeight;
                    }
                    viewFindViewById.setTranslationY(i17);
                    View viewFindViewById3 = s0Var.itemView.findViewById(R.id.jva);
                    if ((viewFindViewById3 instanceof MinusScreenRoundFrameLayout ? (MinusScreenRoundFrameLayout) viewFindViewById3 : null) != null) {
                        MinusScreenRoundFrameLayout minusScreenRoundFrameLayout = (MinusScreenRoundFrameLayout) viewFindViewById3;
                        minusScreenRoundFrameLayout.topOffset = i17;
                        minusScreenRoundFrameLayout.invalidate();
                    }
                }
            }
            if (i16 == iY) {
                return;
            } else {
                i16++;
            }
        }
    }

    public final int O3(String str, int i16) {
        if (str == null) {
            return -1;
        }
        int i17 = 0;
        for (Object obj : this.f343566g) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            m93.a aVar = (m93.a) obj;
            if (kotlin.jvm.internal.o.b(aVar.f303648d.field_id, str) && aVar.f303648d.field_type == i16) {
                return i17;
            }
            i17 = i18;
        }
        return -1;
    }

    public final void P3(View view, float f16, float f17) {
        float f18 = 0.0f;
        if (f16 >= 0.5f) {
            float f19 = (f16 - 0.5f) / 0.5f;
            if (f19 >= 0.0f) {
                f18 = 1.0f;
                if (f19 <= 1.0f) {
                    f18 = f19;
                }
            }
            ImageView imageView = this.f343571o;
            if (imageView != null) {
                imageView.setAlpha(f18);
            }
            TextView textView = this.f343570n;
            if (textView != null) {
                textView.setAlpha(f18);
            }
        } else {
            ImageView imageView2 = this.f343571o;
            if (imageView2 != null) {
                imageView2.setAlpha(0.0f);
            }
            TextView textView2 = this.f343570n;
            if (textView2 != null) {
                textView2.setAlpha(0.0f);
            }
        }
        MultiTaskCoordinatorLayout multiTaskCoordinatorLayout = this.f343569m;
        if (multiTaskCoordinatorLayout == null) {
            return;
        }
        f0 f0Var = MultiTaskUIC.C;
        multiTaskCoordinatorLayout.setTranslationX(0 + (0 * f17));
    }

    public final void Q3() {
        int iW;
        int iY;
        View viewFindViewById;
        c2 adapter;
        WxRecyclerView wxRecyclerView = this.f343568i;
        RecyclerView.LayoutManager layoutManager = wxRecyclerView != null ? wxRecyclerView.getLayoutManager() : null;
        MinusScreenGridLayoutManager minusScreenGridLayoutManager = layoutManager instanceof MinusScreenGridLayoutManager ? (MinusScreenGridLayoutManager) layoutManager : null;
        if (minusScreenGridLayoutManager == null || (iW = minusScreenGridLayoutManager.w()) > (iY = minusScreenGridLayoutManager.y())) {
            return;
        }
        while (true) {
            WxRecyclerView wxRecyclerView2 = this.f343568i;
            int itemCount = 0;
            h3 h3VarP0 = wxRecyclerView2 != null ? wxRecyclerView2.p0(iW, false) : null;
            c75.s0 s0Var = h3VarP0 instanceof c75.s0 ? (c75.s0) h3VarP0 : null;
            if (s0Var != null) {
                WxRecyclerView wxRecyclerView3 = this.f343568i;
                if (wxRecyclerView3 != null && (adapter = wxRecyclerView3.getAdapter()) != null) {
                    itemCount = adapter.getItemCount();
                }
                m2.j("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "refreshLayout itemCount:" + itemCount + ", pos:" + iW, null);
                if (itemCount >= 2 && (viewFindViewById = s0Var.itemView.findViewById(R.id.hhd)) != null) {
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    f0 f0Var = MultiTaskUIC.C;
                    layoutParams.height = MultiTaskUIC.L;
                    viewFindViewById.getLayoutParams().width = MultiTaskUIC.K;
                    RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) s0Var.itemView.findViewById(R.id.jvd);
                    if (roundedCornerFrameLayout != null) {
                        roundedCornerFrameLayout.getLayoutParams().height = MultiTaskUIC.Q;
                    }
                    viewFindViewById.requestLayout();
                }
            }
            if (iW == iY) {
                return;
            } else {
                iW++;
            }
        }
    }

    public final boolean R3(MultiTaskInfo multiTaskInfo, boolean z16, boolean z17) {
        h93.h hVarB;
        int size = this.f343566g.size();
        if (size <= 0) {
            MultiTaskCoordinatorLayout multiTaskCoordinatorLayout = this.f343569m;
            if (multiTaskCoordinatorLayout != null) {
                int i16 = MultiTaskCoordinatorLayout.I;
                multiTaskCoordinatorLayout.setMode(-1);
            }
        } else {
            MultiTaskCoordinatorLayout multiTaskCoordinatorLayout2 = this.f343569m;
            if (multiTaskCoordinatorLayout2 != null) {
                int i17 = MultiTaskCoordinatorLayout.I;
                multiTaskCoordinatorLayout2.setMode(1);
            }
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        q93.i iVar = ((MultiTaskUIC) zVar.a(activity).a(MultiTaskUIC.class)).f141775f;
        if (iVar != null && (hVarB = iVar.b(1048576, "MultiTaskForSnapshotMinusScreen")) != null && (hVarB instanceof u0)) {
            u0 u0Var = (u0) hVarB;
            u0Var.f343632e = multiTaskInfo;
            AppCompatActivity activity2 = u0Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            if (((MultiTaskUIC) zVar.a(activity2).a(MultiTaskUIC.class)).D3(multiTaskInfo != null ? multiTaskInfo.field_type : -1)) {
                m2.j("MicroMsg.SnapShotMultiTaskUIC", "checkSnapShot, teenmode!, forceShow:%b", Boolean.valueOf(z17));
            } else {
                boolean z18 = r4.H("multitask_tips_config").getBoolean("multitask_first_enter", false);
                m2.j("MicroMsg.MultiTaskTipsHelper", "isMultiTaskFirstEnter, flag: " + z18, null);
                if (z18 || size != 1) {
                    if (size == 1) {
                        if (z17) {
                            boolean z19 = u0Var.getRootView().getVisibility() == 0;
                            m2.j("MicroMsg.SnapShotMultiTaskUIC", "showSnapshotUIC, isVisible:%b", Boolean.valueOf(z19));
                            if (!z19) {
                                u0Var.L3();
                                View rootView = u0Var.getRootView();
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList.add(0);
                                Collections.reverse(arrayList);
                                ie0.a.d(rootView, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/uic/SnapShotMultiTaskUIC", "showSnapshotUIC", "(Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                rootView.setVisibility(((Integer) arrayList.get(0)).intValue());
                                ie0.a.f(rootView, "com/tencent/mm/plugin/multitask/ui/uic/SnapShotMultiTaskUIC", "showSnapshotUIC", "(Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                u0Var.getRootView().setTranslationX(0.0f - ((MultiTaskUIC.T + s93.b.f354100b) + 0));
                                ((rd5.t0) rd5.t0.f344539d).a(new q0(multiTaskInfo, u0Var));
                            }
                        }
                        m2.j("MicroMsg.SnapShotMultiTaskUIC", "checkSnapShot, only one size!, forceShow:%b", Boolean.valueOf(z17));
                    } else if (z16) {
                        AppCompatActivity activity3 = u0Var.getActivity();
                        kotlin.jvm.internal.o.g(activity3, "activity");
                        ((MultiTaskUIC) zVar.a(activity3).a(MultiTaskUIC.class)).L3(true);
                        m2.j("MicroMsg.SnapShotMultiTaskUIC", "checkSnapShot, force hide!", null);
                    } else if (u0Var.M3()) {
                        Object[] objArr = new Object[1];
                        MultiTaskInfo multiTaskInfo2 = u0Var.f343632e;
                        objArr[0] = multiTaskInfo2 != null ? multiTaskInfo2.field_id : null;
                        m2.j("MicroMsg.SnapShotMultiTaskUIC", "checkSnapShot, return false,currentShowId:%s", objArr);
                    } else {
                        Object[] objArr2 = new Object[1];
                        MultiTaskInfo multiTaskInfo3 = u0Var.f343632e;
                        objArr2[0] = multiTaskInfo3 != null ? multiTaskInfo3.field_id : null;
                        m2.j("MicroMsg.SnapShotMultiTaskUIC", "checkSnapShot, is hide!, currentShowId:%s", objArr2);
                    }
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.c45;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Point point = this.f343578v;
        this.f343578v = oj.h(getContext());
        if (oj.s0() && oj.P(getContext())) {
            this.f343578v.x = oj.g();
        }
        if (oj.y()) {
            this.f343578v.x = oj.f();
        }
        m2.j("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "onConfigurationChanged lastOrientation:" + this.f343577u + ",orientation:" + Integer.valueOf(newConfig.orientation) + ", screenResolution:" + this.f343578v.x + ", lastScreenResolution:" + point.x, null);
        int i16 = this.f343577u;
        int i17 = newConfig.orientation;
        if (i16 == i17) {
            int i18 = point.x;
            Point point2 = this.f343578v;
            if (i18 == point2.x && point.y == point2.y) {
                return;
            }
        }
        this.f343577u = i17;
        Q3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f343576t;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.unregisterAdapterDataObserver(this.f343580x);
        }
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().A0(this);
    }
}
