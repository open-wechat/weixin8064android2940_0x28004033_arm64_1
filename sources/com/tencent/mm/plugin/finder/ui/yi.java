package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class yi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122290d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f122290d = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f122290d.getIntent().getIntExtra("tab_type", 0));
    }
}
