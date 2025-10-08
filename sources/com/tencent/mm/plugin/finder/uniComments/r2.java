package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;

/* loaded from: classes2.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fm2.i f122620d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(fm2.i iVar) {
        super(1);
        this.f122620d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderCommentInfo finderCommentInfo = (FinderCommentInfo) obj;
        return Boolean.valueOf(finderCommentInfo.getCommentId() != 0 && finderCommentInfo.getCommentId() == this.f122620d.f231789d.Q0());
    }
}
