package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import wq4.al2;

/* loaded from: classes2.dex */
public abstract class j1 implements gj2.c {

    /* renamed from: d */
    public final MMActivity f101159d;

    /* renamed from: e */
    public final int f101160e;

    /* renamed from: f */
    public final int f101161f;

    /* renamed from: g */
    public final int f101162g;

    /* renamed from: h */
    public final boolean f101163h;

    /* renamed from: i */
    public final String f101164i;

    /* renamed from: m */
    public final int f101165m;

    /* renamed from: n */
    public RefreshLoadMoreLayout f101166n;

    /* renamed from: o */
    public WxRecyclerAdapter f101167o;

    /* renamed from: p */
    public t0 f101168p;

    /* renamed from: q */
    public final int f101169q;

    /* renamed from: r */
    public final jd0 f101170r;

    /* renamed from: s */
    public View f101171s;

    /* renamed from: t */
    public View f101172t;

    /* renamed from: u */
    public final oh5.g f101173u;

    public j1(MMActivity context, int i16, int i17, boolean z16, int i18, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f101159d = context;
        this.f101160e = i16;
        this.f101161f = i17;
        this.f101162g = i18;
        this.f101163h = z17;
        this.f101164i = "Finder.FinderBaseGridFeedUIContract.ViewCallback";
        this.f101165m = 3;
        View viewG = g(R.id.m6e);
        kotlin.jvm.internal.o.d(viewG);
        this.f101166n = (RefreshLoadMoreLayout) viewG;
        this.f101169q = -1;
        this.f101170r = new xc0(0, null, 3, null);
        this.f101173u = oh5.h.a(new v0(this));
    }

    public float A() {
        return 0.0f;
    }

    public boolean B() {
        return false;
    }

    public void C(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public abstract void D(androidx.recyclerview.widget.c2 c2Var, View view, int i16);

    public void E(androidx.recyclerview.widget.c2 adapter, View view, int i16) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
    }

    public abstract void F();

    public void G(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    public void H(boolean z16) {
    }

    public void I(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    public void J() {
        Pattern pattern = ah0.v.f3296a;
        ah0.v.I(e65.u.d(), new g1(this));
    }

    public boolean K(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        return false;
    }

    public boolean L() {
        return !(this instanceof ua);
    }

    public boolean M() {
        return !(this instanceof ua);
    }

    public final void N(t0 t0Var) {
        kotlin.jvm.internal.o.g(t0Var, "<set-?>");
        this.f101168p = t0Var;
    }

    public void O() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f101164i, "showEmptyView", null);
        View viewP = p();
        if (viewP != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback", "showEmptyViewInternal", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewP, "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback", "showEmptyViewInternal", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f101166n;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.setVisibility(8);
            }
            TextView textView = (TextView) viewP.findViewById(R.id.dft);
            if (textView != null) {
                textView.setVisibility(0);
            }
            View viewFindViewById = viewP.findViewById(R.id.lbi);
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback", "showEmptyViewInternal", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback", "showEmptyViewInternal", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = viewP.findViewById(R.id.m2g);
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback", "showEmptyViewInternal", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback", "showEmptyViewInternal", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public boolean P() {
        return this instanceof cm;
    }

    public final View g(int i16) {
        View viewFindViewById;
        View viewV = v();
        return (viewV == null || (viewFindViewById = viewV.findViewById(i16)) == null) ? this.f101159d.findViewById(i16) : viewFindViewById;
    }

    public RecyclerView getRecyclerView() {
        return this.f101166n.getRecyclerView();
    }

    public final WxRecyclerAdapter j() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f101167o;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter;
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }

    public jd0 l() {
        return this.f101170r;
    }

    public void n(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        RecyclerView recyclerView = this.f101166n.getRecyclerView();
        MMActivity activity = this.f101159d;
        RecyclerView.LayoutManager layoutManagerT = t(activity);
        kotlin.jvm.internal.o.g(layoutManagerT, "<set-?>");
        recyclerView.setLayoutManager(layoutManagerT);
        w0 w0Var = new w0(data, this, u().c(), B());
        this.f101167o = w0Var;
        recyclerView.setAdapter(w0Var);
        recyclerView.N(s());
        WxRecyclerAdapter wxRecyclerAdapter = this.f101167o;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.f20416o = new x0(this);
        wxRecyclerAdapter.f20415n = new y0(this);
        View viewR = r();
        this.f101171s = viewR;
        if (viewR != null) {
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f101167o;
            if (wxRecyclerAdapter2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            c75.n0.Q(wxRecyclerAdapter2, viewR, 0, false, 4, null);
        }
        View viewQ = q();
        this.f101172t = viewQ;
        if (viewQ != null) {
            WxRecyclerAdapter wxRecyclerAdapter3 = this.f101167o;
            if (wxRecyclerAdapter3 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter3.K(viewQ, this.f101169q, false);
        }
        this.f101166n.setActionCallback(new d1(this));
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        int i16 = this.f101162g;
        h42.n nVarM3 = jzVar.M3(i16);
        if (nVarM3 != null) {
            nVarM3.d(recyclerView);
        }
        J();
        a20 a20Var = a20.f118939a;
        if (((Number) a20Var.x0().p()).intValue() == 1) {
            recyclerView.f((t42.l7) ((oh5.n) this.f101173u).getValue());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) c1VarA;
        al2 al2VarK3 = jzVar2.Y3() ? jzVar2.K3(i16) : jzVar2.J3();
        wi2.k kVar = (wi2.k) bv4.n0.c(wi2.k.class);
        int integer = al2VarK3.getInteger(5);
        boolean z16 = integer == 22 || integer == 26 || integer == 28 || integer == 30 || integer == 81 || integer == 138 || integer == 155;
        com.tencent.mm.sdk.platformtools.m2.j(this.f101164i, "needMarkRead:" + z16 + " commentScene:" + al2VarK3.getInteger(5) + " fromCommentScene:" + al2VarK3.getInteger(7), null);
        if (z16) {
            c75.o.b(recyclerView, new h1(this, al2VarK3, new f1(this, al2VarK3), new e1(this, al2VarK3, kVar), A()), i1.f101107d);
        } else if (((Number) a20Var.d0().p()).intValue() == 1) {
            u().f103194h.b(recyclerView, al2VarK3);
        } else {
            kVar.aa(recyclerView, al2VarK3);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ri2.j.f346352a.a(recyclerView, getClass().getSimpleName());
        }
    }

    public abstract String o(s65.q3 q3Var);

    public abstract View p();

    public View q() {
        return null;
    }

    public abstract View r();

    public abstract androidx.recyclerview.widget.m2 s();

    public abstract RecyclerView.LayoutManager t(Context context);

    public final t0 u() {
        t0 t0Var = this.f101168p;
        if (t0Var != null) {
            return t0Var;
        }
        kotlin.jvm.internal.o.o("present");
        throw null;
    }

    public View v() {
        return null;
    }

    public abstract CharSequence w(s65.q3 q3Var);

    public void x(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    public void y(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    public boolean z(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return false;
    }

    public /* synthetic */ j1(MMActivity mMActivity, int i16, int i17, boolean z16, int i18, boolean z17, int i19, kotlin.jvm.internal.i iVar) {
        this(mMActivity, i16, i17, (i19 & 8) != 0 ? false : z16, (i19 & 16) != 0 ? -1 : i18, (i19 & 32) != 0 ? false : z17);
    }
}
