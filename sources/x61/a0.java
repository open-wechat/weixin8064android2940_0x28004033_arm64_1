package x61;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class a0 extends z implements com.tencent.mm.plugin.appbrand.networking.e0 {

    /* renamed from: o, reason: collision with root package name */
    public final AtomicReference f420921o = new AtomicReference(null);

    /* renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f420922p = new AtomicBoolean(false);

    /* renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f420923q = new AtomicBoolean(false);

    @Override // x61.z
    public y F(com.tencent.mm.plugin.appbrand.jsapi.l component) {
        com.tencent.mm.plugin.appbrand.networking.d0 d0Var;
        kotlin.jvm.internal.o.g(component, "component");
        boolean andSet = this.f420922p.getAndSet(true);
        AtomicBoolean atomicBoolean = this.f420923q;
        if (!andSet && (d0Var = (com.tencent.mm.plugin.appbrand.networking.d0) component.B(com.tencent.mm.plugin.appbrand.networking.d0.class)) != null) {
            ((com.tencent.mm.plugin.appbrand.networking.h0) d0Var).f81113e.add(this);
            atomicBoolean.set(true);
        }
        if (!atomicBoolean.get()) {
            return z.E(component.getContext());
        }
        AtomicReference atomicReference = this.f420921o;
        y yVar = (y) atomicReference.get();
        if (yVar != null) {
            return yVar;
        }
        y yVarE = z.E(component.getContext());
        atomicReference.set(yVarE);
        return yVarE;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.e0
    public void g() {
        this.f420921o.set(null);
    }
}
