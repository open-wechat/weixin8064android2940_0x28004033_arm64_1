package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f122665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(a2 a2Var) {
        super(0);
        this.f122665d = a2Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextStatusCommentDrawer textStatusCommentDrawerE = this.f122665d.e();
        TextStatusCommentFooter textStatusCommentFooter = textStatusCommentDrawerE.footer;
        if (textStatusCommentFooter != null) {
            textStatusCommentFooter.getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE java.lang.String();
        }
        int i16 = textStatusCommentDrawerE.sceneForReply == 2 ? 1 : 2;
        textStatusCommentDrawerE.sceneForReply = i16;
        a20.f118939a.t1(i16);
        return oh5.f0.f319900a;
    }
}
