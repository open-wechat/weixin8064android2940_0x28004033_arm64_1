package p23;

import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323939d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(r0 r0Var) {
        super(0);
        this.f323939d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323939d;
        if (!b43.h0.a(r0Var.f323893n, 4)) {
            StringBuilder sb6 = new StringBuilder("pause, has service?");
            sb6.append(r0Var.f323900u != null);
            m2.o(r0Var.f323899t, sb6.toString(), new Object[0]);
            r0Var.f323893n = 8;
            Iterator it = r0Var.f323886g.iterator();
            while (it.hasNext()) {
                ((j23.q) it.next()).onPause();
            }
            e4 e4Var = r0Var.f323900u;
            if (e4Var != null) {
                e4Var.se(r0Var.f323881b);
            }
        }
        return oh5.f0.f319900a;
    }
}
