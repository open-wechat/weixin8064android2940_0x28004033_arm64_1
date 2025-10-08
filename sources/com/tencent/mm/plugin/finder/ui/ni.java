package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class ni extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121861d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f121861d = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f121861d.getIntent().getBooleanExtra("allow_infinite_top_pull", false));
    }
}
