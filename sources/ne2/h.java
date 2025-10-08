package ne2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.gz3;
import wq4.sn1;

/* loaded from: classes.dex */
public final class h extends a {

    /* renamed from: n */
    public final le2.c f310747n;

    /* renamed from: o */
    public ConstraintLayout f310748o;

    /* renamed from: p */
    public com.tencent.mm.plugin.finder.live.wish.view.w f310749p;

    /* renamed from: q */
    public MaxHeightWxRecyclerView f310750q;

    /* renamed from: r */
    public View f310751r;

    /* renamed from: s */
    public View f310752s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, y owner, le2.b serviceLive, le2.c viewEvent) {
        View view;
        super(context, owner, false);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(serviceLive, "serviceLive");
        kotlin.jvm.internal.o.g(viewEvent, "viewEvent");
        this.f310747n = viewEvent;
        if (context.getResources().getConfiguration().orientation == 2) {
            w52.g gVar = this.f111735g;
            View viewFindViewById = (gVar == null || (view = gVar.f389043d) == null) ? null : view.findViewById(R.id.f6b);
            if (viewFindViewById != null) {
                viewFindViewById.setRotation(0.0f);
            }
        }
        View viewFindViewById2 = this.f111735g.f389042c.b().getDecorView().findViewById(R.id.jhc);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setImportantForAccessibility(2);
        }
        View viewFindViewById3 = this.f111735g.f389043d.findViewById(R.id.f6b);
        if (viewFindViewById3 == null) {
            return;
        }
        viewFindViewById3.setContentDescription(context.getString(R.string.ekn));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.ao0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.ekm);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.pn7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f310750q = (MaxHeightWxRecyclerView) viewFindViewById;
        View viewInflate = ad.b(this.f111732d).inflate(R.layout.b1j, (ViewGroup) null, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f310751r = viewInflate;
        View viewFindViewById2 = viewInflate.findViewById(R.id.frh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f310748o = (ConstraintLayout) viewFindViewById2;
        View view = this.f310751r;
        if (view == null) {
            kotlin.jvm.internal.o.o("wishHeaderView");
            throw null;
        }
        View viewFindViewById3 = view.findViewById(R.id.fri);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f310752s = viewFindViewById3;
        if (this.f310749p == null) {
            this.f310749p = new com.tencent.mm.plugin.finder.live.wish.view.w();
        }
        ViewStub viewStub = (ViewStub) rootView.findViewById(R.id.f3v);
        View viewInflate2 = viewStub != null ? viewStub.inflate() : null;
        com.tencent.mm.plugin.finder.live.wish.view.w wVar = this.f310749p;
        if (wVar != null) {
            MaxHeightWxRecyclerView maxHeightWxRecyclerView = this.f310750q;
            if (maxHeightWxRecyclerView == null) {
                kotlin.jvm.internal.o.o("contentRv");
                throw null;
            }
            View view2 = this.f310751r;
            if (view2 != null) {
                wVar.f(maxHeightWxRecyclerView, view2, viewInflate2, new g(this));
            } else {
                kotlin.jvm.internal.o.o("wishHeaderView");
                throw null;
            }
        }
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        sn1 sn1Var = (sn1) obj;
        m2.j("WishAudiencePanelWidget", "onChanged: " + sn1Var, null);
        if (sn1Var != null) {
            ConstraintLayout constraintLayout = this.f310748o;
            if (constraintLayout == null) {
                kotlin.jvm.internal.o.o("giftPanelLayout");
                throw null;
            }
            constraintLayout.removeAllViews();
            LinkedList list = sn1Var.getList(1);
            if (list == null || list.isEmpty()) {
                ConstraintLayout constraintLayout2 = this.f310748o;
                if (constraintLayout2 == null) {
                    kotlin.jvm.internal.o.o("giftPanelLayout");
                    throw null;
                }
                constraintLayout2.setVisibility(8);
                View view = this.f310752s;
                if (view == null) {
                    kotlin.jvm.internal.o.o("subTitleView");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/wish/widget/WishAudiencePanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/wish/widget/WishAudiencePanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                LinkedList<gz3> list2 = sn1Var.getList(1);
                kotlin.jvm.internal.o.f(list2, "getWish_list(...)");
                for (gz3 gz3Var : list2) {
                    kotlin.jvm.internal.o.d(gz3Var);
                    e eVar = new e(this, gz3Var, new f(this, sn1Var));
                    ConstraintLayout constraintLayout3 = this.f310748o;
                    if (constraintLayout3 == null) {
                        kotlin.jvm.internal.o.o("giftPanelLayout");
                        throw null;
                    }
                    View rootView = eVar.f310742c;
                    kotlin.jvm.internal.o.f(rootView, "rootView");
                    constraintLayout3.addView(rootView);
                }
                ConstraintLayout constraintLayout4 = this.f310748o;
                if (constraintLayout4 == null) {
                    kotlin.jvm.internal.o.o("giftPanelLayout");
                    throw null;
                }
                constraintLayout4.setVisibility(0);
                View view2 = this.f310752s;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("subTitleView");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/wish/widget/WishAudiencePanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/wish/widget/WishAudiencePanelWidget", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveGetRewardWishListResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        ConstraintLayout constraintLayout5 = this.f310748o;
        if (constraintLayout5 == null) {
            kotlin.jvm.internal.o.o("giftPanelLayout");
            throw null;
        }
        x(constraintLayout5);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        com.tencent.mm.plugin.finder.live.wish.view.w wVar = this.f310749p;
        if (wVar != null) {
            wVar.h();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        com.tencent.mm.plugin.finder.live.wish.view.w wVar = this.f310749p;
        if (wVar != null) {
            wVar.f113900q.alive();
        }
        com.tencent.mm.plugin.finder.live.wish.view.w wVar2 = this.f310749p;
        if (wVar2 != null) {
            wVar2.k(this.f310729m);
        }
        super.u();
    }
}
