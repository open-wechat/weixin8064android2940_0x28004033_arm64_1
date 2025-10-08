package com.tencent.mm.plugin.voip.model;

import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f166883d;

    public y2(e3 e3Var) {
        this.f166883d = e3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e3 e3Var = this.f166883d;
        int iB = e3Var.f166394a.A.b();
        byte[] bArrArray = ByteBuffer.allocate(4).putInt(iB).array();
        e3Var.f166394a.f166478x.setJNIAppCmd(16, bArrArray, bArrArray.length);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "audio play volume: %d", Integer.valueOf(iB));
    }
}
