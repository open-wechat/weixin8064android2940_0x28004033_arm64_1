package com.tencent.mm.plugin.lite;

import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;
import wq4.b4;
import wq4.gp;
import wq4.o3;
import yy0.j1;

/* loaded from: classes9.dex */
public final class f implements ol1.x {
    @Override // ol1.x
    public void Ig(LinkedList linkedList, boolean z16) {
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                gp gpVar = (gp) it.next();
                if (gpVar.f400131e == 1) {
                    o3 o3Var = new o3();
                    o3Var.parseFrom(gpVar.f400132f.f181696a);
                    b4 b4Var = o3Var.f406211d;
                    if (b4Var.f395286g != 10002) {
                        continue;
                    } else {
                        String strG = j1.g(b4Var.f395287h);
                        if (strG == null) {
                            return;
                        }
                        Map mapC = da.c(strG, "sysmsg", null);
                        String str = (String) mapC.get(".sysmsg");
                        if (str == null || ((String) mapC.get(".sysmsg.$type")) == null) {
                            return;
                        }
                        StringBuilder sb6 = new StringBuilder("[onReceive] lite app by byp content ");
                        sb6.append(strG);
                        sb6.append(',');
                        sb6.append(o3Var.f406211d.f395291o);
                        m2.j("MicroMsg.LiteAppBypMsgSyncHandler", sb6.toString(), null);
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("appId");
                        jSONObject.optString("minVersion");
                        String strOptString2 = jSONObject.optString("liteappMsgType");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("liteappMsgContent");
                        if ("dispatchStore".equals(strOptString2)) {
                            int iOptInt = jSONObjectOptJSONObject.optInt("interval", 12);
                            int iOptInt2 = jSONObjectOptJSONObject.optInt("repeat", 0);
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("action");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            String strOptString3 = jSONObjectOptJSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "");
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("payload");
                            if (jSONObjectOptJSONObject3 == null) {
                                jSONObjectOptJSONObject3 = new JSONObject();
                            }
                            String string = jSONObjectOptJSONObject3.toString();
                            kotlin.jvm.internal.o.f(string, "toString(...)");
                            z0.r().O(strOptString, iOptInt, iOptInt2, strOptString3, string, jSONObjectOptJSONObject.optBoolean("forceDispatch", false), jSONObjectOptJSONObject.optInt("aliveDurationSeconds", 600));
                        }
                    }
                }
            }
        }
    }
}
