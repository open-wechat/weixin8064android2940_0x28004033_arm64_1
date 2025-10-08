package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.media.AudioManager;
import android.media.AudioTrack;
import java.io.IOException;
import wq4.o40;

/* loaded from: classes13.dex */
public class d1 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f90454a;

    public d1(o2 o2Var) {
        this.f90454a = o2Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object a(int i16, Object obj) {
        AudioTrack audioTrack;
        com.tencent.mm.plugin.voip.model.e eVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "onResult", null);
        if (this.f90454a.T) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "call end, stop ring", null);
            od4.k0 k0Var = this.f90454a.f90567i;
            if (k0Var != null) {
                k0Var.f();
            }
        }
        o0.f90553d = this.f90454a.f90565g.f90530a.f90599c.e();
        o oVar = this.f90454a.f90565g;
        int streamVolume = 0;
        o0.f90554e = oVar.f90531b == null ? 0 : oVar.f90531b.f392677e;
        com.tencent.mm.plugin.voip.model.e eVar2 = this.f90454a.f90565g.f90530a.f90599c.f306053l;
        int i17 = -1;
        o0.f90555f = eVar2 != null ? eVar2.g() : -1;
        o oVar2 = this.f90454a.f90565g;
        o0.f90556g = oVar2.f90530a.f90599c.f306052k ? 1 : 0;
        o0.f90557h = oVar2.f90531b == null ? 0 : oVar2.f90531b.b();
        p pVar = this.f90454a.f90565g.f90530a;
        o0.f90558i = (pVar == null || (eVar = pVar.f90599c.f306053l) == null) ? 0 : eVar.M;
        com.tencent.mm.plugin.voip.model.e eVar3 = pVar.f90599c.f306053l;
        if (eVar3 != null) {
            AudioManager audioManager = (AudioManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("audio");
            if (audioManager != null && (audioTrack = eVar3.f166371o) != null) {
                streamVolume = audioManager.getStreamVolume(audioTrack.getStreamType());
            }
            i17 = streamVolume;
        }
        o0.f90559j = i17;
        o40 o40Var = new o40();
        o40Var.f406235d = o0.f90550a;
        o40Var.f406237f = o0.f90551b;
        o40Var.f406238g = o0.f90552c;
        o40Var.f406246r = o0.f90557h;
        o40Var.f406251w = o0.f90558i;
        o40Var.f406245q = o0.f90556g;
        o40Var.f406241m = o0.f90554e;
        o40Var.f406239h = o0.f90553d;
        o40Var.f406242n = o0.f90555f;
        o40Var.f406247s = o0.f90559j;
        this.f90454a.m(new c1(this, i16));
        return o40Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public /* bridge */ /* synthetic */ Object b(byte[] bArr) {
        return null;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public byte[] c(Object obj) {
        o40 o40Var = (o40) obj;
        if (o40Var != null) {
            try {
                return o40Var.toByteArray();
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenVoice.OpenVoiceService", e16, "hy: error when convert to byte array", new Object[0]);
            }
        }
        return new byte[0];
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public boolean d() {
        return true;
    }
}
