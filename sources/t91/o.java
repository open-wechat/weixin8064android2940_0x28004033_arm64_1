package t91;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z f362669d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.q f362670e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(z zVar, kotlinx.coroutines.q qVar) {
        super(0);
        this.f362669d = zVar;
        this.f362670e = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        x0 x0VarA = this.f362669d.a();
        n nVar = new n(this.f362670e);
        AtomicBoolean atomicBoolean = x0VarA.D;
        atomicBoolean.get();
        if (atomicBoolean.get()) {
            nVar.invoke();
        } else {
            x0VarA.E.add(nVar);
        }
        return oh5.f0.f319900a;
    }
}
