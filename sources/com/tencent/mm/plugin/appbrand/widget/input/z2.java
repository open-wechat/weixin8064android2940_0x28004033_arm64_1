package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public final class z2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a3 f86477d;

    /* renamed from: e */
    public final /* synthetic */ int f86478e;

    /* renamed from: f */
    public final /* synthetic */ int f86479f;

    public z2(a3 a3Var, int i16, int i17) {
        this.f86477d = a3Var;
        this.f86478e = i16;
        this.f86479f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        a3 a3Var = this.f86477d;
        a3Var.getClass();
        int i17 = this.f86478e;
        if (i17 < 0 || (i16 = this.f86479f) < 0 || i17 > i16) {
            return;
        }
        try {
            a3Var.f86020w.setSelection(i17, i16);
        } catch (Exception unused) {
        }
    }
}
