package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.util.TimerTask;

/* loaded from: classes13.dex */
public class y extends TimerTask {

    /* renamed from: d */
    public final /* synthetic */ a0 f90696d;

    public y(a0 a0Var) {
        this.f90696d = a0Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        o2.INSTANCE.m(new x(this));
    }
}
