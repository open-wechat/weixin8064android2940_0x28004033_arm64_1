package d35;

import java.util.List;

/* loaded from: classes.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f207902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f207903e;

    public k0(m0 m0Var, List list) {
        this.f207902d = m0Var;
        this.f207903e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ft4.f fVarD3 = this.f207902d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new x25.k0(this.f207903e, -1));
        }
    }
}
