package com.tencent.mm.plugin.finder.feed.ui;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class r7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAnchorCommentManagerUI f104684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f104685e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(FinderLiveAnchorCommentManagerUI finderLiveAnchorCommentManagerUI, LinkedList linkedList) {
        super(0);
        this.f104684d = finderLiveAnchorCommentManagerUI;
        this.f104685e = linkedList;
    }

    @Override // di5.a
    public Object invoke() {
        od2.p2 p2Var = this.f104684d.f103522x;
        if (p2Var != null) {
            p2Var.w(this.f104685e);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }
}
