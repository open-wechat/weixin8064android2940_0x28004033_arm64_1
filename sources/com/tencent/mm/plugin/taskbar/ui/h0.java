package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f162715d;

    /* renamed from: e */
    public final /* synthetic */ int f162716e;

    /* renamed from: f */
    public final /* synthetic */ z f162717f;

    public h0(z zVar, boolean z16, int i16) {
        this.f162717f = zVar;
        this.f162715d = z16;
        this.f162716e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        z zVar = this.f162717f;
        zVar.f162854J = this.f162715d;
        zVar.a(this.f162716e);
    }
}
