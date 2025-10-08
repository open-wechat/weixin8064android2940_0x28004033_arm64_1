package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes10.dex */
public class w extends yv1.q {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f93534b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f93535c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f93536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f93537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(d0 d0Var, int i16, String str, long j16, boolean z16) {
        super(i16);
        this.f93537e = d0Var;
        this.f93534b = str;
        this.f93535c = j16;
        this.f93536d = z16;
    }

    @Override // yv1.q
    public void a() {
        d0 d0Var = this.f93537e;
        d0Var.f93320a.f439963d = null;
        d0Var.c(this.f93534b, this.f93535c, this.f439957a, this.f93536d);
    }
}
