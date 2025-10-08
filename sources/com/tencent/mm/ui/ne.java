package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class ne implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd f196254d;

    public ne(yd ydVar) {
        this.f196254d = ydVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        yd ydVar = this.f196254d;
        ydVar.f199282i = true;
        com.tencent.mm.sdk.platformtools.x3.l(ydVar.f199283m);
        com.tencent.mm.sdk.platformtools.x3.i(ydVar.f199283m, 300L);
    }
}
