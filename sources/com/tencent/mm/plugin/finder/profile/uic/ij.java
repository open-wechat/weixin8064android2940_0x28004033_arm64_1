package com.tencent.mm.plugin.finder.profile.uic;

import androidx.fragment.app.Fragment;

/* loaded from: classes2.dex */
public final class ij implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTingAudioWithCollectionUIC f116940d;

    public ij(FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC) {
        this.f116940d = finderProfileTingAudioWithCollectionUIC;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        rg0.j1.d().s(8460, this);
        if (n1Var instanceof g32.n6) {
            g32.n6 n6Var = (g32.n6) n1Var;
            String str2 = n6Var.f235597g;
            FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC = this.f116940d;
            if (kotlin.jvm.internal.o.b(str2, FinderProfileTingAudioWithCollectionUIC.E3(finderProfileTingAudioWithCollectionUIC)) && !finderProfileTingAudioWithCollectionUIC.getContext().isFinishing() && i16 == 0 && i17 == 0) {
                Fragment fragment = finderProfileTingAudioWithCollectionUIC.getFragment();
                kotlin.jvm.internal.o.e(fragment, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.profile.uic.FinderProfileTingAudioFragment");
                ((FinderProfileTingAudioFragment) fragment).f116546t = n6Var;
                finderProfileTingAudioWithCollectionUIC.f116557i = n6Var;
                ah0.v.V(new hj(finderProfileTingAudioWithCollectionUIC));
            }
        }
    }
}
