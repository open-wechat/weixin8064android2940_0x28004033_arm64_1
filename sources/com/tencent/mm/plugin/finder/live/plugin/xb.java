package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderMaxSizeLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.List;

/* loaded from: classes3.dex */
public final class xb extends i implements f62.b {
    public static final oh5.g B;
    public boolean A;

    /* renamed from: p */
    public final aj0.c f108970p;

    /* renamed from: q */
    public String f108971q;

    /* renamed from: r */
    public boolean f108972r;

    /* renamed from: s */
    public boolean f108973s;

    /* renamed from: t */
    public final oh5.g f108974t;

    /* renamed from: u */
    public final oh5.g f108975u;

    /* renamed from: v */
    public final oh5.g f108976v;

    /* renamed from: w */
    public WxRecyclerAdapter f108977w;

    /* renamed from: x */
    public final oh5.g f108978x;

    /* renamed from: y */
    public final oh5.g f108979y;

    /* renamed from: z */
    public final oh5.g f108980z;

    static {
        new nb(null);
        B = oh5.h.a(mb.f107424d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(ViewGroup root, aj0.c statusMonitor) {
        int i16;
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108970p = statusMonitor;
        this.f108971q = "";
        this.f108974t = oh5.h.a(new sb(this));
        this.f108975u = oh5.h.a(new wb(this));
        this.f108976v = oh5.h.a(new pb(root, this));
        this.f108978x = oh5.h.a(new tb(root, this));
        this.f108979y = oh5.h.a(new qb(root, this));
        this.f108980z = oh5.h.a(new ub(this));
        this.A = true;
        if (v0()) {
            i16 = (int) (com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * 0.22d);
            com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        } else {
            i16 = (int) (com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * 0.25d);
            com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        FinderMaxSizeLayout finderMaxSizeLayout = (FinderMaxSizeLayout) root.findViewById(R.id.awg);
        finderMaxSizeLayout.b(i16, false);
        finderMaxSizeLayout.setForbidHorizontalScroll(true);
        WxRecyclerView wxRecyclerViewS1 = s1();
        wxRecyclerViewS1.setLayoutManager(new FinderLiveBoxCommentPlugin$2$1(wxRecyclerViewS1.getRootView().getContext()));
        wxRecyclerViewS1.N(new lb(root));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (ob.f107711a[status.ordinal()] == 1) {
            this.A = !(bundle != null ? bundle.getBoolean("PARAM_IS_ENTERING_COMMENT") : false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBoxCommentPlugin", "unMount " + hashCode() + " commentListVisible:" + this.f108973s, null);
        y1(false);
        x1("");
        this.A = true;
        ViewTreeObserver viewTreeObserver = s1().getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ((oh5.n) this.f108974t).getValue());
        }
        s1().U0((vb) ((oh5.n) this.f108975u).getValue());
        com.tencent.mm.sdk.platformtools.m2.j("BoxCommentListPresenter", "isFinished:" + u1().f316879b.Z0(), null);
    }

    @Override // f62.b
    public View W() {
        return this.f3734d;
    }

    @Override // f62.b
    public void i(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return v0() || this.A;
    }

    public final WxRecyclerView s1() {
        Object value = this.f108976v.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRecyclerView) value;
    }

    public final int t1() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f108977w;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter.getItemCount();
        }
        return 0;
    }

    public final o62.y u1() {
        return (o62.y) ((oh5.n) this.f108978x).getValue();
    }

    @Override // f62.b
    public void v(int i16) {
        ((FinderMaxSizeLayout) this.f3734d.findViewById(R.id.awg)).b(i16, false);
    }

    public final void v1() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBoxCommentPlugin", "pauseBoxComment " + hashCode() + " id:" + this.f108971q, null);
        ViewTreeObserver viewTreeObserver = s1().getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ((oh5.n) this.f108974t).getValue());
        }
        s1().U0((vb) ((oh5.n) this.f108975u).getValue());
        y1(false);
    }

    public final void w1(String prefix, yd2.t notifyMsg) {
        yd2.c cVar;
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(notifyMsg, "notifyMsg");
        if (md2.j4.f304079a.E()) {
            StringBuilder sb6 = new StringBuilder(prefix.concat(":"));
            WxRecyclerAdapter wxRecyclerAdapter = this.f108977w;
            List data = wxRecyclerAdapter != null ? wxRecyclerAdapter.getData() : null;
            int i16 = notifyMsg.f434961a;
            int i17 = notifyMsg.f434962b + i16;
            while (i16 < i17) {
                StringBuilder sb7 = new StringBuilder("[");
                sb7.append(i16);
                sb7.append(',');
                sb7.append((data == null || (cVar = (yd2.c) ph5.n0.Y(data, i16)) == null) ? null : cVar.g());
                sb7.append(']');
                sb6.append(sb7.toString());
                i16++;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBoxCommentPlugin", String.valueOf(sb6), null);
        }
    }

    public final void x1(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (!kotlin.jvm.internal.o.b(value, this.f108971q)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBoxCommentPlugin", "attachBoxId from:" + this.f108971q + " to " + value, null);
        }
        this.f108971q = value;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBoxCommentPlugin", "mount " + hashCode(), null);
    }

    public final void y1(boolean z16) {
        WxRecyclerAdapter wxRecyclerAdapter;
        if (z16 != this.f108973s) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBoxCommentPlugin", "commentListVisible " + hashCode() + " from " + this.f108973s + " to " + z16, null);
            if (z16) {
                o62.y yVarU1 = u1();
                StringBuilder sb6 = new StringBuilder("notifyAllData commentListVisible:");
                xb xbVar = yVarU1.f316879b;
                sb6.append(xbVar.f108973s);
                sb6.append(" size:");
                sb6.append(xbVar.t1());
                com.tencent.mm.sdk.platformtools.m2.j("BoxCommentListPresenter", sb6.toString(), null);
                if (xbVar.f108973s && (wxRecyclerAdapter = xbVar.f108977w) != null) {
                    wxRecyclerAdapter.notifyDataSetChanged();
                }
                o62.y yVarU12 = u1();
                int iT1 = t1();
                if (iT1 > 0) {
                    yVarU12.f316879b.s1().post(new o62.x(yVarU12, iT1));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("BoxCommentListPresenter", "[updateMessagesOnViewAttach] curVisiableFirstPosition:" + ((zd2.e0) yVarU12.b(zd2.e0.class)).f443736o, null);
                }
            } else {
                o62.y yVarU13 = u1();
                xb xbVar2 = yVarU13.f316879b;
                if (xbVar2.u1().f316880c > 0) {
                    RecyclerView.LayoutManager layoutManager = xbVar2.s1().getLayoutManager();
                    kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    ((zd2.e0) yVarU13.b(zd2.e0.class)).f443736o = linearLayoutManager.y();
                    linearLayoutManager.w();
                    ((zd2.e0) yVarU13.b(zd2.e0.class)).J3(((zd2.e0) yVarU13.b(zd2.e0.class)).f443736o == xbVar2.t1() - 1);
                    zd2.e0 e0Var = (zd2.e0) yVarU13.b(zd2.e0.class);
                    long j16 = ((zd2.e0) yVarU13.b(zd2.e0.class)).f443738q;
                    long j17 = xbVar2.u1().f316880c;
                    if (j16 < j17) {
                        j16 = j17;
                    }
                    e0Var.f443738q = j16;
                }
            }
        }
        this.f108973s = z16;
    }

    public final void z1(boolean z16) {
        if (z16 != this.f108972r) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveBoxCommentPlugin", "isFirstPageCommentData from " + this.f108972r + " to " + z16, null);
        }
        this.f108972r = z16;
    }
}
