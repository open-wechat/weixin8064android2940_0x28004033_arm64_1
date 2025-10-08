package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class z implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87844a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f87845b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f87846c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f87848e;

    public z(s sVar, BallInfo ballInfo, int i16, int i17, int i18, int i19) {
        this.f87844a = ballInfo;
        this.f87845b = i16;
        this.f87846c = i17;
        this.f87847d = i18;
        this.f87848e = i19;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        ((zh1.a0) nVar).k(this.f87844a, this.f87845b, this.f87846c, this.f87847d, this.f87848e);
        return false;
    }
}
