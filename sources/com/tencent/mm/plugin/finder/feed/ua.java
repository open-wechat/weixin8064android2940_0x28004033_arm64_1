package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.storage.m20;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ua extends j1 implements s65.l1 {
    public final oh5.g A;
    public final oh5.g B;

    /* renamed from: v */
    public final View f103302v;

    /* renamed from: w */
    public final Fragment f103303w;

    /* renamed from: x */
    public final oh5.g f103304x;

    /* renamed from: y */
    public final jd0 f103305y;

    /* renamed from: z */
    public final oh5.g f103306z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua(MMActivity context, int i16, int i17, View parent, Fragment fragment) {
        super(context, 0, i16, false, i17, false, 32, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f103302v = parent;
        this.f103303w = fragment;
        ql2.b bVar = new ql2.b();
        a20 a20Var = a20.f118939a;
        bVar.f338002c = ((Number) ((o32.g) ((oh5.n) a20.f119097k8).getValue()).p()).intValue() == 0;
        bVar.f338000a = false;
        oh5.g gVarA = oh5.h.a(new ta(i16, i17));
        this.f103304x = gVarA;
        this.f103305y = new m20(context, bVar, i16, (xm2.j7) ((oh5.n) gVarA).getValue());
        this.f103306z = oh5.h.a(new ra(context));
        this.A = oh5.h.a(new ma(context));
        this.B = oh5.h.a(new sa(context));
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public float A() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.M8).getValue()).p()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026d  */
    @Override // com.tencent.mm.plugin.finder.feed.j1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D(androidx.recyclerview.widget.c2 r40, android.view.View r41, int r42) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 917
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ua.D(androidx.recyclerview.widget.c2, android.view.View, int):void");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean K(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        return holder.getItemViewType() == -7 || holder.getItemViewType() == -1;
    }

    @Override // s65.l1
    public boolean a(int i16, int i17, int i18, boolean z16, boolean z17) {
        return false;
    }

    @Override // s65.l1
    public void e(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderFollowFeedUIContract.ViewCallback", "[onOverStop]", null);
    }

    @Override // s65.l1
    public boolean f(int i16, int i17, int i18, boolean z16, boolean z17) {
        return false;
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public jd0 l() {
        return this.f103305y;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void n(ArrayList data) throws Resources.NotFoundException {
        MMProcessBar mMProcessBar;
        kotlin.jvm.internal.o.g(data, "data");
        super.n(data);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f101166n;
        MMActivity mMActivity = this.f101159d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.d0x, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout.setRefreshHeaderView(viewInflate);
        int dimension = (int) this.f103302v.getResources().getDimension(R.dimen.zi);
        int iFloatValue = (int) ((Number) ((oh5.n) this.B).getValue()).floatValue();
        this.f101166n.setLimitTopRequest(dimension - iFloatValue);
        this.f101166n.setRefreshTargetY(iFloatValue - dimension);
        this.f101166n.setDamping(1.7f);
        xm2.j7 j7Var = (xm2.j7) ((oh5.n) this.f103304x).getValue();
        if (j7Var != null) {
            j7Var.s0(mMActivity, null, new pa(this), true);
        }
        View viewG = g(R.id.m6h);
        ViewGroup.LayoutParams layoutParams = viewG != null ? viewG.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = ((Number) ((oh5.n) this.f103306z).getValue()).intValue() + ((Number) ((oh5.n) this.A).getValue()).intValue();
        }
        int color = mMActivity.getResources().getColor(R.color.u);
        View viewG2 = g(R.id.nuv);
        if (viewG2 != null) {
            viewG2.setBackgroundColor(color);
        }
        View viewG3 = g(R.id.ghf);
        if (viewG3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewG3, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFollowFeedUIContract$ViewCallback", "initView", "(Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewG3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewG3, "com/tencent/mm/plugin/finder/feed/FinderFollowFeedUIContract$ViewCallback", "initView", "(Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View f200111x = this.f101166n.getF200111x();
        if (f200111x == null || (mMProcessBar = (MMProcessBar) f200111x.findViewById(R.id.m6l)) == null) {
            return;
        }
        mMProcessBar.setBackgroundResource(R.drawable.avk);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        return new oa();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f103305y.d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View v() {
        return this.f103302v;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}
