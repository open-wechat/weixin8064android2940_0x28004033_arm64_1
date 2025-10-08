package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderHomeTabMoreInterestDividerBubbleView;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class kr extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public int f126916d;

    /* renamed from: e, reason: collision with root package name */
    public int f126917e;

    /* renamed from: f, reason: collision with root package name */
    public t52.c f126918f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.view.r9 f126919g;

    /* renamed from: h, reason: collision with root package name */
    public androidx.recyclerview.widget.t2 f126920h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126916d = -1;
        this.f126917e = -1;
        AppCompatActivity activity2 = getActivity();
        MMFragmentActivity mMFragmentActivity = activity2 instanceof MMFragmentActivity ? (MMFragmentActivity) activity2 : null;
        if (mMFragmentActivity != null) {
            C3(mMFragmentActivity);
        }
    }

    public static final void B3(kr krVar, int i16, int i17) {
        AppCompatActivity activity = krVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        FinderHomeTabFragment finderHomeTabFragmentE3 = ((FinderHomeUIC) zVar.a(activity).a(FinderHomeUIC.class)).E3(i17);
        if (finderHomeTabFragmentE3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMoreInterestDividerUIC", "hideMoreInterestBubble fail, get tabType:" + i17 + " fragment fail!", null);
            return;
        }
        androidx.lifecycle.c1 c1VarA = zVar.b(finderHomeTabFragmentE3).a(l1.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        l1 l1Var = (l1) c1VarA;
        com.tencent.mm.plugin.finder.convert.pf pfVar = l1Var.f126962i;
        if (pfVar != null) {
            String source = "Finder.FinderMoreInterestDividerUIC_" + i17 + '_' + i16;
            c75.s0 s0Var = l1Var.f126963m;
            kotlin.jvm.internal.o.g(source, "source");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullMergedHeaderConvert", source + " hideMoreInterestDividerBubble,moreInterestBubbleView:" + pfVar.f98564p, null);
            FinderHomeTabMoreInterestDividerBubbleView finderHomeTabMoreInterestDividerBubbleView = pfVar.f98564p;
            if (finderHomeTabMoreInterestDividerBubbleView != null) {
                finderHomeTabMoreInterestDividerBubbleView.removeCallbacks(finderHomeTabMoreInterestDividerBubbleView.f123357d);
                finderHomeTabMoreInterestDividerBubbleView.setVisibility(8);
            }
            if (s0Var != null) {
                pfVar.r(s0Var, true, true);
            }
        }
    }

    public final void C3(final MMFragmentActivity mMFragmentActivity) {
        t52.c cVar = this.f126918f;
        if (cVar != null) {
            mMFragmentActivity.getLifecycle().c(cVar);
        }
        t52.c cVar2 = this.f126918f;
        if (cVar2 == null) {
            cVar2 = new t52.c() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderMoreInterestDividerUIC$bindLifeCycle$2
                @Override // t52.c
                public void onCreate(androidx.lifecycle.y var1) {
                    kotlin.jvm.internal.o.g(var1, "var1");
                }

                @Override // t52.c
                public void onDestroy(androidx.lifecycle.y var1) {
                    kotlin.jvm.internal.o.g(var1, "var1");
                    com.tencent.mm.plugin.finder.view.r9 r9Var = this.f125592d.f126919g;
                    if (r9Var != null) {
                        MMFragmentActivity activity = mMFragmentActivity;
                        kotlin.jvm.internal.o.g(activity, "activity");
                        ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).f125541n.remove(r9Var);
                    }
                }

                @Override // t52.c
                public void onPause(androidx.lifecycle.y var1) {
                    kotlin.jvm.internal.o.g(var1, "var1");
                }

                @Override // t52.c
                public void onResume(androidx.lifecycle.y var1) {
                    kotlin.jvm.internal.o.g(var1, "var1");
                }

                @Override // t52.c
                public void onStart(androidx.lifecycle.y var1) {
                    kotlin.jvm.internal.o.g(var1, "var1");
                }

                @Override // t52.c
                public void onStop(androidx.lifecycle.y var1) {
                    kotlin.jvm.internal.o.g(var1, "var1");
                    kr krVar = this.f125592d;
                    kr.B3(krVar, krVar.f126917e, krVar.f126916d);
                }
            };
        }
        this.f126918f = cVar2;
        mMFragmentActivity.getLifecycle().a(cVar2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126916d = -1;
        this.f126917e = -1;
        AppCompatActivity activity = getActivity();
        MMFragmentActivity mMFragmentActivity = activity instanceof MMFragmentActivity ? (MMFragmentActivity) activity : null;
        if (mMFragmentActivity != null) {
            C3(mMFragmentActivity);
        }
    }
}
