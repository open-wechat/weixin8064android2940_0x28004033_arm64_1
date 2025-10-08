package ne2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.mk0;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.sj;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import md2.k4;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import wq4.gz3;
import wq4.jo1;
import wq4.sn1;

/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: n, reason: collision with root package name */
    public final le2.c f310731n;

    /* renamed from: o, reason: collision with root package name */
    public ConstraintLayout f310732o;

    /* renamed from: p, reason: collision with root package name */
    public View f310733p;

    /* renamed from: q, reason: collision with root package name */
    public MaxHeightWxRecyclerView f310734q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.wish.view.w f310735r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f310736s;

    /* renamed from: t, reason: collision with root package name */
    public View f310737t;

    /* renamed from: u, reason: collision with root package name */
    public View f310738u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, y owner, le2.b serviceLive, le2.c viewEvent) {
        super(context, owner, false);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(serviceLive, "serviceLive");
        kotlin.jvm.internal.o.g(viewEvent, "viewEvent");
        this.f310731n = viewEvent;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View c() {
        TextView textView = new TextView(this.f111732d);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.f36137vo));
        sj.a(textView);
        textView.setText(textView.getContext().getString(R.string.dkb));
        return textView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.anp;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.pn7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f310734q = (MaxHeightWxRecyclerView) viewFindViewById;
        View viewInflate = ad.b(this.f111732d).inflate(R.layout.anq, (ViewGroup) null, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f310733p = viewInflate;
        View viewFindViewById2 = viewInflate.findViewById(R.id.frh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f310732o = (ConstraintLayout) viewFindViewById2;
        View view = this.f310733p;
        if (view == null) {
            kotlin.jvm.internal.o.o("wishHeaderView");
            throw null;
        }
        View viewFindViewById3 = view.findViewById(R.id.f43846pk1);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f310736s = (TextView) viewFindViewById3;
        View view2 = this.f310733p;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("wishHeaderView");
            throw null;
        }
        View viewFindViewById4 = view2.findViewById(R.id.frj);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f310737t = viewFindViewById4;
        View view3 = this.f310733p;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("wishHeaderView");
            throw null;
        }
        View viewFindViewById5 = view3.findViewById(R.id.fre);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        View view4 = this.f310733p;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("wishHeaderView");
            throw null;
        }
        View viewFindViewById6 = view4.findViewById(R.id.frd);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f310738u = viewFindViewById6;
        if (this.f310735r == null) {
            this.f310735r = new com.tencent.mm.plugin.finder.live.wish.view.w();
        }
        com.tencent.mm.plugin.finder.live.wish.view.w wVar = this.f310735r;
        if (wVar != null) {
            MaxHeightWxRecyclerView maxHeightWxRecyclerView = this.f310734q;
            if (maxHeightWxRecyclerView == null) {
                kotlin.jvm.internal.o.o("contentRv");
                throw null;
            }
            View view5 = this.f310733p;
            if (view5 != null) {
                wVar.f(maxHeightWxRecyclerView, view5, null, new b(this));
            } else {
                kotlin.jvm.internal.o.o("wishHeaderView");
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Throwable {
        Throwable th6;
        Object next;
        Iterator it;
        Context context;
        int i16;
        int i17;
        char c16;
        char c17;
        jo1 jo1Var;
        sn1 sn1Var = (sn1) obj;
        m2.j("WishAnchorPanelWidget", "onChanged: " + sn1Var, null);
        if (sn1Var != null) {
            ConstraintLayout constraintLayout = this.f310732o;
            if (constraintLayout == null) {
                kotlin.jvm.internal.o.o("giftPanelLayout");
                throw null;
            }
            constraintLayout.removeAllViews();
            ?? r66 = 0;
            if (sn1Var.getLong(3) >= sn1Var.getLong(2)) {
                v("", "");
                View view = this.f310738u;
                if (view == null) {
                    kotlin.jvm.internal.o.o("allFinishGroup");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f310737t;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("sumValueGroup");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (sn1Var.getLong(2) == 0) {
                    ConstraintLayout constraintLayout2 = this.f310732o;
                    if (constraintLayout2 == null) {
                        kotlin.jvm.internal.o.o("giftPanelLayout");
                        throw null;
                    }
                    constraintLayout2.setVisibility(8);
                    View view3 = this.f310737t;
                    if (view3 == null) {
                        kotlin.jvm.internal.o.o("sumValueGroup");
                        throw null;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view4 = this.f310738u;
                    if (view4 == null) {
                        kotlin.jvm.internal.o.o("allFinishGroup");
                        throw null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                View view5 = this.f310738u;
                if (view5 == null) {
                    kotlin.jvm.internal.o.o("allFinishGroup");
                    throw null;
                }
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view6 = this.f310737t;
                if (view6 == null) {
                    kotlin.jvm.internal.o.o("sumValueGroup");
                    throw null;
                }
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/wish/widget/WishAnchorPanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ConstraintLayout constraintLayout3 = this.f310732o;
                if (constraintLayout3 == null) {
                    kotlin.jvm.internal.o.o("giftPanelLayout");
                    throw null;
                }
                constraintLayout3.setVisibility(0);
            }
            Context context2 = this.f111732d;
            String string = context2.getResources().getString(R.string.ekt);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            this.f111735g.d(string);
            int i18 = 1;
            LinkedList list = sn1Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getWish_list(...)");
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                jo1 jo1Var2 = (jo1) ((gz3) next).getCustom(0);
                if (ah0.v.y(jo1Var2 != null ? jo1Var2.getInteger(12) : 0, 8)) {
                    break;
                }
            }
            boolean z16 = next != null;
            LinkedList list2 = sn1Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getWish_list(...)");
            Iterator it6 = list2.iterator();
            int i19 = 0;
            while (it6.hasNext()) {
                gz3 gz3Var = (gz3) it6.next();
                long j16 = gz3Var.getLong(i18);
                jo1 jo1Var3 = (jo1) gz3Var.getCustom(r66);
                int i26 = i19 + ((int) (j16 * ((long) (jo1Var3 != null ? jo1Var3.getFloat(9) : 0.0f))));
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
                ConstraintLayout constraintLayout4 = this.f310732o;
                if (constraintLayout4 == null) {
                    kotlin.jvm.internal.o.o("giftPanelLayout");
                    throw null;
                }
                View viewInflate = layoutInflaterFrom.inflate(R.layout.ann, constraintLayout4, (boolean) r66);
                ImageView giftView = (ImageView) viewInflate.findViewById(R.id.f0o);
                TextView textView = (TextView) viewInflate.findViewById(R.id.f41198f11);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.pn8);
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.f43867pn4);
                TextView textView4 = (TextView) viewInflate.findViewById(R.id.mlf);
                View tagView = viewInflate.findViewById(R.id.f3g);
                viewInflate.setId(gz3Var.hashCode());
                jo1 jo1Var4 = (jo1) gz3Var.getCustom(r66);
                if (jo1Var4 != null) {
                    it = it6;
                    context = context2;
                    i16 = i26;
                    gj0.c cVarA = new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(jo1Var4.getString(2), f40.f119622f));
                    kotlin.jvm.internal.o.f(giftView, "giftView");
                    ((gj0.b) cVarA).c(giftView);
                    i17 = 8;
                    textView.setText(jo1Var4.getString(8));
                } else {
                    it = it6;
                    context = context2;
                    i16 = i26;
                    i17 = 8;
                }
                textView4.setVisibility(i17);
                textView2.setText("/" + gz3Var.getLong(1));
                long j17 = gz3Var.getLong(2);
                textView3.setText(j17 > 1000000 ? "100\u4e07+" : String.valueOf(j17));
                k4 k4Var = k4.f304092a;
                kotlin.jvm.internal.o.f(tagView, "tagView");
                r66 = 0;
                jo1 jo1Var5 = (jo1) gz3Var.getCustom(0);
                k4Var.P2(tagView, jo1Var5 != null ? z52.h.J1.b(jo1Var5) : null);
                if (!z16 || (jo1Var = (jo1) gz3Var.getCustom(0)) == null) {
                    c16 = '\f';
                    c17 = '\b';
                } else {
                    c16 = '\f';
                    c17 = '\b';
                    if (ah0.v.y(jo1Var.getInteger(12), 8)) {
                        textView4.setVisibility(0);
                    } else {
                        textView4.setVisibility(4);
                    }
                }
                ConstraintLayout constraintLayout5 = this.f310732o;
                if (constraintLayout5 == null) {
                    kotlin.jvm.internal.o.o("giftPanelLayout");
                    throw null;
                }
                constraintLayout5.addView(viewInflate);
                i18 = 1;
                context2 = context;
                i19 = i16;
                it6 = it;
            }
            th6 = null;
            TextView textView5 = this.f310736s;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("sumValueText");
                throw null;
            }
            textView5.setText(String.valueOf(i19));
        } else {
            th6 = null;
        }
        ConstraintLayout constraintLayout6 = this.f310732o;
        if (constraintLayout6 != null) {
            x(constraintLayout6);
        } else {
            kotlin.jvm.internal.o.o("giftPanelLayout");
            throw th6;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        com.tencent.mm.plugin.finder.live.wish.view.w wVar = this.f310735r;
        if (wVar != null) {
            wVar.h();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void t() {
        a();
        mk0 mk0Var = (mk0) this.f310731n;
        mk0Var.u1().B();
        p pVarU1 = mk0Var.u1();
        sn1 sn1Var = (sn1) ((c) ((oh5.n) mk0Var.f107452r).getValue()).w().getValue();
        pVarU1.C(sn1Var != null ? sn1Var.getList(1) : null);
        mk0Var.u1().u();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        com.tencent.mm.plugin.finder.live.wish.view.w wVar = this.f310735r;
        if (wVar != null) {
            wVar.f113900q.alive();
        }
        com.tencent.mm.plugin.finder.live.wish.view.w wVar2 = this.f310735r;
        if (wVar2 != null) {
            wVar2.k(this.f310729m);
        }
        super.u();
    }
}
