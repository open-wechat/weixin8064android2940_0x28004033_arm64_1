package kl0;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class e0 implements ph5.s0 {

    /* renamed from: a */
    public final /* synthetic */ Iterable f291253a;

    public e0(Iterable iterable) {
        this.f291253a = iterable;
    }

    @Override // ph5.s0
    public Object a(Object obj) {
        au0.l0 l0Var = (au0.l0) obj;
        l0Var.getClass();
        return au0.t0.f9252a.a(l0Var.f9219a);
    }

    @Override // ph5.s0
    public Iterator b() {
        return this.f291253a.iterator();
    }
}
