package com.tencent.mm.pluginsdk.model;

/* loaded from: classes14.dex */
public final class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f178974d;

    /* renamed from: e */
    public final /* synthetic */ int f178975e;

    /* renamed from: f */
    public final /* synthetic */ long f178976f;

    public d0(String str, int i16, long j16) {
        this.f178974d = str;
        this.f178975e = i16;
        this.f178976f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var;
        c0 c0Var = (c0) g0.f179012b.get(this.f178974d);
        if (c0Var == null || (b0Var = (b0) c0Var.f178964f.get(Integer.valueOf(this.f178975e))) == null) {
            return;
        }
        int i16 = b0Var.f178953a;
        if (i16 == 2 || i16 == 3) {
            if (i16 == 2 && this.f178976f < 0) {
                System.currentTimeMillis();
            }
            b0Var.f178953a = 4;
        }
    }
}
