package de2;

/* loaded from: classes3.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f210510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f210511e;

    public s(k4 k4Var) {
        this.f210511e = k4Var;
    }

    public final boolean a() {
        return this.f210510d;
    }

    public final void b(boolean z16) {
        this.f210510d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f210510d = false;
        k4 k4Var = this.f210511e;
        com.tencent.mm.sdk.platformtools.m2.j(k4Var.f210430f, "closeMicHeartRunnable invoke", null);
        yb2.e.f433609g.a(k4Var.f389186a, 1, null);
    }
}
