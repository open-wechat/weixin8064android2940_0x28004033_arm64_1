package vh1;

import bv4.n0;
import com.tencent.mm.app.q2;
import com.tencent.mm.app.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;
import vt.i0;
import wt.e0;

/* loaded from: classes6.dex */
public class a extends q2 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        m2.j("MicroMsg.BallAppForegroundListener", "onAppBackground, activity:%s", str);
        x xVar = x.INSTANCE;
        if (!xVar.f51246n && j1.a() && ((i0) ((e0) n0.c(e0.class))).da() != null) {
            ((i0) ((e0) n0.c(e0.class))).da().z(false);
            ((i0) ((e0) n0.c(e0.class))).da().r0(false);
        }
        if (((i0) ((e0) n0.c(e0.class))).aa() != null) {
            ((i0) ((e0) n0.c(e0.class))).aa().b(xVar.f51246n);
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        m2.j("MicroMsg.BallAppForegroundListener", "onAppForeground, activity:%s", str);
        if (x.INSTANCE.f51246n && j1.a() && ((i0) ((e0) n0.c(e0.class))).da() != null) {
            boolean zV0 = x8.V0(a3.f181960a);
            m2.j("MicroMsg.BallAppForegroundListener", "onAppForeground isTopApplication: %b", Boolean.valueOf(zV0));
            if (zV0) {
                ((i0) ((e0) n0.c(e0.class))).da().B0(true);
                ((i0) ((e0) n0.c(e0.class))).da().r0(true);
            }
        }
    }
}
