package e5;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f218636a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final q f218637b;

    /* renamed from: c, reason: collision with root package name */
    public volatile i5.i f218638c;

    public w(q qVar) {
        this.f218637b = qVar;
    }

    public i5.i a() {
        this.f218637b.a();
        if (!this.f218636a.compareAndSet(false, true)) {
            String strB = b();
            q qVar = this.f218637b;
            qVar.a();
            qVar.b();
            return new j5.i(((j5.c) qVar.f218615c.R()).f276855d.compileStatement(strB));
        }
        if (this.f218638c == null) {
            String strB2 = b();
            q qVar2 = this.f218637b;
            qVar2.a();
            qVar2.b();
            this.f218638c = new j5.i(((j5.c) qVar2.f218615c.R()).f276855d.compileStatement(strB2));
        }
        return this.f218638c;
    }

    public abstract String b();

    public void c(i5.i iVar) {
        if (iVar == this.f218638c) {
            this.f218636a.set(false);
        }
    }
}
