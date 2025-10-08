package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f179997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179998e;

    public f3(ChatFooter chatFooter, Runnable runnable) {
        this.f179998e = chatFooter;
        this.f179997d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f179998e.setAppPanelVisible(4);
        Runnable runnable = this.f179997d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
