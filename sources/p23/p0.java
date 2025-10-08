package p23;

import android.os.SystemClock;
import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r0 f323870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var) {
        super(0);
        this.f323870d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323870d;
        boolean zA = b43.h0.a(r0Var.f323893n, 2);
        String str = r0Var.f323899t;
        if (zA) {
            m2.s(str, "start in wrong status " + r0Var.f323893n + " , discard event", null);
        } else {
            r0Var.f323895p = true;
            y33.n nVar = r0Var.f323897r;
            if (nVar != null) {
                boolean z16 = x8.f182599a;
                nVar.f429400g = SystemClock.elapsedRealtime();
            }
            StringBuilder sb6 = new StringBuilder("start, has service?");
            sb6.append(r0Var.f323900u != null);
            m2.o(str, sb6.toString(), new Object[0]);
            e4 e4Var = r0Var.f323900u;
            if (e4Var != null) {
                e4Var.G3(r0Var.f323881b);
            }
        }
        return oh5.f0.f319900a;
    }
}
