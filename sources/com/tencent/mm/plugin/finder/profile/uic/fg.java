package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class fg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116774d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg(FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f116774d = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f116774d;
        if (!finderProfileTabUIC.m4(9)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "addEmojiTab", null);
            boolean z16 = 10 == finderProfileTabUIC.getActivity().getIntent().getIntExtra("key_enter_profile_tab", 0);
            ag agVar = new ag(finderProfileTabUIC, 9);
            agVar.f329204b = 70;
            finderProfileTabUIC.k4(agVar, z16);
            AppCompatActivity activity = finderProfileTabUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(g4.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            g4.P3((g4) c1VarA, "tab_profile_emoji", 0, null, 0, null, 30, null);
        }
        return oh5.f0.f319900a;
    }
}
