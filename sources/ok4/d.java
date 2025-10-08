package ok4;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.g;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import sj1.y;
import sj1.z;
import vk1.m;
import wq4.km3;
import wq4.vs3;

/* loaded from: classes6.dex */
public final class d implements z {

    /* renamed from: a */
    public final String f320355a;

    /* renamed from: b */
    public final String f320356b;

    /* renamed from: c */
    public final WeakReference f320357c;

    public d(String callbackId, String funcName, WeakReference jsApiHandlerReference) {
        o.g(callbackId, "callbackId");
        o.g(funcName, "funcName");
        o.g(jsApiHandlerReference, "jsApiHandlerReference");
        this.f320355a = callbackId;
        this.f320356b = funcName;
        this.f320357c = jsApiHandlerReference;
    }

    @Override // sj1.z
    public boolean a(TransferRequestInfo transferRequestInfo) {
        return false;
    }

    @Override // sj1.z
    public void b(TransferResultInfo result) throws JSONException {
        o.g(result, "result");
        vs3 vs3Var = result.f88509f;
        HashMap map = new HashMap();
        StringBuilder sb6 = new StringBuilder("[transferRequest-");
        String str = this.f320356b;
        sb6.append(str);
        sb6.append("] errMsg: %s, response: %s");
        String string = sb6.toString();
        Object[] objArr = new Object[2];
        objArr[0] = result.f88508e;
        objArr[1] = vs3Var != null ? Integer.valueOf(vs3Var.f412794d) : null;
        m2.j("MicroMsg.JsApiTransferRequestBase", string, objArr);
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1454L, 184L, 1L);
        g gVar = (g) this.f320357c.get();
        if (gVar == null) {
            g0Var.B(1454L, 185L, 1L);
            m2.e("MicroMsg.JsApiTransferRequestBase", "jsApiHandler is recycled", null);
            return;
        }
        ((m) ((y) j1.s(y.class))).a(map, result);
        String str2 = this.f320355a;
        if (vs3Var == null) {
            map.put("errCode", -1);
            gVar.c(str2, str + ":fail", map);
            return;
        }
        map.put("errCode", Integer.valueOf(vs3Var.f412794d));
        String str3 = vs3Var.f412796f;
        if (str3 == null) {
            str3 = "";
        }
        map.put("result", str3);
        LinkedList<km3> header = vs3Var.f412797g;
        o.f(header, "header");
        if (!header.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            o.f(header, "header");
            for (km3 km3Var : header) {
                String str4 = km3Var.f403255d;
                if (!(str4 == null || str4.length() == 0)) {
                    jSONObject.put(km3Var.f403255d, km3Var.f403256e);
                }
            }
            map.put("header", jSONObject);
        }
        if (vs3Var.f412794d == 0) {
            gVar.c(str2, str + ":ok", map);
            return;
        }
        gVar.c(str2, str + ":fail " + vs3Var.f412795e, map);
    }
}
