package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.sdk.platformtools.x3;
import java.util.TimerTask;
import k83.e4;

/* loaded from: classes13.dex */
public class i1 extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f141198d;

    public i1(v0 v0Var) {
        this.f141198d = v0Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        v0 v0Var = this.f141198d;
        v0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - v0Var.f141376w;
        e4 e4Var = e4.Talking;
        if (jCurrentTimeMillis >= 45000 && this.f141198d.f141368s != e4Var) {
            x3.h(new g1(this));
        }
        v0 v0Var2 = this.f141198d;
        if (v0Var2.f141368s == e4Var) {
            v0Var2.f141377x++;
            ((rd5.t0) rd5.t0.f344539d).B(new h1(this));
        }
    }
}
