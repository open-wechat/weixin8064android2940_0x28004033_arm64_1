package com.tencent.mm.ui.chatting;

import android.content.res.Resources;

/* loaded from: classes7.dex */
public class l8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f189708d;

    public l8(ChattingUIFragment chattingUIFragment) {
        this.f189708d = chattingUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ChattingUIFragment chattingUIFragment = this.f189708d;
        ((com.tencent.mm.ui.chatting.component.tb) ((hx4.r0) chattingUIFragment.f186525f.f315255c.a(hx4.r0.class))).p0();
        ((com.tencent.mm.ui.chatting.component.tb) ((hx4.r0) chattingUIFragment.f186525f.f315255c.a(hx4.r0.class))).B();
    }
}
