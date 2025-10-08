package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAtTimelineUI f104612d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(FinderAtTimelineUI finderAtTimelineUI) {
        super(0);
        this.f104612d = finderAtTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f104612d.getIntent().getStringExtra("KEY_TITLE");
        return stringExtra == null ? "" : stringExtra;
    }
}
