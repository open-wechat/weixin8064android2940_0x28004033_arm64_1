package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class m8 implements com.tencent.mm.sdk.platformtools.i7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f189722d;

    public m8(ChattingUIFragment chattingUIFragment) {
        this.f189722d = chattingUIFragment;
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        ChattingUIFragment chattingUIFragment = this.f189722d;
        chattingUIFragment.f186525f.Y();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "onScreenShot dateAdded = %d", Long.valueOf(j16));
        yo3.l.INSTANCE.Za(str, j16, chattingUIFragment.f186525f.v(), chattingUIFragment.f186525f.s().u2() ? 1 : chattingUIFragment.f186525f.A() ? 2 : 0);
    }
}
