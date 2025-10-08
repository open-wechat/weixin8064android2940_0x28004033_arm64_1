package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import wq4.ps3;

/* loaded from: classes13.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f90463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f90464e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f90465f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f90466g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g2 f90467h;

    public f2(g2 g2Var, int i16, int i17, com.tencent.mm.modelbase.o oVar, String str) {
        this.f90467h = g2Var;
        this.f90463d = i16;
        this.f90464e = i17;
        this.f90465f = oVar;
        this.f90466g = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.protobuf.f fVar;
        g2 g2Var = this.f90467h;
        int i16 = this.f90464e;
        int i17 = this.f90463d;
        if (i17 == 0 && i16 == 0 && (fVar = this.f90465f.f66621b.f66604a) != null) {
            o2 o2Var = g2Var.f90476c;
            long j16 = ((ps3) fVar).f407603d;
            o2Var.X = j16;
            o2.b(o2Var, j16, g2Var.f90475b, g2Var.f90474a);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceService", "hy: getroomId fail, errType:" + i17 + ",errCode:" + i16, null);
        o2 o2Var2 = g2Var.f90476c;
        b bVar = g2Var.f90474a;
        String str = String.format("join room failed. errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i16), this.f90466g);
        o2 o2Var3 = o2.INSTANCE;
        o2Var2.c(bVar, -10088, -10, str);
    }
}
