package sh4;

import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import iw1.c0;
import iw1.e0;
import java.io.InputStream;
import java.util.Properties;
import kotlin.jvm.internal.o;
import mh4.p2;
import ph5.c1;

@cv4.b
/* loaded from: classes6.dex */
public final class e extends w implements oq.m {
    public void aa() {
        g gVar = g.f356484a;
        r6 r6VarP = ((ni4.b) o1.f(10)).p();
        Properties properties = new Properties();
        if (r6VarP.x()) {
            try {
                InputStream inputStreamD = w6.D(r6VarP);
                try {
                    properties.load(inputStreamD);
                    ai5.b.a(inputStreamD, null);
                } finally {
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "", new Object[0]);
            }
        }
        if (o.b(properties.get("supportPreloadJSApi"), "1")) {
            if (((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_emotion_search_preload_webview, 0) == 1) {
                p2.a().b(gVar.a(c1.k(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "71"), new oh5.l("isPreload", "1"))), false, 2);
            }
        }
    }
}
