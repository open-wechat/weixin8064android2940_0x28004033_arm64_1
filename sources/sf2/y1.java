package sf2;

import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public final class y1 extends c75.w implements com.tencent.mm.plugin.finder.feed.model.internal.r0 {

    /* renamed from: d */
    public final r f355679d;

    /* renamed from: e */
    public final s4 f355680e;

    /* renamed from: f */
    public final ConcurrentLinkedQueue f355681f;

    /* renamed from: g */
    public final g5 f355682g;

    /* renamed from: h */
    public final p4 f355683h;

    /* renamed from: i */
    public final q4 f355684i;

    public y1(r msgNotifyData, s4 privateMsgNotifyData, ConcurrentLinkedQueue commentFailedNotifyDataList, g5 g5Var, p4 p4Var, q4 q4Var, int i16, kotlin.jvm.internal.i iVar) {
        g5 friendTabLikeTipsState = (i16 & 8) != 0 ? new g5(0, -1, null, 4, null) : g5Var;
        p4 finderPopupTips = (i16 & 16) != 0 ? new p4(null, null, null, null, 15, null) : p4Var;
        q4 postRemindData = (i16 & 32) != 0 ? new q4(null, 0L, null, 0, 0L, null, 63, null) : q4Var;
        kotlin.jvm.internal.o.g(msgNotifyData, "msgNotifyData");
        kotlin.jvm.internal.o.g(privateMsgNotifyData, "privateMsgNotifyData");
        kotlin.jvm.internal.o.g(commentFailedNotifyDataList, "commentFailedNotifyDataList");
        kotlin.jvm.internal.o.g(friendTabLikeTipsState, "friendTabLikeTipsState");
        kotlin.jvm.internal.o.g(finderPopupTips, "finderPopupTips");
        kotlin.jvm.internal.o.g(postRemindData, "postRemindData");
        this.f355679d = msgNotifyData;
        this.f355680e = privateMsgNotifyData;
        this.f355681f = commentFailedNotifyDataList;
        this.f355682g = friendTabLikeTipsState;
        this.f355683h = finderPopupTips;
        this.f355684i = postRemindData;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return Integer.MAX_VALUE;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 2019;
    }
}
