package mr2;

/* loaded from: classes12.dex */
public final class d implements fw4.b {

    /* renamed from: d, reason: collision with root package name */
    public final md0.v f306325d;

    public d(md0.v pageAnimObserver) {
        kotlin.jvm.internal.o.g(pageAnimObserver, "pageAnimObserver");
        this.f306325d = pageAnimObserver;
    }

    @Override // fw4.b
    public void onPageEnterAnimBegin() {
        this.f306325d.b();
    }

    @Override // fw4.b
    public void onPageEnterAnimEnd() {
        this.f306325d.e();
    }

    @Override // fw4.b
    public void onPageExitAnimBegin() {
        this.f306325d.d();
    }

    @Override // fw4.b
    public void onPageExitAnimEnd() {
        this.f306325d.a();
    }

    @Override // fw4.b
    public void onPagePopEnterAnimBegin() {
        this.f306325d.h();
    }

    @Override // fw4.b
    public void onPagePopEnterAnimEnd() {
        this.f306325d.c();
    }

    @Override // fw4.b
    public void onPagePopExitAnimBegin() {
        this.f306325d.f();
    }

    @Override // fw4.b
    public void onPagePopExitAnimEnd() {
        this.f306325d.g();
    }
}
