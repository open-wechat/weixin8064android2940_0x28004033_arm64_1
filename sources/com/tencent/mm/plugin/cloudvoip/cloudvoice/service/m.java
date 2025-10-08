package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.media.MediaCodec;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes13.dex */
public class m implements com.tencent.mm.plugin.voip.model.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f90503a;

    public m(o oVar) {
        this.f90503a = oVar;
    }

    @Override // com.tencent.mm.plugin.voip.model.b
    public int a(byte[] bArr, int i16) throws MediaCodec.CryptoException {
        o oVar = this.f90503a;
        if (oVar.f90533d != 2) {
            return -1;
        }
        o2.INSTANCE.getClass();
        int iGetAudioData = g0.f90470c.GetAudioData(bArr, i16);
        Iterator it = oVar.f90549t.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it5 = ((u1) ((n) ((Map.Entry) it.next()).getValue())).f90665a.I1.entrySet().iterator();
            while (it5.hasNext()) {
                try {
                    ((c0) ((Map.Entry) it5.next()).getValue()).a(bArr, System.nanoTime() / 1000);
                } catch (IllegalStateException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceService", "Failed to encode audio %s", e16);
                }
            }
        }
        if (oVar.f90540k) {
            return -10086;
        }
        return iGetAudioData < 0 ? -1 : 0;
    }
}
