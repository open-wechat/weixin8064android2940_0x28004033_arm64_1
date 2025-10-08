package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes3.dex */
public class b4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179891d;

    public b4(ChatFooter chatFooter) {
        this.f179891d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f179891d.f179738p3.dismiss();
    }
}
