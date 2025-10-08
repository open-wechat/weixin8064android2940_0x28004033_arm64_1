package om0;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f320759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f320760e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, long j16) {
        super(0);
        this.f320759d = r0Var;
        this.f320760e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f320759d;
        gm0.d0 d0Var = r0Var.E;
        if (d0Var != null) {
            d0Var.n();
        }
        StringBuilder sb6 = new StringBuilder("mix audio used ");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - this.f320760e);
        m2.j(r0Var.f320795t, sb6.toString(), null);
        km0.a aVar = r0Var.I;
        if (aVar != null) {
            aVar.d();
        }
        r0Var.g(false);
        return oh5.f0.f319900a;
    }
}
