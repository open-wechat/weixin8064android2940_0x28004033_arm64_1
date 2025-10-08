package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;

/* loaded from: classes2.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f102938d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(sf2.y0 y0Var) {
        super(1);
        this.f102938d = y0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderCommentInfo finderCommentInfo = (FinderCommentInfo) obj;
        return Boolean.valueOf(finderCommentInfo.getCommentId() != 0 && finderCommentInfo.getCommentId() == this.f102938d.f355659d.d1());
    }
}
