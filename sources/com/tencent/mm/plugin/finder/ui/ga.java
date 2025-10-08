package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public final class ga implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderMsgFeedDetailUI f121608d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f121609e;

    public ga(FinderMsgFeedDetailUI finderMsgFeedDetailUI, FinderJumpInfo finderJumpInfo) {
        this.f121608d = finderMsgFeedDetailUI;
        this.f121609e = finderJumpInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y42.t2 t2Var = y42.t2.f429717a;
        FinderMsgFeedDetailUI finderMsgFeedDetailUI = this.f121608d;
        y42.l0 l0Var = new y42.l0(this.f121609e);
        l0Var.f429625o = "commentScene=" + this.f121608d.getA();
        y42.t2.g(t2Var, finderMsgFeedDetailUI, l0Var, 0, null, 12, null);
    }
}
