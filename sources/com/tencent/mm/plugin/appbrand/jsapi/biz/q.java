package com.tencent.mm.plugin.appbrand.jsapi.biz;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.s5;
import yt.y2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/biz/q;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class q implements com.tencent.mm.ipcinvoker.i<IPCString, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null && rVar != null) {
            rVar.a(new IPCVoid());
        }
        y2 y2Var = (y2) bv4.n0.c(y2.class);
        kotlin.jvm.internal.o.d(iPCString);
        String str = iPCString.f64406d;
        ((av.m) y2Var).getClass();
        com.tencent.wechat.iam.biz.e0 e0Var = av.k.f9438a;
        if (str == null) {
            m2.s("BizProfileDraftDataUtil", "setBizProfileDraftAppMsgIdTask id null", null);
            str = "";
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray(str);
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
            if (jSONObjectOptJSONObject != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("appMsgId", -1);
                long jOptLong = jSONObjectOptJSONObject.optLong(AppMeasurement.Param.TIMESTAMP, -1L);
                jSONObjectOptJSONObject.toString();
                s5 s5Var = new s5();
                s5Var.f409611d = iOptInt;
                s5Var.f409612e = jOptLong;
                arrayList.add(s5Var);
            }
        }
        av.k.f9438a.f(arrayList);
    }
}
