package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class af extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf f125744d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(jf jfVar) {
        super(0);
        this.f125744d = jfVar;
    }

    @Override // di5.a
    public Object invoke() {
        int iJg;
        jf jfVar = this.f125744d;
        if (jfVar.isBelongFragment() && (jfVar.getFragment() instanceof FinderHomeTabFragment)) {
            pp2.j9 j9Var = (pp2.j9) bv4.n0.c(pp2.j9.class);
            Fragment fragment = jfVar.getFragment();
            kotlin.jvm.internal.o.e(fragment, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment");
            iJg = ((fk2.f3) j9Var).Jg(((FinderHomeTabFragment) fragment).f121580p);
        } else {
            AppCompatActivity activity = jfVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            iJg = ((jz) ((pp2.k9) d05.z.f207384a.a(activity).c(pp2.k9.class))).f126830m;
        }
        return Integer.valueOf(iJg);
    }
}
