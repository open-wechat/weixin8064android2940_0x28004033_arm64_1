package l24;

import android.os.Looper;
import com.tencent.mm.app.q2;
import com.tencent.mm.plugin.subapp.jdbiz.o;
import com.tencent.mm.plugin.subapp.jdbiz.p;
import com.tencent.mm.plugin.subapp.jdbiz.q;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;
import qp4.r;
import rg0.j1;

/* loaded from: classes9.dex */
public class e extends q2 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (r.a() != null) {
            q.ga().getClass();
            if (j1.a()) {
                if (!q.ga().Ia()) {
                    q.ga().getClass();
                    if (!"1".equals((String) n8.b().q().l(327938, ""))) {
                        return;
                    }
                }
                o oVarCa = q.ga().Ca();
                if ((!x8.K0(oVarCa.f162243g) || oVarCa.f162242f) && oVarCa.d()) {
                    m2.j("MicroMsg.SubCoreJdIP6", "clear red dot/friend dot", null);
                    q.ga().da();
                    q.ga().aa();
                    q qVarGa = q.ga();
                    qVarGa.getClass();
                    new q3(Looper.getMainLooper()).post(new p(qVarGa));
                }
            }
        }
    }
}
