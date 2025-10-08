package r75;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import wq4.x37;

/* loaded from: classes11.dex */
public final class z0 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final x37 f343098d;

    public z0(x37 preloadData) {
        kotlin.jvm.internal.o.g(preloadData, "preloadData");
        this.f343098d = preloadData;
    }

    public void a() {
        x37 x37Var = this.f343098d;
        try {
            byte[] byteArray = x37Var.toByteArray();
            x37 x37Var2 = new x37();
            x37Var2.parseFrom(byteArray);
            String str = x37Var2.f413979d;
            if (str == null) {
                str = "";
            }
            if (q0.f343063a.b().d().c(str)) {
                HashMap map = e1.f343028e;
                Object obj = map.get(str);
                if (obj == null) {
                    try {
                        r4 r4VarE = e1.f343024a.e();
                        if (r4VarE != null) {
                            r4VarE.D(str, byteArray);
                        }
                    } catch (Exception e16) {
                        e1 e1Var = e1.f343024a;
                        m2.n("MicroMsg.X2C.X2CLayoutCachePool", e16, "UpdateLayoutStrategyTask1", new Object[0]);
                    }
                    map.put(str, x37Var2);
                    obj = x37Var2;
                }
                x37 x37Var3 = (x37) obj;
                if (!kotlin.jvm.internal.o.b(x37Var3, x37Var2)) {
                    boolean z16 = x37Var3.f413980e.size() < x37Var2.f413980e.size();
                    boolean zA = g1.a(x37Var3, x37Var2);
                    if (z16 || zA) {
                        e1.f343028e.put(str, x37Var2);
                        try {
                            r4 r4VarE2 = e1.f343024a.e();
                            if (r4VarE2 != null) {
                                r4VarE2.D(str, byteArray);
                            }
                        } catch (Exception e17) {
                            e1 e1Var2 = e1.f343024a;
                            m2.n("MicroMsg.X2C.X2CLayoutCachePool", e17, "UpdateLayoutStrategyTask2", new Object[0]);
                        }
                        if (m2.k()) {
                            g1.b(x37Var2);
                        }
                    } else if (m2.k()) {
                        g1.b(x37Var3);
                        g1.b(x37Var2);
                    }
                } else if (m2.k()) {
                    g1.b(x37Var2);
                }
                m2.j("MicroMsg.X2C.X2CLayoutCachePool", "update strategy " + str + ' ' + x37Var2.f413980e.size(), null);
            }
        } catch (Exception e18) {
            e1 e1Var3 = e1.f343024a;
            m2.n("MicroMsg.X2C.X2CLayoutCachePool", e18, "UpdateLayoutStrategyTask %s", x37Var.f413979d);
        }
    }

    @Override // di5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return oh5.f0.f319900a;
    }
}
