package com.tencent.mm.plugin.game.luggage.jsevent;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.lite.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import i40.g0;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Bundle data) {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.LiteAppIpcEventDispatch", "dispatchEventFromMMProcess", null);
        if (!a3.q() && a3.r(a3.f181961b)) {
            m2.j("MicroMsg.LiteAppIpcEventDispatch", "process alive", null);
            d0.d(a3.f181961b, data, m.class, null);
            return;
        }
        String string = data.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        String string2 = data.getString("data");
        m2.j("MicroMsg.LiteAppIpcEventDispatch", "invoke, " + string, null);
        if (string != null && ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).qc()) {
            try {
                ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).getClass();
                w.initLib();
                lf0.g gVar = new lf0.g(string2);
                ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).getClass();
                w.l(string, gVar);
            } catch (Exception e16) {
                lf0.g gVar2 = new lf0.g();
                try {
                    gVar2.h("error", e16.toString());
                    String string3 = gVar2.toString();
                    kotlin.jvm.internal.o.f(string3, "toString(...)");
                    Pattern patternCompile = Pattern.compile(",");
                    kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
                    String strReplaceAll = patternCompile.matcher(string3).replaceAll(";");
                    kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(23449, "LiteAppIpcEventDispatch,".concat(strReplaceAll));
                } catch (lf0.f e17) {
                    m2.n("MicroMsg.LiteAppIpcEventDispatch", e17, "", new Object[0]);
                }
                m2.e("MicroMsg.LiteAppIpcEventDispatch", e16.toString(), null);
            }
        }
    }
}
