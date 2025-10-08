package com.tencent.mm.ui.chatting;

import android.os.SystemClock;

/* loaded from: classes7.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f188490d;

    public e1(w0 w0Var) {
        this.f188490d = w0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f188490d.f193252w = SystemClock.elapsedRealtime();
    }
}
