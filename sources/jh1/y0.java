package jh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.j1;

/* loaded from: classes7.dex */
public final class y0 implements j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f280029a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f280030b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.a f280031c;

    public y0(kotlin.jvm.internal.f0 f0Var, c1 c1Var, di5.a aVar) {
        this.f280029a = f0Var;
        this.f280030b = c1Var;
        this.f280031c = aVar;
    }

    @Override // com.tencent.wechat.aff.affroam.j1
    public final void a(int i16, com.tencent.wechat.aff.affroam.f fVar) {
        m2.j("MicroMsg.RoamRestoreTask", "Get backed-up list complete. error=" + i16 + ", convList.siz=" + fVar.f202433d.size(), null);
        this.f280029a.f292775d = i16 == 0 ? 0 : 259;
        c1 c1Var = this.f280030b;
        c1Var.f279959r = fVar;
        c1Var.f279958q = this.f280031c;
        rd5.u0 u0Var = rd5.t0.f344539d;
        final c1 c1Var2 = this.f280030b;
        ((rd5.t0) u0Var).h(new Runnable() { // from class: jh1.x0
            @Override // java.lang.Runnable
            public final void run() {
                c1Var2.i();
            }
        }, c1Var2.f279925x);
    }
}
