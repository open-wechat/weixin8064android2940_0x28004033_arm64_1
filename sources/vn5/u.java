package vn5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class u extends rn5.p {

    /* renamed from: d, reason: collision with root package name */
    public final co5.b f385187d = new co5.b();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f385188e;

    public u(v vVar, t tVar) {
        this.f385188e = vVar;
    }

    @Override // rn5.s
    public boolean b() {
        return this.f385187d.b();
    }

    @Override // rn5.s
    public void c() {
        this.f385187d.c();
    }

    @Override // rn5.p
    public rn5.s d(tn5.a aVar) {
        aVar.call();
        return co5.g.f25601a;
    }

    @Override // rn5.p
    public rn5.s e(tn5.a aVar, long j16, TimeUnit timeUnit) throws InterruptedException {
        long jNow = this.f385188e.now() + timeUnit.toMillis(j16);
        if (!b()) {
            long jA = jNow - a();
            if (jA > 0) {
                try {
                    Thread.sleep(jA);
                } catch (InterruptedException e16) {
                    Thread.currentThread().interrupt();
                    if (e16 instanceof RuntimeException) {
                        throw ((RuntimeException) e16);
                    }
                    if (e16 instanceof Error) {
                        throw ((Error) e16);
                    }
                    throw new RuntimeException(e16);
                }
            }
            if (!b()) {
                aVar.call();
            }
        }
        return co5.g.f25601a;
    }
}
