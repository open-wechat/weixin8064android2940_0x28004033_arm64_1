package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public class s1 implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f90653a;

    public s1(o2 o2Var) {
        this.f90653a = o2Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.j
    public void a(int i16, ByteBuffer byteBuffer, int i17, int i18, int i19) throws MediaCodec.CryptoException {
        o2 o2Var = this.f90653a;
        c0 c0Var = (c0) o2Var.I1.get(Integer.valueOf(i16));
        long jNanoTime = System.nanoTime() / 1000;
        if (c0Var == null) {
            String str = (String) o2Var.E1.get(Integer.valueOf(i16));
            try {
                o oVar = o2Var.f90565g;
                c0Var = new c0(str, i17, i18, new b0(oVar.f90545p, oVar.f90546q), jNanoTime);
                o2Var.I1.put(Integer.valueOf(i16), c0Var);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceService", "Failed to init muxer %s", e16);
                return;
            }
        }
        if (byteBuffer == null) {
            return;
        }
        try {
            byteBuffer.flip();
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.get(bArr);
            int i26 = i17 * i18;
            int i27 = i26 / 4;
            byte[] bArr2 = new byte[iRemaining];
            System.arraycopy(bArr, 0, bArr2, 0, i26);
            for (int i28 = 0; i28 < i27; i28++) {
                int i29 = (i28 * 2) + i26;
                bArr2[i29] = bArr[i26 + i28];
                bArr2[i29 + 1] = bArr[i26 + i27 + i28];
            }
            c0Var.b(bArr2, jNanoTime);
        } catch (IllegalStateException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceService", "Failed to encode video %s", e17);
        }
    }
}
