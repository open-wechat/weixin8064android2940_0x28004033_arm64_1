package j1;

/* loaded from: classes12.dex */
public final class n2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.p f275721d;

    /* renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f275722e;

    /* renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.q2 f275723f;

    public n2(th5.l parentCoroutineContext, di5.p task) {
        kotlin.jvm.internal.o.g(parentCoroutineContext, "parentCoroutineContext");
        kotlin.jvm.internal.o.g(task, "task");
        this.f275721d = task;
        this.f275722e = kotlinx.coroutines.y0.a(parentCoroutineContext);
    }

    @Override // j1.d4
    public void a() throws Throwable {
        kotlinx.coroutines.q2 q2Var = this.f275723f;
        if (q2Var != null) {
            ((kotlinx.coroutines.b3) q2Var).b(kotlinx.coroutines.d2.a("Old job was still running!", null));
        }
        this.f275723f = kotlinx.coroutines.l.d(this.f275722e, null, null, this.f275721d, 3, null);
    }

    @Override // j1.d4
    public void c() {
        kotlinx.coroutines.q2 q2Var = this.f275723f;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f275723f = null;
    }

    @Override // j1.d4
    public void d() {
        kotlinx.coroutines.q2 q2Var = this.f275723f;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f275723f = null;
    }
}
