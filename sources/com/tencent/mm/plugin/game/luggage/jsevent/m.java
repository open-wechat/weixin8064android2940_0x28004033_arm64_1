package com.tencent.mm.plugin.game.luggage.jsevent;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.lite.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import i40.g0;
import java.util.regex.Pattern;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/game/luggage/jsevent/m;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class m implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        String string = bundle != null ? bundle.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME) : null;
        String string2 = bundle != null ? bundle.getString("data") : null;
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
