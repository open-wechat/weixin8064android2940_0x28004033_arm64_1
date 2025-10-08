package com.tencent.mm.plugin.fts.ui;

/* loaded from: classes9.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FTSAddFriendUI f129791d;

    public k(FTSAddFriendUI fTSAddFriendUI) {
        this.f129791d = fTSAddFriendUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSAddFriendUI fTSAddFriendUI = this.f129791d;
        fTSAddFriendUI.f129595i.getFtsEditText().m();
        fTSAddFriendUI.f129595i.getFtsEditText().s();
    }
}
