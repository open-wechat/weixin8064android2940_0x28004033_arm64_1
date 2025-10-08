package com.tencent.mm.plugin.backup.roambackup;

/* loaded from: classes7.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f87141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f87142e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f87143f;

    public a0(long j16, int i16, String str) {
        this.f87141d = j16;
        this.f87142e = i16;
        this.f87143f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ut.o1 o1Var = (ut.o1) bv4.n0.c(ut.o1.class);
        long j16 = this.f87141d;
        o1Var.ma(j16);
        di5.q qVar = q0.f87261f;
        if (qVar != null) {
            qVar.invoke(Long.valueOf(j16), Integer.valueOf(this.f87142e), Boolean.TRUE);
        }
        q0.a(q0.f87256a, this.f87141d, this.f87143f, bh1.b.f15871d, this.f87142e);
    }
}
