package com.tencent.mm.plugin.finder.feed;

import com.tencent.rtmp.TXLiveConstants;
import java.util.LinkedList;
import wq4.go2;

/* loaded from: classes2.dex */
public final class kr implements sf2.j5 {

    /* renamed from: d, reason: collision with root package name */
    public go2 f101352d;

    /* renamed from: e, reason: collision with root package name */
    public final int f101353e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f101354f;

    /* renamed from: g, reason: collision with root package name */
    public long f101355g;

    /* renamed from: h, reason: collision with root package name */
    public int f101356h;

    public kr(go2 card, int i16, LinkedList rvFeedList) {
        kotlin.jvm.internal.o.g(card, "card");
        kotlin.jvm.internal.o.g(rvFeedList, "rvFeedList");
        this.f101352d = card;
        this.f101353e = i16;
        this.f101354f = rvFeedList;
        this.f101355g = nt0.kc.c();
        com.tencent.mm.sdk.platformtools.m2.j("FinderStreamCardFeed", "#init", null);
        this.f101356h = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof go2)) {
            return -1;
        }
        go2 go2Var = (go2) obj;
        return (go2Var.getLong(0) == this.f101352d.getLong(0) && go2Var.getInteger(7) == this.f101352d.getInteger(7)) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f101352d.getLong(14);
    }

    @Override // c75.c
    public int h() {
        int i16 = this.f101353e;
        return i16 != 0 ? i16 != 2 ? i16 != 4 ? 0 : 4 : TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED : TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC;
    }
}
