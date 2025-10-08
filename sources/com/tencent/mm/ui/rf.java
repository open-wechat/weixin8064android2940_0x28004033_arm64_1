package com.tencent.mm.ui;

import com.tencent.mm.ui.tools.TestTimeForChatting;

/* loaded from: classes9.dex */
public class rf extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewChattingTabUI f196555d;

    public rf(NewChattingTabUI newChattingTabUI) {
        this.f196555d = newChattingTabUI;
    }

    @Override // nx4.m
    public void a() throws SecurityException, IllegalArgumentException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        rg0.j1.e().o();
        NewChattingTabUI newChattingTabUI = this.f196555d;
        newChattingTabUI.f185436a.onSwipe(1.0f);
        TestTimeForChatting testTimeForChatting = newChattingTabUI.f185438c;
        if (testTimeForChatting != null) {
            testTimeForChatting.d();
        }
        newChattingTabUI.mChattingUIProxy.onEnterEnd();
        newChattingTabUI.s();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "doJobOnChattingAnimEnd cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public String toString() {
        return super.toString() + "|chattingView_onAnimationEnd";
    }
}
