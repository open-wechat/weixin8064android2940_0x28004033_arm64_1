package com.tencent.mm.plugin.finder.feed;

import com.tencent.rtmp.TXLiveConstants;
import wq4.ap2;
import wq4.go2;

/* loaded from: classes2.dex */
public final class lr implements sf2.j5 {

    /* renamed from: d, reason: collision with root package name */
    public final ap2 f101450d;

    public lr(ap2 card) {
        kotlin.jvm.internal.o.g(card, "card");
        this.f101450d = card;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof go2)) {
            return -1;
        }
        go2 go2Var = (go2) obj;
        long j16 = go2Var.getLong(0);
        ap2 ap2Var = this.f101450d;
        return (j16 == ap2Var.getLong(0) && go2Var.getInteger(7) == ap2Var.getInteger(1)) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return ("FinderStreamCardTxtFeed#" + this.f101450d.getLong(0)).hashCode();
    }

    @Override // c75.c
    public int h() {
        return TXLiveConstants.PLAY_EVT_VOD_LOADING_END;
    }
}
