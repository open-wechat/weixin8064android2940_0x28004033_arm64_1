package com.tencent.mm.plugin.downloader.model;

import android.content.Context;

/* loaded from: classes.dex */
public class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f91736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f91737e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f91738f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f91739g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ hx.n1 f91740h;

    public o2(Context context, long j16, boolean z16, boolean z17, hx.n1 n1Var) {
        this.f91736d = context;
        this.f91737e = j16;
        this.f91738f = z16;
        this.f91739g = z17;
        this.f91740h = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1.f(this.f91736d, this.f91737e, this.f91738f, this.f91739g, false, new n2(this));
    }
}
