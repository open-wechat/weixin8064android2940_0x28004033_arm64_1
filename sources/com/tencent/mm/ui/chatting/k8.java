package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class k8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f189681d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f189682e;

    public k8(ChattingUIFragment chattingUIFragment, boolean z16) {
        this.f189682e = chattingUIFragment;
        this.f189681d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = ChattingUIFragment.L;
        this.f189682e.P0(this.f189681d);
    }
}
