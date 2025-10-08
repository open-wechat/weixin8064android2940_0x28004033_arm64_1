package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class q implements wk.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f140943a;

    public q(s sVar) {
        this.f140943a = sVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        synchronized (this.f140943a.f140965h) {
            c(bArr, i16);
        }
    }

    public final void c(byte[] bArr, int i16) {
        int iA;
        s sVar = this.f140943a;
        int i17 = sVar.f140966i + 1;
        sVar.f140966i = i17;
        if (i17 % 50 == 0) {
            sVar.f140966i = 0;
            int length = bArr.length;
        }
        if (sVar.f140962e == 2) {
            t tVar = sVar.f140958a;
            if (tVar.f140990c != null) {
                if (sVar.f140963f <= 10) {
                    sVar.f140963f = 92;
                }
                r73.f fVar = com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J;
                int i18 = -1;
                if (fVar != null) {
                    com.tencent.mm.plugin.voip.model.e eVar = fVar.f342959k;
                    iA = eVar != null ? eVar.a() : -1;
                } else {
                    iA = 0;
                }
                sVar.f140963f = ((sVar.f140963f * 3) + (iA + 24)) / 4;
                if (sVar.f140964g == 1) {
                    tVar.getClass();
                    r73.f fVar2 = com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J;
                    if (fVar2 != null) {
                        com.tencent.mm.plugin.voip.model.e eVar2 = fVar2.f342959k;
                        if (eVar2 != null) {
                            i18 = (eVar2.f166356J / eVar2.f166370n) * eVar2.f166369m;
                        }
                    } else {
                        i18 = 0;
                    }
                    int i19 = sVar.f140963f;
                    if (i18 >= i19) {
                        i18 -= i19;
                    }
                    sVar.f140963f = i18;
                    sVar.f140964g = 0;
                } else {
                    sVar.f140963f = 0;
                }
                if (1 == sVar.f140967j) {
                    sVar.f140967j = 0;
                    sVar.f140968k = System.currentTimeMillis();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioMgr", "amyfwang,first record", null);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j16 = jCurrentTimeMillis - sVar.f140968k;
                    if (j16 > 1000) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioMgr", "amyfwang,error,deltaTime:" + j16, null);
                    }
                    sVar.f140968k = jCurrentTimeMillis;
                }
                i4 i4Var = i4.INSTANCE;
                int length2 = bArr.length;
                int i26 = sVar.f140963f;
                i4Var.getClass();
                g0.f140784c.SendAudioData(bArr, length2, i26);
            }
        }
    }
}
