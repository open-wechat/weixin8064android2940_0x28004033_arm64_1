package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderEmojiListUIC;

/* loaded from: classes2.dex */
public final class eg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116734d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg(FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f116734d = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f116734d;
        if (!finderProfileTabUIC.m4(9)) {
            FinderProfileEmojiFragment finderProfileEmojiFragment = new FinderProfileEmojiFragment();
            finderProfileTabUIC.w4(9, finderProfileEmojiFragment);
            AppCompatActivity activity = finderProfileTabUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            androidx.lifecycle.c1 c1VarA = zVar.a(activity).a(g4.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            g4.P3((g4) c1VarA, "tab_profile_emoji", 0, null, 0, null, 30, null);
            FinderEmojiListUIC finderEmojiListUIC = (FinderEmojiListUIC) zVar.b(finderProfileEmojiFragment).e(FinderEmojiListUIC.class);
            if (finderEmojiListUIC != null) {
                finderEmojiListUIC.G3();
            }
        }
        return oh5.f0.f319900a;
    }
}
