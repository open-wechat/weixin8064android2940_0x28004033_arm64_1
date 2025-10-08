package com.tencent.mm.plugin.game.luggage.page;

import android.os.Bundle;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes6.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f131528e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x0 f131529f;

    public v0(x0 x0Var, String str, Bundle bundle) {
        this.f131529f = x0Var;
        this.f131527d = str;
        this.f131528e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        sj1.e0 e0Var;
        String str = this.f131527d;
        x0 x0Var = this.f131529f;
        boolean z16 = x0Var.T;
        m2.j("MicroMsg.LuggageMMWebPage", "load url, url: %s, fromStash: %b  mFirstLoad : %b", str, Boolean.valueOf(z16), Boolean.valueOf(x0Var.N));
        zc.o0 o0Var = x0Var.f443451i;
        o0Var.f443434q = str;
        if (z16) {
            m2.j("MicroMsg.LuggageMMWebPage", "stash url", null);
            x0Var.f172155t.setOptionEnable(true);
            Bundle bundle = x0Var.f443453n;
            if (!x8.K0(bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE))) {
                x0Var.I(bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE), 0);
            }
            x0Var.N = false;
            if (x0Var.f172144J == null) {
                x0Var.f172144J = new com.tencent.mm.plugin.webview.permission.d();
            }
            x0Var.f172144J.f173329c = 32;
            x0Var.V(str);
            return;
        }
        x0Var.U();
        String string = this.f131528e.getString("game_open_html");
        if (!x8.K0(string)) {
            x0Var.f172147p0 = true;
            x0Var.f172146p.loadDataWithBaseURL(str, string, "text/html", ProtocolPackage.ServerEncoding, null);
        } else if (x0Var.y(str)) {
            m2.j("MicroMsg.LuggageMMWebPage", "loadUrlWithoutCache, url: %s, __Time__: %d", str, Long.valueOf(System.currentTimeMillis()));
            HashMap map = new HashMap(2);
            map.put("Pragma", "no-cache");
            map.put("Cache-Control", "no-cache");
            x0Var.f172146p.loadUrl(str, map);
            GameWebPerformanceInfo gameWebPerformanceInfo = x0Var.F1;
            if (gameWebPerformanceInfo.D == 0) {
                gameWebPerformanceInfo.D = System.currentTimeMillis();
            }
        } else if (!x0Var.N) {
            x0Var.b(str, null);
            return;
        }
        m2.j("MicroMsg.LuggageMMWebPage", "before GetA8Key stopLoading and load url, url: %s,", str);
        sj1.c0 c0VarB = ((rj1.c1) ((sj1.f0) j1.s(sj1.f0.class))).b(str, null);
        if (c0VarB != null && (e0Var = c0VarB.f356767g) != null && e0Var.f356779a != null) {
            x0Var.Z = true;
            o0Var.f443429i.stopLoading();
            o0Var.j(str);
        }
        x0Var.V(str);
        x0Var.N = false;
    }
}
