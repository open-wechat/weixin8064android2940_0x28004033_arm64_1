package com.tencent.mm.plugin.finder.uniComments;

/* loaded from: classes3.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCommentFooter f122517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f122518e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(TextStatusCommentFooter textStatusCommentFooter, com.tencent.mm.plugin.finder.view.w2 w2Var) {
        super(1);
        this.f122517d = textStatusCommentFooter;
        this.f122518e = w2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        TextStatusCommentFooter textStatusCommentFooter = this.f122517d;
        if (iIntValue != textStatusCommentFooter.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String()) {
            TextStatusCommentFooter.b(textStatusCommentFooter);
        }
        this.f122518e.h();
        return oh5.f0.f319900a;
    }
}
