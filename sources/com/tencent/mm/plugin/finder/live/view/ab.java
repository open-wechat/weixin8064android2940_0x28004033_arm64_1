package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TingCategoryChangeEvent;
import com.tencent.mm.plugin.finder.view.FinderLiveMultiNoticeListFooter;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.sj;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import dl.vy;
import gf5.jx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.hr1;

/* loaded from: classes.dex */
public final class ab extends com.tencent.mm.plugin.finder.live.widget.d0 {
    public final String H;
    public WxRecyclerView I;

    /* renamed from: J, reason: collision with root package name */
    public View f109786J;
    public View K;
    public View L;
    public di5.l M;
    public TextView N;
    public final int P;
    public od2.u6 Q;
    public kotlinx.coroutines.q2 R;
    public yk2.a S;
    public int T;
    public int U;
    public final oh5.g V;
    public di5.l W;
    public WxRefreshLayout X;
    public com.tencent.mm.protobuf.g Y;
    public final FinderLivePromoteAddSubWidget$tingEventListener$1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.live.view.FinderLivePromoteAddSubWidget$tingEventListener$1] */
    public ab(Context context) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.H = "FinderLivePromoteAddSubWidget";
        this.P = 1;
        this.T = -1;
        this.V = oh5.h.a(ja.f110053d);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.Z = new IListener<TingCategoryChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.view.FinderLivePromoteAddSubWidget$tingEventListener$1
            {
                this.__eventId = -1986766098;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                rc2.n2 n2Var;
                LinkedList linkedList;
                Object next;
                TingCategoryChangeEvent event = (TingCategoryChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ab abVar = this.f109715d;
                String str = abVar.H;
                StringBuilder sb6 = new StringBuilder("[tingEventListener] action = ");
                vy vyVar = event.f52232g;
                sb6.append(vyVar.f214417a);
                sb6.append(", isLike = ");
                sb6.append(vyVar.f214418b);
                sb6.append(", isPublic = ");
                sb6.append(vyVar.f214419c);
                sb6.append(", itemId = ");
                sb6.append(vyVar.f214420d.c());
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                od2.u6 u6Var = abVar.Q;
                if (u6Var == null || (linkedList = u6Var.f318620h) == null) {
                    n2Var = null;
                } else {
                    Iterator it = linkedList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        rc2.n2 n2Var2 = (rc2.n2) next;
                        if ((n2Var2 instanceof rc2.s2) && kotlin.jvm.internal.o.b(n2Var2.b(), vyVar.f214420d.c())) {
                            break;
                        }
                    }
                    n2Var = (rc2.n2) next;
                }
                int i16 = vyVar.f214417a;
                if (i16 != 3) {
                    if (i16 != 4) {
                        if (i16 == 5 && n2Var != null) {
                            rc2.s2 s2Var = n2Var instanceof rc2.s2 ? (rc2.s2) n2Var : null;
                            hr1 hr1Var = s2Var != null ? s2Var.f344296a : null;
                            if (hr1Var != null) {
                                x74.l lVar = x74.l.f421331a;
                                jx item = vyVar.f214420d;
                                kotlin.jvm.internal.o.f(item, "item");
                                hr1Var.set(0, new com.tencent.mm.protobuf.g(lVar.o(item).toByteArray()));
                            }
                            od2.u6 u6Var2 = abVar.Q;
                            if (u6Var2 != null) {
                                LinkedList linkedList2 = u6Var2.f318620h;
                                int iIndexOf = linkedList2.indexOf(n2Var);
                                if (iIndexOf >= 0 && iIndexOf < linkedList2.size()) {
                                    u6Var2.notifyItemChanged(iIndexOf);
                                }
                            }
                        }
                    } else if (n2Var != null) {
                        ab.Q(abVar, n2Var);
                    }
                } else if (!vyVar.f214419c && n2Var != null) {
                    ab.Q(abVar, n2Var);
                }
                return false;
            }
        };
    }

    public static final void Q(ab abVar, rc2.n2 item) {
        od2.u6 u6Var = abVar.Q;
        if (u6Var != null) {
            kotlin.jvm.internal.o.g(item, "item");
            LinkedList linkedList = u6Var.f318620h;
            int iIndexOf = linkedList.indexOf(item);
            if (iIndexOf >= 0 && iIndexOf < linkedList.size()) {
                linkedList.remove(iIndexOf);
                u6Var.notifyItemRemoved(iIndexOf);
            }
        }
        int i16 = abVar.U - 1;
        abVar.U = i16;
        ah0.v.V(new wa(abVar, abVar.T, i16));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.I = (WxRecyclerView) rootView.findViewById(R.id.fhv);
        this.f109786J = rootView.findViewById(R.id.fhw);
        View viewFindViewById = rootView.findViewById(R.id.fht);
        md2.k4 k4Var = md2.k4.f304092a;
        kotlin.jvm.internal.o.d(viewFindViewById);
        md2.k4.b3(k4Var, viewFindViewById, 0, 0, 6, null);
        this.K = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.fhu);
        kotlin.jvm.internal.o.d(viewFindViewById2);
        md2.k4.b3(k4Var, viewFindViewById2, 0, 0, 6, null);
        viewFindViewById2.setOnClickListener(new na(this));
        this.L = viewFindViewById2;
        TextView textView = (TextView) rootView.findViewById(R.id.fhx);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        this.N = textView;
        this.Q = new od2.u6(new oa(this), new ra(this), new sa(this));
        View view = this.f109786J;
        if (view != null) {
            view.setOnClickListener(ta.f110300d);
        }
        View view2 = this.K;
        if (view2 != null) {
            view2.setOnClickListener(new ua(this));
        }
        WxRecyclerView wxRecyclerView = this.I;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter(this.Q);
        }
        WxRecyclerView wxRecyclerView2 = this.I;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setLayoutManager(new LinearLayoutManager(this.f111497e));
        }
        WxRefreshLayout wxRefreshLayout = (WxRefreshLayout) rootView.findViewById(R.id.f42876lr1);
        wxRefreshLayout.D(new FinderLiveMultiNoticeListFooter(wxRefreshLayout.getContext(), null));
        wxRefreshLayout.setOnSimpleAction(new va(this));
        this.X = wxRefreshLayout;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
        S();
    }

    public final tb2.e R() {
        return (tb2.e) ((oh5.n) this.V).getValue();
    }

    public final void S() {
        kotlinx.coroutines.q2 q2Var = this.R;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        od2.u6 u6Var = this.Q;
        if (u6Var != null) {
            u6Var.f318620h.clear();
            u6Var.notifyDataSetChanged();
        }
        di5.l lVar = this.W;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(this.T));
        }
        this.Y = null;
        dead();
    }

    public final void T(int i16) {
        U(i16);
        View view = this.L;
        if (view == null) {
            return;
        }
        int i17 = i16 == 7 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddSubWidget", "refreshDataAndUI", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddSubWidget", "refreshDataAndUI", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void U(int i16) {
        n82.b bVar;
        kotlinx.coroutines.q2 q2VarD = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.H, "[requestData] type = " + i16, null);
        WxRefreshLayout wxRefreshLayout = this.X;
        if (wxRefreshLayout != null) {
            wxRefreshLayout.E(false);
        }
        kotlinx.coroutines.q2 q2Var = this.R;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        tb2.e eVarR = R();
        if (eVarR != null && (bVar = eVarR.f363005i) != null) {
            q2VarD = kotlinx.coroutines.l.d(bVar, null, null, new za(this, i16, null), 3, null);
        }
        this.R = q2VarD;
    }

    public final void V(int i16, int i17, yk2.a presenter, com.tencent.mm.plugin.finder.live.widget.d0 d0Var, di5.l lVar) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.S = presenter;
        this.M = lVar;
        this.T = i16;
        this.U = i17;
        com.tencent.mm.plugin.finder.live.widget.d0.J(this, d0Var, false, 0, 6, null);
        T(i16);
        if (i16 == 19) {
            alive();
        }
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void b() {
        S();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.axl;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
