package com.tencent.mm.plugin.finder.profile;

/* loaded from: classes2.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileAllFragment f116387d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FinderProfileAllFragment finderProfileAllFragment) {
        super(0);
        this.f116387d = finderProfileAllFragment;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(j45.t.b(this.f116387d.getActivity()));
    }
}
