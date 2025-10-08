package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fm2.d f122545d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(fm2.d dVar) {
        super(1);
        this.f122545d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderCommentInfo finderCommentInfo = (FinderCommentInfo) obj;
        return Boolean.valueOf(finderCommentInfo.getCommentId() != 0 && finderCommentInfo.getCommentId() == this.f122545d.f231773d.J0());
    }
}
