package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class j1 implements wk.v {

    /* renamed from: a */
    public final /* synthetic */ i1 f166636a;

    public j1(i1 i1Var) {
        this.f166636a = i1Var;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        i1 i1Var = this.f166636a;
        if (i17 == 4 || i17 == 3 || i17 == 2) {
            i1Var.f166547d.f166480z.Q();
        } else if (i17 == 15) {
            if (eo.h.c(31)) {
                i1Var.f166547d.f166480z.a0();
            } else {
                i1Var.f166547d.f166480z.Q();
            }
        }
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        synchronized (this.f166636a.f166551h) {
            c(bArr, i16);
        }
    }

    public final void c(byte[] bArr, int i16) {
        e eVar = this.f166636a.f166544a;
        i1 i1Var = this.f166636a;
        if (i1Var.f166546c != 2 || eVar == null) {
            return;
        }
        if (i1Var.f166550g == 1) {
            i1Var.f166548e = System.currentTimeMillis();
            i1 i1Var2 = this.f166636a;
            i1Var2.f166549f = i1Var2.f166548e;
            i1Var2.f166550g = 0;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            i1 i1Var3 = this.f166636a;
            long j16 = i1Var3.f166549f;
            i1Var3.f166548e = jCurrentTimeMillis;
        }
        i1 i1Var4 = this.f166636a;
        if (1 == i1Var4.f166560q) {
            i1Var4.f166560q = 0;
            i1Var4.f166562s = System.currentTimeMillis();
            nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "amyfwang,first record");
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j17 = jCurrentTimeMillis2 - this.f166636a.f166562s;
            if (j17 > 1000) {
                nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "amyfwang,error,record deltaTime:" + j17);
            }
            this.f166636a.f166562s = jCurrentTimeMillis2;
        }
        wk.w wVar = this.f166636a.f166545b;
        if (wVar != null) {
            i1 i1Var5 = this.f166636a;
            if (i1Var5.B != 1) {
                i1Var5.f166547d.f166478x.f166824n0 = wVar.c();
                this.f166636a.f166547d.f166478x.recordCallback(bArr, i16);
            }
        }
    }
}
