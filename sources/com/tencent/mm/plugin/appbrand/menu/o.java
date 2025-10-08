package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import c81.r1;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import tw4.g4;

/* loaded from: classes6.dex */
public class o extends ba1.a {
    public o() {
        super(28);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        h7 h7Var = (h7) p5Var;
        Map map = g11.j.f235055a;
        if (context instanceof AppBrandAdUI) {
            m2.j("MicroMsg.MenuDelegate_Fav", "AppBrandAdUI not support favorite", null);
        } else if (h7Var.T1().a0().U1) {
            m2.j("MicroMsg.MenuDelegate_Fav", "isPluginApp not support", null);
        } else {
            g4Var.j(this.f13712a, context.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0, h7Var.U0(28).f81031c);
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 h7Var = (h7) p5Var;
        String strV0 = h7Var.V0();
        if (x8.K0(strV0)) {
            strV0 = h7Var.T1().a0().f72849e;
        }
        r1 r1VarF2 = h7Var.f2();
        String url = r1VarF2 == null ? "" : r1VarF2.getWebView().getUrl();
        m5 nVar = new n();
        HashMap map = new HashMap();
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, strV0);
        map.put(ConstantsKinda.INTENT_LITEAPP_PATH, h7Var.f1());
        map.put("webViewUrl", url);
        nVar.t(map);
        h7Var.j(nVar, null);
        com.tencent.mm.plugin.appbrand.report.s0.e(str, h7Var.e1(), 4, "", x8.i1(), 1, 0);
    }
}
