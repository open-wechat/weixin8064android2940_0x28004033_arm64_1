package com.tencent.mm.ui;

import android.os.Looper;

/* renamed from: com.tencent.mm.ui.if, reason: invalid class name */
/* loaded from: classes9.dex */
public class Cif implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewChattingTabUI f195750d;

    public Cif(NewChattingTabUI newChattingTabUI) {
        this.f195750d = newChattingTabUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.myQueue().addIdleHandler(this.f195750d.f185440e);
    }
}
