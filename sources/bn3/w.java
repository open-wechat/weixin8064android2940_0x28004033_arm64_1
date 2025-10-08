package bn3;

import com.tencent.mm.plugin.appbrand.jsapi.vd;
import com.tencent.mm.plugin.websearch.d1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gj4.y2;
import java.util.HashMap;
import mh4.d2;
import mh4.w0;
import wk5.n0;

/* loaded from: classes.dex */
public final class w extends cn3.c {

    /* renamed from: e */
    public static final w f17151e = new w();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("queryStr");
        if (str == null) {
            str = "";
        }
        String str2 = (String) msg.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        String str3 = str2 != null ? str2 : "";
        m2.j("MicroMsg.JsApiStartWebSearch", "ScanJsApi-Call startWebSearch queryStr: " + str + ", scene: " + str3, null);
        boolean zK = n0.K(str);
        gj4.g gVar = env.f247399d;
        if (zK || n0.K(str3)) {
            m2.e("MicroMsg.JsApiStartWebSearch", "ScanJsApi-Call startWebSearch param is empty", null);
            HashMap map = new HashMap();
            map.put("ret", "1");
            gVar.c(msg.f247558c, msg.f247564i + ":param invalid", map);
        } else {
            int iY1 = x8.y1(str3);
            ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
            String strK = es2.n.k(iY1);
            kotlin.jvm.internal.o.f(strK, "getUnsignedMd5UInt(...)");
            m2.j("MicroMsg.JsApiStartWebSearch", "ScanJsApi-Call doStartWebSearch  scene:" + iY1 + "  sessionId:" + strK, null);
            d2 d2Var = new d2();
            d2Var.f305075a = env.f247396a;
            d2Var.f305076b = iY1;
            d2Var.f305078d = str;
            d2Var.f305079e = strK;
            d2Var.f305080f = true;
            d2Var.f305082h = true;
            d2Var.f305083i = false;
            d2Var.f305095u = true;
            d2Var.f305090p = false;
            ((d1) ((w0) bv4.n0.c(w0.class))).Ba(d2Var);
            HashMap map2 = new HashMap();
            map2.put("ret", "0");
            gVar.c(msg.f247558c, msg.f247564i + ":ok", map2);
        }
        return true;
    }

    @Override // gj4.q2
    public String c() {
        return vd.NAME;
    }
}
