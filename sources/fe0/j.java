package fe0;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import i40.g0;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import nt0.w1;
import org.json.JSONException;
import org.json.JSONObject;
import r53.b4;
import vn.w0;

/* loaded from: classes7.dex */
public final class j implements b4 {
    @Override // r53.b4
    public void Y(String subType, Map values, p0 addMsgInfo) throws IllegalAccessException, JSONException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(subType, "subType");
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        m2.j("MicroMsg.CommonLiteAppGuidanceNewXmlReceiver", "CommonLiteAppGuidanceNewXmlReceiver: onNewXmlReceived", null);
        boolean z16 = x8.f182599a;
        if (subType.equals("CommonLiteAppGuidance")) {
            zn4.a aVar = new zn4.a();
            aVar.fromXmlMap(values);
            i iVar = i.f227985a;
            i.f227986b = aVar;
            if (!vc5.h.f380943a.a(aVar.r(), w0.k(), "MicroMsg.CommonLiteAppGuidanceManager", false)) {
                m2.s("MicroMsg.CommonLiteAppGuidanceManager", "ignore onReceiveInfo: not my info", null);
                return;
            }
            if (aVar.o() == null) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("appId", aVar.getAppid());
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, aVar.m());
            JSONObject jSONObject = new JSONObject();
            String strD = w1.d();
            jSONObject.put(d4.COL_USERNAME, strD == null || strD.length() == 0 ? w1.s() : w1.d());
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, aVar.o());
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            bundle.putString("query", string);
            bundle.putBoolean("forbidRightGesture", true);
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).ae(a3.f181960a, bundle, true, true, new g(bundle));
        }
    }
}
