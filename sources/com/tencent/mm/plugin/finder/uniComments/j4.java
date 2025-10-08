package com.tencent.mm.plugin.finder.uniComments;

/* loaded from: classes3.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UniCommentFooter f122500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f122501e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(UniCommentFooter uniCommentFooter, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        super(1);
        this.f122500d = uniCommentFooter;
        this.f122501e = w2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        UniCommentFooter uniCommentFooter = this.f122500d;
        if (iIntValue != uniCommentFooter.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String()) {
            UniCommentFooter.b(uniCommentFooter);
        }
        this.f122501e.h();
        return oh5.f0.f319900a;
    }
}
