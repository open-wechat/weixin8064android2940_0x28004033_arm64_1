package p23;

import android.os.SystemClock;
import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323793d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(r0 r0Var) {
        super(0);
        this.f323793d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323793d;
        boolean z16 = (r0Var.f323893n & 1) != 0;
        String str = r0Var.f323899t;
        if (z16) {
            m2.j(str, "destroy when service is not initialized", null);
            r0Var.f323893n = 16;
            Iterator it = r0Var.f323886g.iterator();
            while (it.hasNext()) {
                ((j23.q) it.next()).onDestroy(3);
            }
            r0.m(r0Var);
        } else {
            y33.n nVar = r0Var.f323897r;
            if (nVar != null) {
                boolean z17 = x8.f182599a;
                nVar.f429402i = SystemClock.elapsedRealtime();
            }
            r0Var.f323895p = true;
            StringBuilder sb6 = new StringBuilder("destroy, has service?");
            sb6.append(r0Var.f323900u != null);
            m2.o(str, sb6.toString(), new Object[0]);
            e4 e4Var = r0Var.f323900u;
            if (e4Var != null) {
                e4Var.ef(r0Var.f323881b, 1);
            }
        }
        return oh5.f0.f319900a;
    }
}
