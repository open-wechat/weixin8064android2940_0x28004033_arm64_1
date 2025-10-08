package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class r2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t2 f90641d;

    /* renamed from: e */
    public final /* synthetic */ int f90642e;

    /* renamed from: f */
    public final /* synthetic */ int f90643f;

    /* renamed from: g */
    public final /* synthetic */ String f90644g;

    /* renamed from: h */
    public final /* synthetic */ q2 f90645h;

    /* renamed from: i */
    public final /* synthetic */ boolean f90646i;

    public r2(u2 u2Var, t2 t2Var, int i16, int i17, String str, q2 q2Var, boolean z16) {
        this.f90641d = t2Var;
        this.f90642e = i16;
        this.f90643f = i17;
        this.f90644g = str;
        this.f90645h = q2Var;
        this.f90646i = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f90641d.a(this.f90642e, this.f90643f, this.f90644g, this.f90645h, this.f90646i);
    }
}
