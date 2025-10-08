package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class i8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f189611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f189612e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f189613f;

    public i8(ChattingUIFragment chattingUIFragment, boolean z16, boolean z17) {
        this.f189613f = chattingUIFragment;
        this.f189611d = z16;
        this.f189612e = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = ChattingUIFragment.L;
        this.f189613f.L0(this.f189611d, this.f189612e);
    }
}
