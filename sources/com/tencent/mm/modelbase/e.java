package com.tencent.mm.modelbase;

/* loaded from: classes8.dex */
public class e extends ma5.g {
    public final /* synthetic */ i A;

    public e(i iVar) {
        this.A = iVar;
    }

    @Override // ma5.g
    public ma5.g I(final androidx.lifecycle.y yVar) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a() && yVar.getClass().getName().matches(".*\\$\\d*")) {
            throw new IllegalArgumentException("[DEBUG] keeper is wrong!!! leak happens [" + yVar.getClass().getName() + "], maybe you used `.androidXLifeCycle { context }` which is NOT working, you should call as `.androidXLifeCycle(context)`");
        }
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.modelbase.e$$a
            @Override // java.lang.Runnable
            public final void run() {
                e eVar = this.f66510d;
                eVar.getClass();
                yVar.getLifecycle().a(eVar.A.f66559h);
            }
        });
        return this;
    }

    @Override // ma5.g
    /* renamed from: J */
    public ma5.g m(c65.b bVar) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!vs4.c.a() || !bVar.getClass().getName().matches(".*\\$\\d*")) {
            bVar.keep(this.A);
            super.m(bVar);
            return this;
        }
        throw new IllegalArgumentException("[DEBUG] keeper is wrong!!! leak happens [" + bVar.getClass().getName() + "], maybe you used `.lifecycle { context }` which is NOT working, you should call as `.lifecycle(context)`");
    }

    @Override // ma5.g, e65.q, e65.d
    public /* bridge */ /* synthetic */ e65.d m(c65.b bVar) {
        m(bVar);
        return this;
    }
}
