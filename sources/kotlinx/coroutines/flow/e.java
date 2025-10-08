package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e extends al5.g {

    /* renamed from: i */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f292884i = AtomicIntegerFieldUpdater.newUpdater(e.class, "consumed");
    private volatile /* synthetic */ int consumed;

    /* renamed from: g */
    public final zk5.t0 f292885g;

    /* renamed from: h */
    public final boolean f292886h;

    public /* synthetic */ e(zk5.t0 t0Var, boolean z16, th5.l lVar, int i16, zk5.u uVar, int i17, kotlin.jvm.internal.i iVar) {
        this(t0Var, z16, (i17 & 4) != 0 ? th5.m.f364638d : lVar, (i17 & 8) != 0 ? -3 : i16, (i17 & 16) != 0 ? zk5.u.SUSPEND : uVar);
    }

    @Override // al5.g, kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        int i16 = this.f4201e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 != -3) {
            Object objA = super.a(kVar, continuation);
            return objA == uh5.a.f373049d ? objA : f0Var;
        }
        j();
        Object objA2 = t.a(kVar, this.f292885g, this.f292886h, continuation);
        return objA2 == uh5.a.f373049d ? objA2 : f0Var;
    }

    @Override // al5.g
    public String c() {
        return "channel=" + this.f292885g;
    }

    @Override // al5.g
    public Object f(zk5.r0 r0Var, Continuation continuation) {
        Object objA = t.a(new al5.q0(r0Var), this.f292885g, this.f292886h, continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    @Override // al5.g
    public al5.g g(th5.l lVar, int i16, zk5.u uVar) {
        return new e(this.f292885g, this.f292886h, lVar, i16, uVar);
    }

    @Override // al5.g
    public j h() {
        return new e(this.f292885g, this.f292886h, null, 0, null, 28, null);
    }

    @Override // al5.g
    public zk5.t0 i(kotlinx.coroutines.x0 x0Var) {
        j();
        return this.f4201e == -3 ? this.f292885g : super.i(x0Var);
    }

    public final void j() {
        if (this.f292886h) {
            if (!(f292884i.getAndSet(this, 1) == 0)) {
                throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once".toString());
            }
        }
    }

    public e(zk5.t0 t0Var, boolean z16, th5.l lVar, int i16, zk5.u uVar) {
        super(lVar, i16, uVar);
        this.f292885g = t0Var;
        this.f292886h = z16;
        this.consumed = 0;
    }
}
