package com.tencent.mm.plugin.game.luggage;

import android.os.PowerManager;
import android.webkit.WebResourceResponse;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class c0 implements xe.c {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.game.luggage.page.b0 f131133a;

    public c0(com.tencent.mm.plugin.game.luggage.page.b0 b0Var) {
        this.f131133a = b0Var;
    }

    @Override // xe.c
    public WebResourceResponse a(String str) throws IOException {
        String strReplaceFirst;
        m2.j("MicroMsg.LuggageGameJsResourceProvider", "onResourceRequest, url = %s", str);
        com.tencent.mm.plugin.game.luggage.page.b0 b0Var = this.f131133a;
        boolean z16 = b0Var.getWePkgPlugin() != null ? b0Var.getWePkgPlugin().f25348d : false;
        m2.j("MicroMsg.GameScriptManager", "getGameScriptResponse", null);
        String strE = zc1.h.e("game.js");
        if (x8.K0(strE)) {
            return null;
        }
        String strReplaceFirst2 = strE.replaceFirst("#__usewepkg__#", String.valueOf(z16));
        PowerManager powerManager = (PowerManager) a3.f181960a.getSystemService("power");
        String strReplaceFirst3 = strReplaceFirst2.replaceFirst("#__lowPowerMode__#", String.valueOf(powerManager != null ? powerManager.isPowerSaveMode() : false)).replaceFirst("#__lowPower__#", String.valueOf(false));
        if (qv2.j.d() != null) {
            StringBuilder sb6 = new StringBuilder("\"");
            int iOrdinal = qv2.j.d().f340484h.ordinal();
            sb6.append(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? LiteAppCenter.FRAMEWORK_TYPE_NONE : "destroyed" : "stopped" : StateEvent.ProcessResult.FAILED : "inited" : "initing");
            sb6.append("\"");
            strReplaceFirst = strReplaceFirst3.replaceFirst("#__jscore_state__#", sb6.toString());
        } else {
            strReplaceFirst = strReplaceFirst3.replaceFirst("#__jscore_state__#", "\"none\"");
        }
        try {
            WebResourceResponse webResourceResponse = new WebResourceResponse("application/javascript", ProtocolPackage.ServerEncoding, new ByteArrayInputStream(strReplaceFirst.getBytes(rv.f32703b)));
            HashMap map = new HashMap();
            map.put("Cache-Control", "no-cache, no-store, must-revalidate");
            map.put("Pragma", "no-cache");
            map.put("Expires", "0");
            webResourceResponse.setResponseHeaders(map);
            m2.j("MicroMsg.GameScriptManager", "getGameScriptResponse end", null);
            return webResourceResponse;
        } catch (Exception e16) {
            m2.m("MicroMsg.GameScriptManager", "", e16);
            return null;
        }
    }

    @Override // xe.c
    public String b() {
        return "weixin://game.js";
    }
}
