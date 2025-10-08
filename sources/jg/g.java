package jg;

/* loaded from: classes8.dex */
public class g implements a {

    /* renamed from: d, reason: collision with root package name */
    public final a f279781d;

    public g(long j16, a aVar) {
        this.f279781d = aVar;
    }

    @Override // jg.a
    public void a() {
        this.f279781d.a();
    }

    @Override // jg.a
    public boolean d() {
        return this.f279781d.d();
    }

    @Override // jg.a
    public String e() {
        return this.f279781d.e();
    }

    @Override // jg.a
    public boolean h() {
        return this.f279781d.h();
    }

    @Override // jg.a
    public void j(Runnable runnable, boolean z16) {
        a aVar = this.f279781d;
        if (aVar.h()) {
            runnable.run();
        } else {
            aVar.j(runnable, z16);
        }
    }
}
