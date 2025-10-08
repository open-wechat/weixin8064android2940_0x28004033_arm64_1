package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileFeedUIC f117017d;

    /* renamed from: e */
    public final /* synthetic */ l4 f117018e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(FinderProfileFeedUIC finderProfileFeedUIC, l4 l4Var) {
        super(0);
        this.f117017d = finderProfileFeedUIC;
        this.f117018e = l4Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        View view2;
        View view3;
        View view4;
        StringBuilder sb6 = new StringBuilder("[updateState] state=");
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117017d;
        sb6.append(finderProfileFeedUIC.getFeedLoader().getState());
        sb6.append(" cachedState=");
        sb6.append(finderProfileFeedUIC.getFeedLoader().getCachedState());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileFeedUIC", sb6.toString(), null);
        View view5 = finderProfileFeedUIC.f116521u;
        int height = 0;
        if (view5 != null) {
            view5.setOnClickListener(null);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view5, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        AppCompatActivity activity = finderProfileFeedUIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        if (((FinderProfileUiStyleUIC) zVar.a(activity).a(FinderProfileUiStyleUIC.class)).o1()) {
            FrameLayout frameLayout = finderProfileFeedUIC.f116522v;
            if (frameLayout != null) {
                frameLayout.setBackgroundResource(R.color.a9e);
            }
        } else {
            FrameLayout frameLayout2 = finderProfileFeedUIC.f116522v;
            if (frameLayout2 != null) {
                frameLayout2.setBackgroundResource(R.color.f);
            }
        }
        if (finderProfileFeedUIC.getFeedLoader().getCachedState() == FinderProfileFeedLoader.CacheState.NO_CACHE) {
            int i16 = j4.f116985a[finderProfileFeedUIC.getFeedLoader().getState().ordinal()];
            if (i16 == 1) {
                View view6 = finderProfileFeedUIC.f116521u;
                if (view6 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view6, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    finderProfileFeedUIC.getUiBinding().f429125i.setVisibility(8);
                    finderProfileFeedUIC.getUiBinding().f429118b.setVisibility(8);
                    finderProfileFeedUIC.getUiBinding().f429127k.setVisibility(8);
                    finderProfileFeedUIC.getUiBinding().f429124h.setVisibility(0);
                    finderProfileFeedUIC.getUiBinding().f429126j.setVisibility(8);
                }
            } else if (i16 == 2) {
                View view7 = finderProfileFeedUIC.f116521u;
                if (view7 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view7, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view7.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view7, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    finderProfileFeedUIC.getUiBinding().f429125i.setVisibility(0);
                    finderProfileFeedUIC.getUiBinding().f429118b.setVisibility(8);
                    finderProfileFeedUIC.getUiBinding().f429127k.setVisibility(8);
                    finderProfileFeedUIC.getUiBinding().f429124h.setVisibility(8);
                    if (finderProfileFeedUIC.isSelfFlag()) {
                        RelativeLayout relativeLayout = finderProfileFeedUIC.getUiBinding().f429126j;
                        relativeLayout.setVisibility(0);
                        if (!((fk2.f3) bv4.n0.c(fk2.f3.class)).f230321o && finderProfileFeedUIC.getFeedLoader().getSize() == 0) {
                            ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230322p = false;
                            ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230321o = true;
                            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                            Context context = relativeLayout.getContext();
                            kotlin.jvm.internal.o.f(context, "getContext(...)");
                            f3Var.Af(context, false, false);
                        }
                        relativeLayout.setOnClickListener(new h4(finderProfileFeedUIC));
                        finderProfileFeedUIC.getUiBinding().f429125i.setVisibility(8);
                    } else {
                        finderProfileFeedUIC.getUiBinding().f429126j.setVisibility(8);
                        finderProfileFeedUIC.getUiBinding().f429125i.setVisibility(0);
                    }
                }
            } else if (i16 == 3 && (view4 = finderProfileFeedUIC.f116521u) != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                finderProfileFeedUIC.getUiBinding().f429125i.setVisibility(8);
                finderProfileFeedUIC.getUiBinding().f429118b.setVisibility(8);
                finderProfileFeedUIC.getUiBinding().f429127k.setVisibility(0);
                finderProfileFeedUIC.getUiBinding().f429124h.setVisibility(8);
                finderProfileFeedUIC.getUiBinding().f429126j.setVisibility(8);
                view4.setOnClickListener(new i4(finderProfileFeedUIC, this.f117018e));
            }
            AppCompatActivity activity2 = finderProfileFeedUIC.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            if (((FinderProfileUiStyleUIC) zVar.a(activity2).a(FinderProfileUiStyleUIC.class)).o1()) {
                FrameLayout frameLayout3 = finderProfileFeedUIC.f116522v;
                if (frameLayout3 != null) {
                    frameLayout3.setBackgroundResource(R.color.a9e);
                }
            } else {
                FrameLayout frameLayout4 = finderProfileFeedUIC.f116522v;
                if (frameLayout4 != null) {
                    frameLayout4.setBackgroundResource(R.color.f);
                }
            }
        }
        int i17 = j4.f116985a[finderProfileFeedUIC.getFeedLoader().getState().ordinal()];
        if (i17 == 2) {
            pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
            WxRecyclerView recyclerView = finderProfileFeedUIC.getRecyclerView();
            yc2.u1 u1Var = yc2.u1.f434586f;
            yc2.m1 m1Var = yc2.m1.f434097d;
            ((yc2.h0) qaVar).Ta(recyclerView, u1Var, "temp_5", yc2.w.f434645g, finderProfileFeedUIC.getFromFeedType(), finderProfileFeedUIC.getFromFeedId(), finderProfileFeedUIC.getFromCommentScene());
        } else if (i17 == 4) {
            View view8 = finderProfileFeedUIC.f116521u;
            if (view8 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view8, arrayList5.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                finderProfileFeedUIC.getUiBinding().f429125i.setVisibility(8);
                finderProfileFeedUIC.getUiBinding().f429118b.setVisibility(0);
                finderProfileFeedUIC.getUiBinding().f429127k.setVisibility(8);
                finderProfileFeedUIC.getUiBinding().f429124h.setVisibility(8);
                finderProfileFeedUIC.getUiBinding().f429126j.setVisibility(8);
            }
            AppCompatActivity activity3 = finderProfileFeedUIC.getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            if (((FinderProfileUiStyleUIC) zVar.a(activity3).a(FinderProfileUiStyleUIC.class)).o1()) {
                FrameLayout frameLayout5 = finderProfileFeedUIC.f116522v;
                if (frameLayout5 != null) {
                    frameLayout5.setBackgroundResource(R.color.a9e);
                }
            } else {
                FrameLayout frameLayout6 = finderProfileFeedUIC.f116522v;
                if (frameLayout6 != null) {
                    frameLayout6.setBackgroundResource(R.color.f);
                }
            }
        } else if (i17 == 5 && (view3 = finderProfileFeedUIC.f116521u) != null) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileFeedUIC$ViewActionCallback$updateState$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderProfileFeedUIC.getUiBinding().f429125i.setVisibility(8);
            finderProfileFeedUIC.getUiBinding().f429118b.setVisibility(0);
            finderProfileFeedUIC.getUiBinding().f429119c.setText(finderProfileFeedUIC.getActivity().getString(R.string.eya));
            finderProfileFeedUIC.getUiBinding().f429127k.setVisibility(8);
            finderProfileFeedUIC.getUiBinding().f429124h.setVisibility(8);
            finderProfileFeedUIC.getUiBinding().f429126j.setVisibility(8);
        }
        View view9 = finderProfileFeedUIC.f116521u;
        if (view9 != null && view9.getVisibility() == 0) {
            com.tencent.mm.plugin.finder.profile.filter.q qVar = finderProfileFeedUIC.f116524x;
            if ((qVar == null || (view2 = qVar.getView()) == null || view2.getVisibility() != 0) ? false : true) {
                View view10 = finderProfileFeedUIC.f116521u;
                Object layoutParams = view10 != null ? view10.getLayoutParams() : null;
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    com.tencent.mm.plugin.finder.profile.filter.q qVar2 = finderProfileFeedUIC.f116524x;
                    if (qVar2 != null && (view = qVar2.getView()) != null) {
                        height = view.getHeight();
                    }
                    layoutParams2.topMargin = height;
                    View view11 = finderProfileFeedUIC.f116521u;
                    if (view11 != null) {
                        view11.setLayoutParams(layoutParams2);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
