package com.tencent.mm.vfs;

/* loaded from: classes7.dex */
public class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f199836d;

    /* renamed from: e */
    public final /* synthetic */ xu4.f f199837e;

    /* renamed from: f */
    public final /* synthetic */ long f199838f;

    /* renamed from: g */
    public final /* synthetic */ long f199839g;

    /* renamed from: h */
    public final /* synthetic */ long f199840h;

    /* renamed from: i */
    public final /* synthetic */ s0 f199841i;

    public r0(s0 s0Var, String str, xu4.f fVar, long j16, long j17, long j18) {
        this.f199841i = s0Var;
        this.f199836d = str;
        this.f199837e = fVar;
        this.f199838f = j16;
        this.f199839g = j17;
        this.f199840h = j18;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        s0 s0Var = this.f199841i;
        String str = !s0Var.f199855e ? "m2-before" : "m-before";
        ql3.f fVar = ql3.f.INSTANCE;
        String str2 = this.f199836d;
        xu4.f fVar2 = this.f199837e;
        String strJ = fVar2.j();
        long j16 = this.f199838f;
        Long lValueOf = Long.valueOf(j16);
        long j17 = this.f199839g;
        Long lValueOf2 = Long.valueOf(j17);
        long j18 = this.f199840h;
        fVar.c(25824, str2, strJ, lValueOf, 0, lValueOf2, str, 0, Long.valueOf(j18), 0, 0, 0, 1, 0);
        boolean zX = fVar2.x();
        com.tencent.mm.sdk.platformtools.m2.j("VFS.DiskFileStatistics", "vacuumRet = " + zX, null);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jF = fVar2.f();
        long j19 = (j16 - j17) / jCurrentTimeMillis2;
        String str3 = !s0Var.f199855e ? "m2-" : "m-";
        fVar.c(25824, this.f199836d, fVar2.j(), Long.valueOf(j16), 0, Long.valueOf(j17), str3 + zX, Long.valueOf(jF), Long.valueOf(j18), Long.valueOf(j16 - jF), Long.valueOf(jCurrentTimeMillis2), 0, 1, Long.valueOf(j19));
    }
}
