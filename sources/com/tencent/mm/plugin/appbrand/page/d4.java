package com.tencent.mm.plugin.appbrand.page;

import android.os.SystemClock;
import android.view.Choreographer;
import android.view.animation.Animation;

/* loaded from: classes8.dex */
public class d4 implements Choreographer.FrameCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f81475d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f81476e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd f81477f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u2 f81478g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u2 f81479h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Animation f81480i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g3 f81481m;

    public d4(g3 g3Var, long j16, long j17, qd qdVar, u2 u2Var, u2 u2Var2, Animation animation) {
        this.f81481m = g3Var;
        this.f81475d = j16;
        this.f81476e = j17;
        this.f81477f = qdVar;
        this.f81478g = u2Var;
        this.f81479h = u2Var2;
        this.f81480i = animation;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j16) {
        float fElapsedRealtime = ((SystemClock.elapsedRealtime() - this.f81475d) + 0.0f) / this.f81476e;
        u2 u2Var = this.f81479h;
        u2 u2Var2 = this.f81478g;
        qd qdVar = this.f81477f;
        g3 g3Var = this.f81481m;
        if (1.0f <= fElapsedRealtime) {
            g3Var.m(qdVar, u2Var2, u2Var);
        } else {
            g3Var.n(qdVar, u2Var2, u2Var, (int) (this.f81480i.getInterpolator().getInterpolation(fElapsedRealtime) * 100.0f));
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
