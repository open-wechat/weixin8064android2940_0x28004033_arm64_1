package p62;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import x52.nl;

/* loaded from: classes3.dex */
public final class j3 implements u3 {

    /* renamed from: d, reason: collision with root package name */
    public final iv f324847d;

    /* renamed from: e, reason: collision with root package name */
    public final MMActivity f324848e;

    /* renamed from: f, reason: collision with root package name */
    public final t3 f324849f;

    /* renamed from: g, reason: collision with root package name */
    public final View f324850g;

    /* renamed from: h, reason: collision with root package name */
    public final String f324851h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f324852i;

    /* renamed from: m, reason: collision with root package name */
    public MMPAGView f324853m;

    /* renamed from: n, reason: collision with root package name */
    public e3 f324854n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f324855o;

    /* renamed from: p, reason: collision with root package name */
    public int f324856p;

    public j3(iv plugin, MMActivity activity, t3 t3Var, tb2.e eVar, View rootView) {
        kotlin.jvm.internal.o.g(plugin, "plugin");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f324847d = plugin;
        this.f324848e = activity;
        this.f324849f = t3Var;
        this.f324850g = rootView;
        this.f324851h = "CommonLuckyMoneyView_" + hashCode();
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ze();
        this.f324855o = true;
        md2.j4.f304079a.P("FinderLiveLuckyMoneyBubbleViewCallback");
    }

    public void a() {
        MMPAGView mMPAGView;
        MMPAGView mMPAGView2 = this.f324853m;
        boolean z16 = false;
        if (mMPAGView2 != null && mMPAGView2.f()) {
            z16 = true;
        }
        if (z16 && (mMPAGView = this.f324853m) != null) {
            mMPAGView.n();
        }
        MMPAGView mMPAGView3 = this.f324853m;
        if (mMPAGView3 != null) {
            mMPAGView3.i(this.f324854n);
        }
    }

    @Override // p62.u3
    public void b() {
        View view = this.f324850g;
        TextView textView = (TextView) view.findViewById(R.id.f40432c03);
        this.f324852i = textView;
        if (textView != null) {
            md2.k4.f304092a.a3(textView);
        }
        MMPAGView mMPAGView = (MMPAGView) view.findViewById(R.id.iy7);
        if (mMPAGView != null) {
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            mMPAGView.o(nl.f420402a.a(s65.x5.f352685l1));
        } else {
            mMPAGView = null;
        }
        this.f324853m = mMPAGView;
        e3 e3Var = new e3(this, this);
        this.f324854n = e3Var;
        MMPAGView mMPAGView2 = this.f324853m;
        if (mMPAGView2 != null) {
            mMPAGView2.a(e3Var);
        }
        MMPAGView mMPAGView3 = this.f324853m;
        if (mMPAGView3 != null) {
            mMPAGView3.setOnClickListener(new f3(this));
        }
        if (view != null) {
            view.setOnClickListener(new g3(this));
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(this.f324853m, "finder_live_red_packet");
        if (md2.k4.f304092a.A1()) {
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this.f324853m, 40, 25561);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this.f324853m, new h3(this));
    }

    @Override // p62.u3
    public void destroy() {
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f324848e;
    }

    @Override // p62.u3
    public View h() {
        return this.f324850g;
    }

    @Override // p62.u3
    public void k(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f324851h, "updateLuckyMoneyCount: count:" + i16 + ", currentCnt=" + this.f324856p + ", pagView:" + this.f324853m + ", isPagEnable:" + this.f324855o, null);
        a();
        if (i16 >= 1) {
            iv ivVar = this.f324847d;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            ld2.u.n(ivVar, kotlinx.coroutines.internal.b0.f293133a, null, new i3(i16, this, null), 2, null);
            return;
        }
        View view = this.f324850g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCommonLuckyMoneyBubbleViewCallback", "updateLuckyMoneyCount", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveCommonLuckyMoneyBubbleViewCallback", "updateLuckyMoneyCount", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // p62.u3
    public void release() {
        View view = this.f324850g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCommonLuckyMoneyBubbleViewCallback", "release", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveCommonLuckyMoneyBubbleViewCallback", "release", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        a();
    }
}
