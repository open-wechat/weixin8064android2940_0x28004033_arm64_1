package vn5;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes14.dex */
public final class e extends rn5.p {

    /* renamed from: e, reason: collision with root package name */
    public final c f385115e;

    /* renamed from: f, reason: collision with root package name */
    public final f f385116f;

    /* renamed from: d, reason: collision with root package name */
    public final co5.c f385114d = new co5.c();

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f385117g = new AtomicBoolean();

    public e(c cVar) {
        f fVar;
        f fVar2;
        this.f385115e = cVar;
        if (cVar.f385107d.f25597e) {
            fVar2 = g.f385123h;
        } else {
            while (true) {
                if (cVar.f385106c.isEmpty()) {
                    fVar = new f(cVar.f385104a);
                    cVar.f385107d.a(fVar);
                    break;
                } else {
                    fVar = (f) cVar.f385106c.poll();
                    if (fVar != null) {
                        break;
                    }
                }
            }
            fVar2 = fVar;
        }
        this.f385116f = fVar2;
    }

    @Override // rn5.s
    public boolean b() {
        return this.f385114d.f25597e;
    }

    @Override // rn5.s
    public void c() {
        if (this.f385117g.compareAndSet(false, true)) {
            c cVar = this.f385115e;
            cVar.getClass();
            long jNanoTime = System.nanoTime() + cVar.f385105b;
            f fVar = this.f385116f;
            fVar.f385120o = jNanoTime;
            cVar.f385106c.offer(fVar);
        }
        this.f385114d.c();
    }

    @Override // rn5.p
    public rn5.s d(tn5.a aVar) {
        return e(aVar, 0L, null);
    }

    @Override // rn5.p
    public rn5.s e(tn5.a aVar, long j16, TimeUnit timeUnit) {
        if (this.f385114d.f25597e) {
            return co5.g.f25601a;
        }
        c0 c0VarH = this.f385116f.h(new d(this, aVar), j16, timeUnit);
        this.f385114d.a(c0VarH);
        c0VarH.f385110d.a(new b0(c0VarH, this.f385114d));
        return c0VarH;
    }
}
