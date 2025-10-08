package com.tencent.mm.ui.conversation;

/* loaded from: classes9.dex */
public class l7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MainUIView f194947d;

    public l7(MainUIView mainUIView) {
        this.f194947d = mainUIView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f194947d.requestLayout();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUIView", "Request layout once.", null);
    }
}
