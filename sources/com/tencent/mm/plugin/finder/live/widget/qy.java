package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class qy extends d0 {
    public static LinkedList Z;
    public final LiveRoomControllerStore H;
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public View f112970J;
    public View K;
    public TextView L;
    public RecyclerView M;
    public RecyclerView N;
    public View P;
    public final oh5.g Q;
    public final oh5.g R;
    public LinkedList S;
    public kotlinx.coroutines.q2 T;
    public com.tencent.mm.ui.widget.dialog.i1 U;
    public final int V;
    public final oh5.g W;
    public boolean X;
    public boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy(Context context, LiveRoomControllerStore store) {
        super(context, false, null, -1.0f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(store, "store");
        this.H = store;
        this.I = "Finder.FinderLiveTaskPanel";
        this.Q = oh5.h.a(new py(this));
        this.R = oh5.h.a(new zx(this));
        this.V = 1;
        this.W = oh5.h.a(new yx(context));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object Q(com.tencent.mm.plugin.finder.live.widget.qy r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.qy.Q(com.tencent.mm.plugin.finder.live.widget.qy, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.rnr);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f112970J = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.rnu);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.K = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.rnt);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.P = viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.rnw);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.L = textView;
        com.tencent.mm.ui.oj.n0(textView.getPaint());
        View viewFindViewById5 = rootView.findViewById(R.id.rnp);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById5;
        this.M = recyclerView;
        Context context = this.f111497e;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        com.tencent.mm.plugin.finder.ui.i6 i6Var = new com.tencent.mm.plugin.finder.ui.i6();
        RecyclerView recyclerView2 = this.M;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("cardRv");
            throw null;
        }
        i6Var.b(recyclerView2);
        RecyclerView recyclerView3 = this.M;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("cardRv");
            throw null;
        }
        recyclerView3.setAdapter((ge2.l) ((oh5.n) this.R).getValue());
        RecyclerView recyclerView4 = this.M;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("cardRv");
            throw null;
        }
        recyclerView4.post(new ay(this));
        RecyclerView recyclerView5 = this.M;
        if (recyclerView5 == null) {
            kotlin.jvm.internal.o.o("cardRv");
            throw null;
        }
        recyclerView5.f(new cy(this));
        View viewFindViewById6 = rootView.findViewById(R.id.rnv);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        RecyclerView recyclerView6 = (RecyclerView) viewFindViewById6;
        this.N = recyclerView6;
        recyclerView6.setLayoutManager(new LinearLayoutManager(context, 0, false));
        RecyclerView recyclerView7 = this.N;
        if (recyclerView7 == null) {
            kotlin.jvm.internal.o.o("timeRv");
            throw null;
        }
        recyclerView7.setAdapter(R());
        View view = this.f112970J;
        if (view == null) {
            kotlin.jvm.internal.o.o("closeView");
            throw null;
        }
        view.setOnClickListener(new dy(this));
        P();
        if (this.U == null) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            this.U = i1Var;
            i1Var.f198461i = new ey(this);
            i1Var.M1 = true;
            i1Var.f198469q = new fy(this);
            i1Var.f198455e = new gy(this);
        }
        View view2 = this.K;
        if (view2 != null) {
            view2.setOnClickListener(new hy(this));
        } else {
            kotlin.jvm.internal.o.o("more");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
        kotlinx.coroutines.q2 q2Var = this.T;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.X = false;
        this.Y = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(d0 d0Var, boolean z16, int i16) throws Resources.NotFoundException {
        oh5.f0 f0Var;
        super.I(d0Var, z16, i16);
        LinkedList linkedList = this.S;
        if (linkedList != null) {
            S(linkedList, true);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            View view = this.P;
            if (view == null) {
                kotlin.jvm.internal.o.o("loading");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel", "openPanel", "(Lcom/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage;ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel", "openPanel", "(Lcom/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage;ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            RecyclerView recyclerView = this.M;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("cardRv");
                throw null;
            }
            recyclerView.setVisibility(4);
        }
        T(new ky(this));
    }

    public final ge2.o R() {
        return (ge2.o) ((oh5.n) this.Q).getValue();
    }

    public final void S(LinkedList data, boolean z16) {
        View view = this.P;
        if (view == null) {
            kotlin.jvm.internal.o.o("loading");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel", "refreshUI", "(Ljava/util/LinkedList;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel", "refreshUI", "(Ljava/util/LinkedList;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerView recyclerView = this.M;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("cardRv");
            throw null;
        }
        recyclerView.setVisibility(0);
        ge2.o oVarR = R();
        oVarR.getClass();
        kotlin.jvm.internal.o.g(data, "data");
        LinkedList linkedList = oVarR.f237764f;
        linkedList.clear();
        linkedList.addAll(data);
        oVarR.notifyDataSetChanged();
        ge2.l lVar = (ge2.l) ((oh5.n) this.R).getValue();
        lVar.getClass();
        LinkedList linkedList2 = lVar.f237754g;
        linkedList2.clear();
        linkedList2.addAll(data);
        lVar.f237753f = z16;
        lVar.notifyDataSetChanged();
        RecyclerView recyclerView2 = this.N;
        if (recyclerView2 != null) {
            recyclerView2.post(new ly(this, data));
        } else {
            kotlin.jvm.internal.o.o("timeRv");
            throw null;
        }
    }

    public final void T(di5.l lVar) {
        kotlinx.coroutines.q2 q2Var = this.T;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.T = kotlinx.coroutines.l.d(this.H.getLiveRoomData().f363005i, null, null, new my(this, lVar, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dte;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
