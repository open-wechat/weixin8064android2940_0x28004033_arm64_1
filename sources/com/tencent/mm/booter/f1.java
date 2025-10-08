package com.tencent.mm.booter;

/* loaded from: classes10.dex */
public final class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f60445d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f60446e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f60447f;

    public f1(a1 a1Var, String str, long j16) {
        this.f60445d = a1Var;
        this.f60446e = str;
        this.f60447f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f60445d.f60390c;
        String str = this.f60446e;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f60445d.f60389b);
        sb6.append('-');
        sb6.append(this.f60445d.f60388a);
        String string = sb6.toString();
        a1 a1Var = this.f60445d;
        zn.a.a(1, "notifyDisorderJump", null, null, str, string, String.valueOf(a1Var.f60389b - a1Var.f60388a), String.valueOf(this.f60445d.f60390c));
        ((rd5.t0) rd5.t0.f344539d).j(new e1(i16, this.f60447f, this.f60446e), 60000L);
    }
}
