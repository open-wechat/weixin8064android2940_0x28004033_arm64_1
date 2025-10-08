package com.tencent.mm.plugin.game.luggage.page;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f131540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f131541e;

    public z0(c1 c1Var, Bundle bundle) {
        this.f131541e = c1Var;
        this.f131540d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = this.f131541e;
        c1Var.f443451i.c(new y0(this));
        String string = this.f131540d.getString("KGamePreloadData");
        if (!x8.K0(string)) {
            m2.j("MicroMsg.PreloadGameWebPage", "preloadData:%s", string);
            c1Var.o(String.format("javascript:(function() {window.__game_center_present_custom_data__=\"%s\";})();", string), null);
        }
        c1Var.o("javascript:(function() {window.__game_center_preload_page_present__=true;})();", null);
    }
}
