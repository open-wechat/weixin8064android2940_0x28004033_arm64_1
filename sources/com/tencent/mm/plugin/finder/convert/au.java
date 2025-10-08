package com.tencent.mm.plugin.finder.convert;

import wq4.al2;
import wq4.o41;
import wq4.u06;

/* loaded from: classes2.dex */
public final class au extends com.tencent.mm.plugin.finder.feed.model.o1 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderStreamCardAlbumConvert$fetchContent$loader$1 f97400f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u06 f97401g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au(FinderStreamCardAlbumConvert$fetchContent$loader$1 finderStreamCardAlbumConvert$fetchContent$loader$1, u06 u06Var) {
        super(finderStreamCardAlbumConvert$fetchContent$loader$1);
        this.f97400f = finderStreamCardAlbumConvert$fetchContent$loader$1;
        this.f97401g = u06Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.o1, com.tencent.mm.plugin.finder.feed.model.m1, com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderStreamCardAlbumConvert$fetchContent$loader$1 finderStreamCardAlbumConvert$fetchContent$loader$1 = this.f97400f;
        al2 contextObj = finderStreamCardAlbumConvert$fetchContent$loader$1.getContextObj();
        o41 o41Var = finderStreamCardAlbumConvert$fetchContent$loader$1.f101559q;
        if (o41Var == null) {
            o41Var = new o41();
        }
        g32.n0 n0Var = new g32.n0(this.f97401g, contextObj, o41Var);
        n0Var.f235580y = 0;
        return n0Var;
    }
}
