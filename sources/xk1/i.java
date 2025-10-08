package xk1;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.sdk.platformtools.j3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y3;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.vfs.r6;
import com.tencent.xweb.x2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class i extends kotlin.jvm.internal.m implements di5.a {
    public i(Object obj) {
        super(0, obj, d0.class, "updateData", "updateData()V", 0);
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        Object obj;
        d0 d0Var = (d0) this.receiver;
        d0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        d0Var.U.a("onInjectStart", jCurrentTimeMillis);
        String strB1 = d0Var.B1();
        StringBuilder sb6 = new StringBuilder("[updateData]data contentId:");
        String str = d0Var.V1;
        if (str == null) {
            kotlin.jvm.internal.o.o("contentId");
            throw null;
        }
        sb6.append(str);
        sb6.append(" startLoadPage:");
        sb6.append(d0Var.N1);
        sb6.append(" receivePageData:");
        sb6.append(d0Var.P1);
        m2.j(strB1, sb6.toString(), null);
        JSONObject jSONObjectPut = new JSONObject().put("data", "@param").put(AppMeasurement.Param.TIMESTAMP, new JSONObject().put("startLoadPage", d0Var.N1).put("receivePageData", d0Var.P1)).put("url", d0Var.i());
        MMWebView mMWebView = d0Var.f171880a;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("key", mMWebView.getRandomStr());
        sk4.b bVar = sk4.b.f357052a;
        String str2 = "";
        if (bVar.a()) {
            m2.j("MicroMsg.MPVideoPreviewDataMgr", "getOnReceiveNativeData", null);
            JSONObject jSONObject = new JSONObject();
            y3 y3Var = sk4.b.f357054c;
            String strS = y3Var.s("MicroMsg.MPVideoPreviewDataMgr_prepareOnReceivePageData_vid", "");
            if (x8.K0(strS)) {
                m2.j("MicroMsg.MPVideoPreviewDataMgr", "getOnReceiveNativeData vid null", null);
            } else {
                ((r4) y3Var.i()).A("MicroMsg.MPVideoPreviewDataMgr_prepareOnReceivePageData_vid", "");
                Map mapB = bVar.b(strS);
                Object obj2 = mapB != null ? mapB.get("videoInitialSnapshot") : null;
                String str3 = obj2 instanceof String ? (String) obj2 : null;
                if (str3 == null) {
                    str3 = "";
                }
                if (x8.K0(str3)) {
                    m2.j("MicroMsg.MPVideoPreviewDataMgr", "getOnReceiveNativeData snap null", null);
                } else {
                    if (mapB == null || (obj = mapB.get("videoInitialTime")) == null) {
                        obj = 0;
                    }
                    jSONObject.put("videoInitialTime", obj);
                    jSONObject.put("videoInitialSnapshot", mapB != null ? mapB.get("videoInitialSnapshot") : null);
                    str2 = ",window.onReceiveNativeData(" + jSONObject + ')';
                }
            }
        }
        String string = jSONObjectPut2.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String string2 = "[window.onReceivePageData(" + string + "),Date.now()" + str2 + "].join(',')";
        String strV = wk5.i0.v(string2, "\"@param\"", d0Var.Z1, false, 4, null);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        j3 j3Var = p1.f89029e;
        String str4 = d0Var.V1;
        if (str4 == null) {
            kotlin.jvm.internal.o.o("contentId");
            throw null;
        }
        r6 r6VarC = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.c(j3Var, str4);
        if (mMWebView.v(2008) && r6VarC != null) {
            String strU = wk5.i0.u(string2, "\"@param\"", "@param", false);
            m2.j(d0Var.B1(), "onReceivePageData buff parse native:" + strU, null);
            x2 x2Var = new x2(0, 0, mMWebView);
            x2Var.f204613c = strU;
            x2Var.f204612b = "string";
            x2Var.f204617g = r6VarC.t();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(d0Var.X1 + ".__log(JSON.stringify({err:window['___xweb_script_err']}));console.log('__log', {err:window['___xweb_script_err']});");
            sb7.append('\n');
            sb7.append(strV);
            x2Var.f204616f = sb7.toString();
            string2 = x2Var.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            c0Var.f292771d = true;
            tj4.a.d(120, System.currentTimeMillis() - jCurrentTimeMillis2);
        }
        if (!c0Var.f292771d) {
            string2 = "javascript:" + strV;
        }
        d0Var.M(string2, new b0(d0Var, jCurrentTimeMillis, c0Var, jCurrentTimeMillis2));
        return oh5.f0.f319900a;
    }
}
