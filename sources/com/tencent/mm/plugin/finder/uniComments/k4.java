package com.tencent.mm.plugin.finder.uniComments;

/* loaded from: classes3.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UniCommentFooter f122511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f122512e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(UniCommentFooter uniCommentFooter, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        super(1);
        this.f122511d = uniCommentFooter;
        this.f122512e = w2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        UniCommentFooter uniCommentFooter = this.f122511d;
        if (iIntValue != uniCommentFooter.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String()) {
            UniCommentFooter.b(uniCommentFooter);
        }
        this.f122512e.h();
        return oh5.f0.f319900a;
    }
}
