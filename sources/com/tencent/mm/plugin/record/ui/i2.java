package com.tencent.mm.plugin.record.ui;

/* loaded from: classes4.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f146196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f146197e;

    public i2(j2 j2Var, int i16) {
        this.f146197e = j2Var;
        this.f146196d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f146197e.f146205g.f146118d.d(this.f146196d, false);
    }
}
