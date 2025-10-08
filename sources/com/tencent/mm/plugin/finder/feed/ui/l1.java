package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAtTimelineUI f104494d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(FinderAtTimelineUI finderAtTimelineUI) {
        super(0);
        this.f104494d = finderAtTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f104494d.getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false));
    }
}
