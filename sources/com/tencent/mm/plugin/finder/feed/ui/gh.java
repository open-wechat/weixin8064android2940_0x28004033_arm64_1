package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class gh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileUI f104335d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh(FinderProfileUI finderProfileUI) {
        super(0);
        this.f104335d = finderProfileUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f104335d.isFragmentMode());
    }
}
