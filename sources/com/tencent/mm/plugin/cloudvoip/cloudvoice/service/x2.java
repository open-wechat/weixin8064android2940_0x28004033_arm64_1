package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.util.TimerTask;

/* loaded from: classes13.dex */
public class x2 extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f90695d;

    public x2(y2 y2Var) {
        this.f90695d = y2Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.f90695d.f90714r.post(new w2(this));
    }
}
