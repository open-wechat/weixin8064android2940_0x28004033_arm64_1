package r44;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import java.io.IOException;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f342005d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(long j16) {
        super(1);
        this.f342005d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IOException {
        boolean z16;
        Throwable th6 = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f342005d;
        u uVar = u.f342021a;
        StringBuilder sb6 = new StringBuilder("transferToAffDB: complete RetryNum=");
        sb6.append(u.f342026f);
        sb6.append(", totalCost=");
        sb6.append(jCurrentTimeMillis);
        sb6.append(", err=");
        sb6.append(th6 != null ? oh5.a.b(th6) : null);
        m2.j("MicroMsg.StatusAffDBTransfer", sb6.toString(), null);
        ph5.h hVar = (ph5.h) a.f341968m;
        hVar.getClass();
        ph5.e eVar = new ph5.e(hVar);
        while (true) {
            if (!eVar.hasNext()) {
                z16 = true;
                break;
            }
            if (!u.f342022b.h(u.f342021a.c((a) eVar.next()))) {
                z16 = false;
                break;
            }
        }
        if (z16) {
            long jO = 0;
            for (int i16 = u.f342026f; -1 < i16; i16--) {
                jO += u.f342022b.o(u.f342021a.b(i16));
            }
            u uVar2 = u.f342021a;
            m2.j("MicroMsg.StatusAffDBTransfer", "transferToAffDB: allSuccess, totalTimeCostCollect=" + jO, null);
            f64.o.f226133a.l(4L, (122 & 2) != 0 ? null : null, (122 & 4) != 0 ? null : Integer.valueOf(u.f342026f), (122 & 8) != 0 ? null : null, (122 & 16) != 0 ? null : Long.valueOf(jO), (122 & 32) != 0 ? null : null, (122 & 64) != 0 ? null : null);
        }
        u uVar3 = u.f342021a;
        uVar3.i();
        if (vs4.c.a() || v9.f182561c) {
            String strB = wk5.b0.b("\n                    Debug: Tip For Status AffTransfer\n                    Complete! TimeCost: " + jCurrentTimeMillis + " ms\n                    MainStatus: " + uVar3.g() + ", LikeComment: " + uVar3.f() + "\n                ");
            x0 x0Var = (x0) ((oh5.n) u.f342027g).getValue();
            o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new j(strB, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
