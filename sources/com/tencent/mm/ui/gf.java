package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class gf implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Exception f195536d;

    public gf(hf hfVar, Exception exc) {
        this.f195536d = exc;
    }

    @Override // java.lang.Runnable
    public void run() {
        throw new RuntimeException(this.f195536d);
    }
}
