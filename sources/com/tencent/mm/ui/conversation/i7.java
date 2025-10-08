package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class i7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f194866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MainUI f194867e;

    public i7(MainUI mainUI, int i16) {
        this.f194867e = mainUI;
        this.f194866d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MainUI mainUI = this.f194867e;
        mainUI.f194433o.smoothScrollToPositionFromTop(this.f194866d, is4.a.b(mainUI.getContext(), 120), 900);
    }
}
