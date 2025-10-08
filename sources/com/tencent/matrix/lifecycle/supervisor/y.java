package com.tencent.matrix.lifecycle.supervisor;

/* loaded from: classes11.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f34304d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(0);
        this.f34304d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f34304d;
        a0 a0Var = zVar.f34309d;
        a0 a0Var2 = zVar.f34309d;
        d0 d0Var = d0.f34247k;
        String strB = d0Var.b();
        try {
            a0Var2.f34231d.bindService(a0Var2.f34232e, a0Var, 32);
            SubordinatePacemaker.f34213e.a(a0Var2.f34231d);
            vi.j.c(d0Var.b(), "subordinate pacemaker rebound supervisor", new Object[0]);
        } catch (Throwable th6) {
            vi.j.d(strB, th6, "", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
