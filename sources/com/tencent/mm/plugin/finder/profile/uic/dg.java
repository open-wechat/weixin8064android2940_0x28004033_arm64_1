package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class dg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f116705e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg(FinderProfileTabUIC finderProfileTabUIC, boolean z16) {
        super(0);
        this.f116704d = finderProfileTabUIC;
        this.f116705e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f116704d;
        if (!finderProfileTabUIC.m4(109)) {
            boolean z16 = 4 == finderProfileTabUIC.getActivity().getIntent().getIntExtra("key_enter_profile_tab", 0);
            ag agVar = new ag(finderProfileTabUIC, 13);
            agVar.f329204b = 10000;
            FinderProfileDraftFragment finderProfileDraftFragment = new FinderProfileDraftFragment(this.f116705e);
            int size = finderProfileTabUIC.T3().size();
            finderProfileDraftFragment.f121580p = agVar.f116601k;
            finderProfileTabUIC.C3(size, agVar, finderProfileDraftFragment, z16);
            AppCompatActivity activity = finderProfileTabUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(g4.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            g4.P3((g4) c1VarA, "drafttab", 0, null, 0, null, 30, null);
        }
        return oh5.f0.f319900a;
    }
}
