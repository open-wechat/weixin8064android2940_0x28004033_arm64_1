package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class y4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a5 f122688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(a5 a5Var) {
        super(0);
        this.f122688d = a5Var;
    }

    @Override // di5.a
    public Object invoke() {
        UniCommentDrawer uniCommentDrawerH = this.f122688d.h();
        UniCommentFooter uniCommentFooter = uniCommentDrawerH.footer;
        if (uniCommentFooter != null) {
            uniCommentFooter.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String();
        }
        int i16 = uniCommentDrawerH.sceneForReply == 2 ? 1 : 2;
        uniCommentDrawerH.sceneForReply = i16;
        a20.f118939a.t1(i16);
        return oh5.f0.f319900a;
    }
}
