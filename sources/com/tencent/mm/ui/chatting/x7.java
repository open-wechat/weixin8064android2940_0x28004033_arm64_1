package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class x7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingUI f193295d;

    public x7(ChattingUI chattingUI) {
        this.f193295d = chattingUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChattingUI chattingUI = this.f193295d;
        ChattingUIFragment chattingUIFragment = chattingUI.f186631i;
        if (chattingUIFragment != null) {
            qo4.l1.d(chattingUI, chattingUIFragment.getBodyView());
        }
        yn.e.g(chattingUI.f186631i.getContext());
    }
}
