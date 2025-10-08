package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes8.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ no1.b f90726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f90727e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f90728f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f90729g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f90730h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f90731i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b f90732m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b f90733n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ o2 f90734o;

    public z1(o2 o2Var, no1.b bVar, b bVar2, b bVar3, b bVar4, b bVar5, b bVar6, b bVar7, b bVar8) {
        this.f90734o = o2Var;
        this.f90726d = bVar;
        this.f90727e = bVar2;
        this.f90728f = bVar3;
        this.f90729g = bVar4;
        this.f90730h = bVar5;
        this.f90731i = bVar6;
        this.f90732m = bVar7;
        this.f90733n = bVar8;
    }

    @Override // java.lang.Runnable
    public void run() {
        o2 o2Var = this.f90734o;
        o2Var.T = true;
        no1.b bVar = this.f90726d;
        bVar.f312975i = 480;
        bVar.f312976j = 640;
        o2.a(o2Var, bVar, this.f90727e, this.f90728f, this.f90729g, this.f90730h, this.f90731i, this.f90732m, this.f90733n);
    }
}
