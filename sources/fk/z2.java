package fk;

import com.tencent.mm.plugin.appbrand.o9;

/* loaded from: classes8.dex */
public class z2 implements j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k3 f230188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f230189b;

    public z2(l3 l3Var, k3 k3Var, long j16) {
        this.f230188a = k3Var;
        this.f230189b = j16;
    }

    @Override // fk.j1
    public void a(String str, k1 k1Var) {
        k3 k3Var = this.f230188a;
        if (k3Var != null) {
            ((o9) k3Var).a(System.currentTimeMillis() - this.f230189b);
        }
    }
}
