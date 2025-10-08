package vn5;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
public abstract class k0 extends AtomicReference implements rn5.s {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f385145d = 0;

    public k0() {
        super(l0.f385146h);
    }

    public abstract rn5.s a(rn5.p pVar);

    @Override // rn5.s
    public boolean b() {
        return ((rn5.s) get()).b();
    }

    @Override // rn5.s
    public void c() {
        rn5.s sVar;
        rn5.s sVar2 = l0.f385146h;
        co5.f fVar = co5.g.f25601a;
        do {
            sVar = (rn5.s) get();
            rn5.s sVar3 = l0.f385146h;
            if (sVar == fVar) {
                return;
            }
        } while (!compareAndSet(sVar, fVar));
        if (sVar != l0.f385146h) {
            sVar.c();
        }
    }
}
