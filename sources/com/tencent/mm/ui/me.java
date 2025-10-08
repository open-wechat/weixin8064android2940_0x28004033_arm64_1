package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class me implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd f195975d;

    public me(yd ydVar) {
        this.f195975d = ydVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        yd ydVar = this.f195975d;
        ydVar.f199282i = true;
        com.tencent.mm.sdk.platformtools.x3.l(ydVar.f199283m);
        com.tencent.mm.sdk.platformtools.x3.h(ydVar.f199283m);
    }
}
