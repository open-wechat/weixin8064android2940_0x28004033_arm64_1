package com.tencent.mm.plugin.appbrand.jsapi.audio;

/* loaded from: classes8.dex */
public class w2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f74835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3 f74836e;

    public w2(b3 b3Var, boolean z16) {
        this.f74836e = b3Var;
        this.f74835d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f74836e.D(this.f74835d);
    }
}
