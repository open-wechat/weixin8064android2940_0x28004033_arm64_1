package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAtTimelineUI f104195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(FinderAtTimelineUI finderAtTimelineUI) {
        super(0);
        this.f104195d = finderAtTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104195d.getIntent().getIntExtra("KEY_FROM_SCENE", 0));
    }
}
