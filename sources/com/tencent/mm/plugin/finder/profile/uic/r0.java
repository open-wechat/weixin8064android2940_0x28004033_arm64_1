package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.plugin.finder.profile.FinderProfileAllFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC f117269d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(FinderProfileAllLayoutUIC finderProfileAllLayoutUIC) {
        super(0);
        this.f117269d = finderProfileAllLayoutUIC;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f117269d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(FinderProfileTabUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        FinderHomeTabFragment finderHomeTabFragmentR4 = ((FinderProfileTabUIC) c1VarA).r4(FinderProfileAllFragment.class);
        if (finderHomeTabFragmentR4 != null) {
            il ilVar = (il) zVar.b(finderHomeTabFragmentR4).a(il.class);
            Fragment fragment = ilVar.getFragment();
            kotlin.jvm.internal.o.d(fragment);
            androidx.lifecycle.c1 c1VarA2 = zVar.b(fragment).a(g4.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            g4 g4Var = (g4) c1VarA2;
            RecyclerView recyclerView = ilVar.C3().getRecyclerView();
            if (recyclerView != null && !ilVar.f116947q) {
                recyclerView.f(new pk(g4Var, ilVar));
                AppCompatActivity activity = ilVar.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                AppBarLayout appBarLayoutK3 = ((i0) zVar.a(activity).a(i0.class)).K3();
                kotlin.jvm.internal.o.f(appBarLayoutK3, "<get-appBarLayout>(...)");
                appBarLayoutK3.a(new qk(g4Var, recyclerView));
            }
            ilVar.getFeedLoader().getDataList().clear();
            ilVar.C3().post(new rk(ilVar, g4Var));
            ilVar.f116947q = true;
        }
        return oh5.f0.f319900a;
    }
}
