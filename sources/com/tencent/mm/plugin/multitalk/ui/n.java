package com.tencent.mm.plugin.multitalk.ui;

/* loaded from: classes12.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkMainUI f141483d;

    public n(MultiTalkMainUI multiTalkMainUI) {
        this.f141483d = multiTalkMainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MultiTalkMainUI multiTalkMainUI = this.f141483d;
        if (multiTalkMainUI.f141432s) {
            multiTalkMainUI.f141424h.c();
        } else {
            multiTalkMainUI.f141422f.k(false, false);
        }
    }
}
