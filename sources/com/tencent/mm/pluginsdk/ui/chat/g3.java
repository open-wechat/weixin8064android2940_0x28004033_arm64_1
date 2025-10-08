package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f180017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180018e;

    public g3(ChatFooter chatFooter, Runnable runnable) {
        this.f180018e = chatFooter;
        this.f180017d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f180018e.f179686f.setVisibility(4);
        Runnable runnable = this.f180017d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
