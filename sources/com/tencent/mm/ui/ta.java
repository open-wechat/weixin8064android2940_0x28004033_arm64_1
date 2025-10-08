package com.tencent.mm.ui;

import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;

/* loaded from: classes6.dex */
public class ta implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y9 f196673d;

    public ta(y9 y9Var) {
        this.f196673d = y9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y9 y9Var = this.f196673d;
        int width = y9Var.I.getWidth();
        int i16 = y9Var.f199234f0;
        if (width < i16) {
            int i17 = i16 - width;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "expand back touch right:%s", Integer.valueOf(i17));
            ExpandTouchDelegate.INSTANCE.expand(y9Var.I, 0, 0, i17, 0);
        }
    }
}
