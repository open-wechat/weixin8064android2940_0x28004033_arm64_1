package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class kh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117033d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh(FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f117033d = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f117033d.getActivity().findViewById(R.id.nv9);
    }
}
