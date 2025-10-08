package com.tencent.mm.plugin.finder.profile.uic;

import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingAudioListLoader;

/* loaded from: classes2.dex */
public final class ji extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTingAudioUIC f117008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ki f117009e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(FinderProfileTingAudioUIC finderProfileTingAudioUIC, ki kiVar) {
        super(0);
        this.f117008d = finderProfileTingAudioUIC;
        this.f117009e = kiVar;
    }

    @Override // di5.a
    public Object invoke() {
        g32.n6 n6Var;
        StringBuilder sb6 = new StringBuilder("[updateState] state=");
        FinderProfileTingAudioUIC finderProfileTingAudioUIC = this.f117008d;
        FinderProfileTingAudioListLoader finderProfileTingAudioListLoader = finderProfileTingAudioUIC.f116551o;
        if (finderProfileTingAudioListLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        sb6.append(finderProfileTingAudioListLoader.f101747i);
        sb6.append(" cachedState=");
        FinderProfileTingAudioListLoader finderProfileTingAudioListLoader2 = finderProfileTingAudioUIC.f116551o;
        if (finderProfileTingAudioListLoader2 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        sb6.append(finderProfileTingAudioListLoader2.f101748m);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTingAudioUIC", sb6.toString(), null);
        FrameLayout frameLayout = FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429321c;
        frameLayout.setOnClickListener(null);
        frameLayout.setVisibility(8);
        Fragment fragment = finderProfileTingAudioUIC.getFragment();
        FinderProfileTingAudioFragment finderProfileTingAudioFragment = fragment instanceof FinderProfileTingAudioFragment ? (FinderProfileTingAudioFragment) fragment : null;
        if ((finderProfileTingAudioFragment == null || (n6Var = finderProfileTingAudioFragment.f116546t) == null || !n6Var.U()) ? false : true) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderProfileTingAudioUIC", "updateState empty audio list", null);
        } else {
            FinderProfileTingAudioListLoader finderProfileTingAudioListLoader3 = finderProfileTingAudioUIC.f116551o;
            if (finderProfileTingAudioListLoader3 == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            if (finderProfileTingAudioListLoader3.f101748m == com.tencent.mm.plugin.finder.feed.model.c7.f101887e) {
                int iOrdinal = finderProfileTingAudioListLoader3.f101747i.ordinal();
                if (iOrdinal == 1) {
                    FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429321c.setVisibility(0);
                    FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429320b.setVisibility(8);
                    FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429324f.setVisibility(8);
                    FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429322d.setVisibility(0);
                } else if (iOrdinal == 2) {
                    FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429321c.setVisibility(0);
                    FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429320b.setVisibility(0);
                    FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429324f.setVisibility(8);
                    FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429322d.setVisibility(8);
                } else if (iOrdinal == 3) {
                    FrameLayout frameLayout2 = FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429321c;
                    frameLayout2.setVisibility(0);
                    FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429320b.setVisibility(8);
                    FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429324f.setVisibility(0);
                    FinderProfileTingAudioUIC.E3(finderProfileTingAudioUIC).f429322d.setVisibility(8);
                    frameLayout2.setOnClickListener(new ii(finderProfileTingAudioUIC, this.f117009e));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
