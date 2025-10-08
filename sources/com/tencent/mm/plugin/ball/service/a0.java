package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class a0 implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87709a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f87710b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f87711c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f87713e;

    public a0(s sVar, BallInfo ballInfo, int i16, int i17, int i18, int i19) {
        this.f87709a = ballInfo;
        this.f87710b = i16;
        this.f87711c = i17;
        this.f87712d = i18;
        this.f87713e = i19;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        ((zh1.a0) nVar).k(this.f87709a, this.f87710b, this.f87711c, this.f87712d, this.f87713e);
        return false;
    }
}
