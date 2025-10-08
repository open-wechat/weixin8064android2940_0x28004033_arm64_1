package p23;

import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323824d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(r0 r0Var) {
        super(0);
        this.f323824d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323824d;
        if (!b43.h0.a(r0Var.f323893n, 8)) {
            StringBuilder sb6 = new StringBuilder("resume, has service?");
            sb6.append(r0Var.f323900u != null);
            m2.o(r0Var.f323899t, sb6.toString(), new Object[0]);
            r0Var.f323893n = 4;
            Iterator it = r0Var.f323886g.iterator();
            while (it.hasNext()) {
                ((j23.q) it.next()).onResume();
            }
            e4 e4Var = r0Var.f323900u;
            if (e4Var != null) {
                e4Var.Zd(r0Var.f323881b);
            }
        }
        return oh5.f0.f319900a;
    }
}
