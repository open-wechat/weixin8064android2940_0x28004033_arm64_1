package wh4;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.events.PreLoadWebSearchDataEvent;
import com.tencent.mm.plugin.websearch.d0;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.plugin.websearch.t0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import dl.so;
import java.util.Map;
import mh4.q0;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class s extends com.tencent.mm.sdk.event.n {
    public s() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException {
        String str;
        int i16;
        int i17;
        q0 q0VarCa = ((t0) n0.c(t0.class)).Ca();
        so soVar = ((PreLoadWebSearchDataEvent) iEvent).f51971g;
        String str2 = soVar.f214110e;
        String str3 = soVar.f214106a;
        String str4 = soVar.f214107b;
        String str5 = soVar.f214108c;
        int i18 = soVar.f214109d;
        String str6 = soVar.f214111f;
        String str7 = soVar.f214112g;
        int i19 = soVar.f214113h;
        int i26 = soVar.f214117l;
        int i27 = soVar.f214114i;
        String str8 = soVar.f214115j;
        Map map = soVar.f214116k;
        d0 d0Var = (d0) q0VarCa;
        if (i18 == 20) {
            str = str8;
            i16 = i27;
            i17 = i26;
            d0Var.e(str2, str3, null, 20, 0);
        } else {
            str = str8;
            i16 = i27;
            i17 = i26;
            d0Var.getClass();
        }
        if (TextUtils.isEmpty(str5) && TextUtils.isEmpty(str)) {
            m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "do not pre get data query:%s,reqKey:%s", str5, str);
        } else {
            String str9 = str;
            t0 t0Var = (t0) ((mh4.t0) n0.c(mh4.t0.class));
            if (t0Var.f171615q == null) {
                t0Var.f171615q = r4.I("WebSearchLogic", 2, null);
            }
            r4 r4Var = t0Var.f171615q;
            String strT = r4Var.t("websearch_preget_extReqParams", "");
            m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "getPreGetExtReqParams_:%s,set %s, cur %s", strT, Integer.valueOf(r4Var.n("websearch_preget_version", 0)), Integer.valueOf(o1.a(0)));
            if (!(!TextUtils.isEmpty(strT))) {
                m2.s("MicroMsg.WebSearch.FTSWebSearchLogic", "do no support pre get data, h5.ver %d, seq %s, sessionId %s, subSessionId %s", Integer.valueOf(o1.a(0)), str2, str3, str4);
            } else {
                if (System.currentTimeMillis() - d0Var.f171498i > d0.f171491u) {
                    m2.s("MicroMsg.WebSearch.FTSWebSearchLogic", "pre get data, h5.ver %d, seq %s, sessionId %s, subSessionId %s", Integer.valueOf(o1.a(0)), str2, str3, str4);
                    d0Var.d(str2, str3, str4, str5, i18, str6, str7, i19, i17, i16, str9, strT, map);
                    d0Var.f171498i = System.currentTimeMillis();
                    return false;
                }
                m2.s("MicroMsg.WebSearch.FTSWebSearchLogic", "pre get data fail for time interval limit", null);
            }
        }
        return false;
    }
}
