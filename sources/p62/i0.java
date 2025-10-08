package p62;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import x52.nl;

/* loaded from: classes3.dex */
public final class i0 extends g62.a implements u3 {

    /* renamed from: g, reason: collision with root package name */
    public final iv f324814g;

    /* renamed from: h, reason: collision with root package name */
    public final MMActivity f324815h;

    /* renamed from: i, reason: collision with root package name */
    public final t3 f324816i;

    /* renamed from: m, reason: collision with root package name */
    public final String f324817m;

    /* renamed from: n, reason: collision with root package name */
    public c0 f324818n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f324819o;

    /* renamed from: p, reason: collision with root package name */
    public int f324820p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f324821q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(iv plugin, MMActivity activity, t3 t3Var, tb2.e eVar, View rootView, FrameBubbleContentLayout frameBubbleContentLayout) {
        super(rootView, frameBubbleContentLayout);
        kotlin.jvm.internal.o.g(plugin, "plugin");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f324814g = plugin;
        this.f324815h = activity;
        this.f324816i = t3Var;
        this.f324817m = "AnchorLuckyMoneyView_" + hashCode();
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ze();
        this.f324819o = true;
        md2.j4.f304079a.P("FinderLiveAnchorLuckyMoneyBubbleViewCallback");
    }

    public void A() {
        MMPAGView mMPAGViewZ;
        MMPAGView mMPAGViewZ2 = z();
        boolean z16 = false;
        if (mMPAGViewZ2 != null && mMPAGViewZ2.f()) {
            z16 = true;
        }
        if (z16 && (mMPAGViewZ = z()) != null) {
            mMPAGViewZ.n();
        }
        MMPAGView mMPAGViewZ3 = z();
        if (mMPAGViewZ3 != null) {
            mMPAGViewZ3.i(this.f324818n);
        }
    }

    @Override // p62.u3
    public void b() {
        TextView textViewY = y();
        if (textViewY != null) {
            md2.k4.f304092a.a3(textViewY);
        }
        this.f324818n = new c0(this, this);
        MMPAGView mMPAGViewZ = z();
        if (mMPAGViewZ != null) {
            mMPAGViewZ.a(this.f324818n);
        }
        View viewQ = q();
        if (viewQ != null) {
            viewQ.setOnClickListener(new e0(this));
        }
        View viewX = x();
        if (viewX != null) {
            viewX.setOnClickListener(new f0(this));
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(z(), "finder_live_red_packet");
        if (!md2.k4.f304092a.A1()) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(z(), 40, 25561);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(z(), new g0(this));
        }
        View viewX2 = x();
        if (viewX2 != null) {
            viewX2.setContentDescription(this.f324815h.getString(R.string.dsl));
        }
        this.f324821q = true;
    }

    @Override // p62.u3
    public void destroy() {
    }

    @Override // g62.h
    public void g(Bundle bundle) {
        w(bundle);
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f324815h;
    }

    @Override // g62.h
    public Bundle j() {
        MMPAGView mMPAGViewZ = z();
        if (mMPAGViewZ != null) {
            mMPAGViewZ.setProgress(0.5d);
        }
        A();
        return null;
    }

    @Override // p62.u3
    public void k(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f324817m, "updateLuckyMoneyCount: count:" + i16 + ", currentCnt=" + this.f324820p + ", pagView:" + z() + ", isPagEnable:" + this.f324819o, null);
        if (i16 >= 1) {
            iv ivVar = this.f324814g;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            ld2.u.n(ivVar, kotlinx.coroutines.internal.b0.f293133a, null, new h0(this, i16, null), 2, null);
            return;
        }
        View viewQ = q();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewQ, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAnchorLuckyMoneyBubbleViewCallback", "updateLuckyMoneyCount", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewQ.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewQ, "com/tencent/mm/plugin/finder/live/component/FinderLiveAnchorLuckyMoneyBubbleViewCallback", "updateLuckyMoneyCount", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        u();
    }

    @Override // g62.h
    public void o(Bundle bundle) {
        w(bundle);
    }

    @Override // g62.a
    public String r() {
        return this.f324817m;
    }

    @Override // p62.u3
    public void release() {
        this.f324821q = false;
        View viewQ = q();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewQ, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAnchorLuckyMoneyBubbleViewCallback", "release", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewQ.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewQ, "com/tencent/mm/plugin/finder/live/component/FinderLiveAnchorLuckyMoneyBubbleViewCallback", "release", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        A();
        u();
    }

    public final void w(Bundle bundle) {
        if (this.f324821q) {
            k(this.f324820p);
            View viewX = x();
            if (viewX != null) {
                viewX.setOnClickListener(new d0(this));
            }
            View viewX2 = x();
            if (viewX2 == null) {
                return;
            }
            viewX2.setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dsl));
        }
    }

    public final View x() {
        View viewP = p(R.id.agx);
        if (viewP instanceof View) {
            return viewP;
        }
        return null;
    }

    public final TextView y() {
        View viewP = p(R.id.f40432c03);
        if (viewP instanceof TextView) {
            return (TextView) viewP;
        }
        return null;
    }

    public final MMPAGView z() {
        View viewP = p(R.id.iy7);
        MMPAGView mMPAGView = viewP instanceof MMPAGView ? (MMPAGView) viewP : null;
        if (mMPAGView == null) {
            return null;
        }
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(nl.f420402a.a(s65.x5.f352691p1));
        return mMPAGView;
    }
}
