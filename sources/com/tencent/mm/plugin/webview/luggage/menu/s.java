package com.tencent.mm.plugin.webview.luggage.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.w9;
import com.tencent.mm.plugin.game.luggage.page.x0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;
import tw4.g4;

/* loaded from: classes6.dex */
public class s extends a {
    public s() {
        super(28);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void a(Context context, e0 e0Var, g4 g4Var) {
        g4Var.g(28, context.getString(R.string.l5c), R.raw.icons_outlined_refresh);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void b(Context context, e0 e0Var, z zVar) {
        x0 x0Var = (x0) e0Var;
        x0Var.f172146p.reload();
        com.tencent.mm.plugin.game.luggage.page.l lVar = x0Var.O1;
        if (lVar != null) {
            String strZ = lVar.Z(lVar.f131499h2);
            if (!x8.K0(strZ)) {
                ((ConcurrentHashMap) lVar.f131495d2).remove(strZ);
                lVar.X(strZ, 1);
            }
        }
        g0.INSTANCE.y(w9.CTRL_INDEX, 7);
    }
}
