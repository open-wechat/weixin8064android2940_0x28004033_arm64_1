package com.tencent.mm.console;

/* loaded from: classes10.dex */
public class y4 implements io1.f0 {
    public y4(z4 z4Var) {
    }

    @Override // io1.f0
    public void a(float f16, long j16, long j17, long j18, long j19, long j26, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "compressOriginalMediaAsync, progress = " + f16 + ", compressedSize = " + j16 + ", sendCompressedSize = " + j17 + ", recvCompressedSize = " + j18 + ", sendExpectedSize = " + j19 + ", recvExpectedSize = " + j26 + ", finished = " + z16, null);
        if (z16) {
            io1.l0 l0Var = io1.l0.f271564a;
            io1.l0.f271572i.remove(this);
        }
    }
}
