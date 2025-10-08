package com.tencent.mm.modelimage;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f66906d;

    public f1(r1 r1Var, long j16) {
        this.f66906d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentHashMap concurrentHashMap = v1.f67090a;
        long j16 = this.f66906d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendImgSpeeder", "removeImgUploadingOffset %s", Long.valueOf(j16));
        v1.f67090a.remove(Long.valueOf(j16));
    }
}
