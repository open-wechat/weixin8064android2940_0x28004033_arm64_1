package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class qi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122025d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f122025d = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f122025d.getIntent().getIntExtra("report_scene", 0));
    }
}
