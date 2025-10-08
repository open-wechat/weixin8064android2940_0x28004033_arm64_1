package vh4;

import android.content.Intent;
import com.tencent.mm.plugin.websearch.jsapi.OpenWXSearchHalfPageJSApi$RequestParams;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gj4.y2;
import java.util.Map;
import mh4.l2;

/* loaded from: classes.dex */
public final class u extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u f381876d = new u();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        double dDoubleValue;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.WebSearch.OpenWXSearchHalfPageJSApi", "handleMsg params:" + msg.f247333a, null);
        Map map = msg.f247333a;
        int iD = o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        String strE = o1.e(map, "query");
        int iD2 = o1.d(map, "hiddenSearchHeader", 0);
        String strE2 = o1.e(map, "webviewHeightRatio");
        if (x8.K0(strE2)) {
            dDoubleValue = 0.7d;
        } else {
            try {
                dDoubleValue = Double.valueOf(strE2).doubleValue();
            } catch (Exception unused) {
            }
        }
        o1.c(map, "forceFullPageSearch", true);
        boolean zC = o1.c(map, "allowGestureClose", true);
        boolean zC2 = o1.c(map, "halfScreenAdjustable", false);
        int iD3 = o1.d(map, "type", 0);
        String strE3 = o1.e(map, "thirdExtParam");
        String strE4 = o1.e(map, "extReqParams");
        Intent intentA = l2.a();
        intentA.putExtra("key_load_js_without_delay", true);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new OpenWXSearchHalfPageJSApi$RequestParams(iD, iD3), q.class, new t(strE, iD, strE3, iD3, strE4, iD2, zC2, intentA, env, dDoubleValue, zC));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL;
    }

    @Override // gj4.q2
    public String c() {
        return "openWXSearchHalfPage";
    }
}
