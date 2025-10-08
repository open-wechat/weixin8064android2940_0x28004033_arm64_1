package com.tencent.mm.plugin.downloader.model;

/* loaded from: classes9.dex */
public class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f91694d;

    /* renamed from: e */
    public final /* synthetic */ String f91695e;

    /* renamed from: f */
    public final /* synthetic */ long f91696f;

    /* renamed from: g */
    public final /* synthetic */ long f91697g;

    /* renamed from: h */
    public final /* synthetic */ l0 f91698h;

    public j0(l0 l0Var, long j16, String str, long j17, long j18) {
        this.f91698h = l0Var;
        this.f91694d = j16;
        this.f91695e = str;
        this.f91696f = j17;
        this.f91697g = j18;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (g1 g1Var : l0.a(this.f91698h)) {
            g1Var.n(this.f91694d, this.f91695e, this.f91696f, this.f91697g);
        }
    }
}
