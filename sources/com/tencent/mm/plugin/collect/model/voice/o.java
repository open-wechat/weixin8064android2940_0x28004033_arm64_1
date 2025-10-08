package com.tencent.mm.plugin.collect.model.voice;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.UnsupportedEncodingException;

/* loaded from: classes10.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f90778d;

    public o(p pVar, n nVar) {
        this.f90778d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        p pVar = this.f90778d;
        try {
            pVar.f90783e = pVar.f90783e.replaceAll("[^0-9a-zA-Z\u4e00-\u9fa5.?!,;:\u3002\uff1f\uff01\uff0c\u3001\uff1b\uff1a@%&/]+", "");
            String str = pVar.f90783e;
            float f16 = pVar.f90787i;
            float f17 = pVar.f90788j;
            SynthesizerNative synthesizerNative = pVar.f90782d;
            byte[] bytes = pVar.f90783e.getBytes(rv.f32703b);
            byte[] bArr = pVar.f90786h;
            pVar.getClass();
            int i16 = synthesizerNative.readmoney(bytes, bArr, 256000, pVar.f90787i, pVar.f90788j);
            if (i16 != -1) {
                byte[] bArr2 = new byte[i16];
                System.arraycopy(pVar.f90786h, 0, bArr2, 0, i16);
                if (!pVar.f90785g) {
                    Message messageObtainMessage = pVar.f90789k.obtainMessage(0);
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("data", bArr2);
                    messageObtainMessage.setData(bundle);
                    pVar.f90789k.sendMessage(messageObtainMessage);
                    m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "Synthesizer run success", null);
                }
            } else {
                m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "Synthesizer run fail", null);
                q3 q3Var = pVar.f90789k;
                q3Var.sendMessage(q3Var.obtainMessage(-1));
            }
        } catch (Exception e16) {
            m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "SynthesizerRunnable Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            q3 q3Var2 = pVar.f90789k;
            q3Var2.sendMessage(q3Var2.obtainMessage(-1));
        }
    }
}
