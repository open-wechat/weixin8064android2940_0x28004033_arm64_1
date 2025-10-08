package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes4.dex */
public class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f94128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f94129e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u1 f94130f;

    public t1(u1 u1Var, int i16, int i17) {
        this.f94130f = u1Var;
        this.f94128d = i16;
        this.f94129e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f94129e;
        u1 u1Var = this.f94130f;
        int i17 = this.f94128d;
        if (i17 == 0 && (i16 == 0 || i16 == 4)) {
            u1Var.f94142a.L6(2);
            return;
        }
        if (i16 != 4) {
            u1Var.f94142a.L6(4);
        } else if (i17 == 90000) {
            u1Var.f94142a.L6(3);
        } else {
            u1Var.f94142a.L6(5);
        }
    }
}
