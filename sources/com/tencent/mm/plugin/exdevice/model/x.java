package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes10.dex */
public class x extends yv1.q {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f93553b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f93554c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f93555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f93556e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(d0 d0Var, int i16, String str, long j16, boolean z16) {
        super(i16);
        this.f93556e = d0Var;
        this.f93553b = str;
        this.f93554c = j16;
        this.f93555d = z16;
    }

    @Override // yv1.q
    public void a() {
        d0 d0Var = this.f93556e;
        d0Var.f93320a.f439963d = null;
        d0Var.c(this.f93553b, this.f93554c, this.f439957a, this.f93555d);
    }
}
