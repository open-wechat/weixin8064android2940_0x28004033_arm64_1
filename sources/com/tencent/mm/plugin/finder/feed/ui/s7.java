package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes3.dex */
public final class s7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAnchorCommentManagerUI f104715d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(FinderLiveAnchorCommentManagerUI finderLiveAnchorCommentManagerUI) {
        super(0);
        this.f104715d = finderLiveAnchorCommentManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        od2.p2 p2Var = this.f104715d.f103522x;
        if (p2Var != null) {
            p2Var.w(null);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }
}
