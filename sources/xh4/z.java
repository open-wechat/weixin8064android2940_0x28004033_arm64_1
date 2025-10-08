package xh4;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.websearch.api.circlesearch.CircleSearchInfo;
import com.tencent.mm.plugin.webview.model.j5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.Metadata;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import tb0.p0;
import xb0.h4;
import yb0.m3;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/z;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class z extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException, NumberFormatException {
        int iIntValue;
        Object[] objArr = new Object[2];
        objArr[0] = str;
        f0 f0Var = null;
        objArr[1] = jSONObject != null ? jSONObject.toString() : null;
        m2.j("LiteAppJsApiStartCircleToSearch", "appid: %s data: %s", objArr);
        if (jSONObject != null) {
            Object obj = jSONObject.get("entrance");
            if (obj instanceof Integer) {
                Object obj2 = jSONObject.get("entrance");
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                iIntValue = ((Integer) obj2).intValue();
            } else if (obj instanceof String) {
                Object obj3 = jSONObject.get("entrance");
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                iIntValue = Integer.parseInt((String) obj3);
            } else {
                iIntValue = 0;
            }
            Map mapR = c1.r(CircleSearchInfo.f171451s.a(jSONObject).b());
            Object obj4 = jSONObject.get("imageLocalId");
            String str2 = obj4 instanceof String ? (String) obj4 : null;
            if (str2 != null) {
                if (str2.length() > 0) {
                    ((h4) ((m3) n0.c(m3.class))).getClass();
                    mapR.put("imgPath", j5.d(str2));
                }
            }
            p0 p0Var = (p0) n0.c(p0.class);
            Context contextC = c();
            kotlin.jvm.internal.o.f(contextC, "getContext(...)");
            ((sb0.e) p0Var).da(contextC, 7, iIntValue, mapR);
            this.f134947f.b();
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            this.f134947f.a("data is null");
        }
    }
}
