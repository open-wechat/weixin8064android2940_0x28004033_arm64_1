package com.tencent.mm.plugin.game.luggage.page;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes6.dex */
public class c1 extends x0 {
    public c1(zc.x xVar, zc.o0 o0Var, Bundle bundle) {
        super(xVar, o0Var, bundle);
        m2.j("MicroMsg.PreloadGameWebPage", "create", null);
        com.tencent.mm.plugin.webview.model.k.b(this.f172146p);
        com.tencent.mm.ipcinvoker.w0.b(new z0(this, bundle));
        com.tencent.mm.ipcinvoker.w0.a().f64411b.postDelayed(new a1(this), 100L);
        this.f443451i.c(new b1(this));
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, com.tencent.mm.plugin.webview.luggage.e0
    public void C(String str) {
        super.C(str);
        this.f443451i.c(new b1(this));
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, com.tencent.mm.plugin.webview.luggage.e0
    public void E(String str, String str2, Map map) {
        m2.j("MicroMsg.PreloadGameWebPage", "onUrlRedirect, time: %d", Long.valueOf(System.currentTimeMillis()));
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0
    public kk4.d0 R(String str) {
        return kk4.d0.b(str);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0
    public boolean V(String str) {
        if (str.equals(s())) {
            return false;
        }
        return super.V(str);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, zc.u0, zc.k
    public void b(String str, Bundle bundle) {
        super.b(str, bundle);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0, zc.u0
    public String j() {
        return zc1.h.e("preload_game_adapter.js");
    }
}
