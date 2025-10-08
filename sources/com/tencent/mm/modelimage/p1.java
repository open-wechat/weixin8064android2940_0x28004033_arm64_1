package com.tencent.mm.modelimage;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f67024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f67025e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f67026f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r1 f67027g;

    public p1(r1 r1Var, long j16, int i16, int i17) {
        this.f67027g = r1Var;
        this.f67024d = j16;
        this.f67025e = i16;
        this.f67026f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f67025e;
        long j16 = i16;
        int i17 = this.f67026f;
        long j17 = i17;
        ConcurrentHashMap concurrentHashMap = v1.f67090a;
        long j18 = this.f67024d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendImgSpeeder", "updateImgUploadingOffset %s, %s, %s", Long.valueOf(j18), Long.valueOf(j16), Long.valueOf(j17));
        ConcurrentHashMap concurrentHashMap2 = v1.f67090a;
        u1 u1Var = concurrentHashMap2.containsKey(Long.valueOf(j18)) ? (u1) concurrentHashMap2.get(Long.valueOf(j18)) : new u1();
        u1Var.f67087b = j17;
        u1Var.f67086a = j16;
        concurrentHashMap2.put(Long.valueOf(j18), u1Var);
        r1 r1Var = this.f67027g;
        r1Var.f67050e.S(i17, i16, r1Var);
    }
}
