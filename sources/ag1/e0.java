package ag1;

/* loaded from: classes14.dex */
public class e0 implements hg1.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f3007a;

    public e0(c0 c0Var) {
        this.f3007a = c0Var;
    }

    public void a(hg1.a0 a0Var) {
        if (s.f3056r.f3055k.get() > this.f3007a.f2999k) {
            while (true) {
                long j16 = s.f3056r.f3055k.get();
                c0 c0Var = this.f3007a;
                if (j16 <= c0Var.f2999k) {
                    break;
                }
                c0Var.f2998j.b();
                this.f3007a.f2998j.a(500L);
            }
        }
        a0Var.P();
        r rVar = s.f3056r;
        rVar.f3055k.addAndGet(a0Var.f261314y.value == null ? 0 : r6.length);
        rVar.f3050f.c();
    }
}
