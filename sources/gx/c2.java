package gx;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

@cv4.b
/* loaded from: classes9.dex */
public class c2 extends bv4.w implements hx.a2 {
    public void aa(Context context, long j16, boolean z16, boolean z17, hx.z1 z1Var) {
        boolean zO = com.tencent.mm.plugin.downloader.model.r0.i().o(j16);
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
        if (aVarC == null || x8.K0(aVarC.field_appId)) {
            z1Var.a(null, null);
            return;
        }
        if (!z17) {
            if (!zO) {
                z1Var.a("fail", null);
                return;
            } else {
                rs1.s.b(context, aVarC.field_appId, 0);
                z1Var.a(null, null);
                return;
            }
        }
        if (context instanceof Activity) {
            com.tencent.mm.plugin.downloader.model.j1.i(context, aVarC, z1Var);
            return;
        }
        if (a3.q()) {
            com.tencent.mm.app.x xVar = com.tencent.mm.app.x.INSTANCE;
            if (xVar.j() != null && xVar.j().get() != null) {
                com.tencent.mm.plugin.downloader.model.j1.i((Context) xVar.j().get(), aVarC, z1Var);
                return;
            }
        }
        if (!zO) {
            z1Var.a("fail", null);
        } else {
            rs1.s.b(context, aVarC.field_appId, 0);
            z1Var.a(null, null);
        }
    }
}
