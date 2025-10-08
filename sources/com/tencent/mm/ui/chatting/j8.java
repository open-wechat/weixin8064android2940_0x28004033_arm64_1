package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class j8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f189646d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f189647e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f189648f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f189649g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f189650h;

    public j8(ChattingUIFragment chattingUIFragment, boolean z16, int i16, int i17, boolean z17) {
        this.f189650h = chattingUIFragment;
        this.f189646d = z16;
        this.f189647e = i16;
        this.f189648f = i17;
        this.f189649g = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f189646d;
        ChattingUIFragment chattingUIFragment = this.f189650h;
        if (z16 && chattingUIFragment.A.x5()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "scrollToLastImpl: isAtBottom in post", null);
        } else {
            com.tencent.mm.pluginsdk.ui.tools.a7.b(chattingUIFragment.f186640t, this.f189647e - 1, -this.f189648f, this.f189649g, false);
        }
    }
}
