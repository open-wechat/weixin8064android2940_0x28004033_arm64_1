package com.tencent.mm.chatroom.ui;

/* loaded from: classes13.dex */
public class o3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f61430d;

    public o3(ManageChatroomUI manageChatroomUI, Runnable runnable) {
        this.f61430d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f61430d.run();
    }
}
