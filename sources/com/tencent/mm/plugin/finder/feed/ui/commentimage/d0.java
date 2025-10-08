package com.tencent.mm.plugin.finder.feed.ui.commentimage;

/* loaded from: classes2.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentImageFlowUI f104078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(FinderCommentImageFlowUI finderCommentImageFlowUI) {
        super(1);
        this.f104078d = finderCommentImageFlowUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h52.n nVar = this.f104078d.P;
        boolean z16 = true;
        if (!nVar.f259143f && ((h52.x) ((oh5.n) nVar.f259147j).getValue()).f259165i != 1) {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
