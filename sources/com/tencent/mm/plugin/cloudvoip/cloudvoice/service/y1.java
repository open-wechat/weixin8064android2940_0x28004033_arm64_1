package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes8.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ no1.b f90698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f90699e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f90700f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f90701g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f90702h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f90703i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b f90704m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b f90705n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ o2 f90706o;

    public y1(o2 o2Var, no1.b bVar, b bVar2, b bVar3, b bVar4, b bVar5, b bVar6, b bVar7, b bVar8) {
        this.f90706o = o2Var;
        this.f90698d = bVar;
        this.f90699e = bVar2;
        this.f90700f = bVar3;
        this.f90701g = bVar4;
        this.f90702h = bVar5;
        this.f90703i = bVar6;
        this.f90704m = bVar7;
        this.f90705n = bVar8;
    }

    @Override // java.lang.Runnable
    public void run() {
        o2 o2Var = this.f90706o;
        o2Var.T = false;
        o2.a(o2Var, this.f90698d, this.f90699e, this.f90700f, this.f90701g, this.f90702h, this.f90703i, this.f90704m, this.f90705n);
    }
}
