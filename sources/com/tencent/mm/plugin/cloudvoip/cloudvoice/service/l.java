package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class l implements wk.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f90497a;

    public l(o oVar) {
        this.f90497a = oVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        synchronized (this.f90497a.f90536g) {
            c(bArr, i16);
        }
    }

    public final void c(byte[] bArr, int i16) {
        o oVar = this.f90497a;
        int i17 = oVar.f90537h + 1;
        oVar.f90537h = i17;
        if (i17 % 50 == 0) {
            oVar.f90537h = 0;
            int length = bArr.length;
        }
        if (oVar.f90533d == 2) {
            p pVar = oVar.f90530a;
            com.tencent.mm.plugin.voip.model.e eVar = pVar.f90599c.f306053l;
            if (eVar != null) {
                if (oVar.f90534e <= 10) {
                    oVar.f90534e = 92;
                }
                int iA = ((oVar.f90534e * 3) + ((eVar != null ? eVar.a() : -1) + 24)) / 4;
                oVar.f90534e = iA;
                if (oVar.f90535f == 1) {
                    com.tencent.mm.plugin.voip.model.e eVar2 = pVar.f90599c.f306053l;
                    int i18 = eVar2 != null ? (eVar2.f166356J / eVar2.f166370n) * eVar2.f166369m : -1;
                    if (i18 >= iA) {
                        i18 -= iA;
                    }
                    oVar.f90534e = i18;
                    oVar.f90535f = 0;
                } else {
                    oVar.f90534e = 0;
                }
                if (1 == oVar.f90538i) {
                    oVar.f90538i = 0;
                    oVar.f90539j = System.currentTimeMillis();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioMgr", "amyfwang,first record", null);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j16 = jCurrentTimeMillis - oVar.f90539j;
                    if (j16 > 1000) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioMgr", "amyfwang,error,deltaTime:" + j16, null);
                    }
                    oVar.f90539j = jCurrentTimeMillis;
                }
                o2 o2Var = o2.INSTANCE;
                int length2 = bArr.length;
                int i19 = oVar.f90534e;
                o2Var.getClass();
                g0.f90470c.SendAudioData(bArr, length2, i19);
            }
        }
    }
}
