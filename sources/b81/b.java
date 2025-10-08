package b81;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.brandservice.api.TransferResultInfo;
import com.tencent.mm.sdk.platformtools.m2;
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
public final class b implements z {

    /* renamed from: a */
    public final /* synthetic */ c f13016a;

    /* renamed from: b */
    public final /* synthetic */ int f13017b;

    /* renamed from: c */
    public final /* synthetic */ c0 f13018c;

    public b(c cVar, int i16, c0 c0Var) {
        this.f13016a = cVar;
        this.f13017b = i16;
        this.f13018c = c0Var;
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
        c cVar = this.f13016a;
        String strC = cVar.C();
        StringBuilder sb6 = new StringBuilder("[transferRequest-");
        int i16 = this.f13017b;
        sb6.append(i16);
        sb6.append("] errMsg: ");
        sb6.append(result.f88508e);
        sb6.append(", response: ");
        sb6.append(vs3Var != null ? vs3Var.f412794d : -1);
        m2.j(strC, sb6.toString(), null);
        ((m) ((y) j1.s(y.class))).a(map, result);
        c0 c0Var = this.f13018c;
        if (vs3Var == null) {
            map.put("errCode", -1);
            cVar.getClass();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", -1);
            c0Var.a(i16, cVar.t("fail", map));
            return;
        }
        map.put("errCode", Integer.valueOf(vs3Var.f412794d));
        String str2 = vs3Var.f412796f;
        if (str2 == null) {
            str2 = "";
        }
        map.put("result", str2);
        LinkedList<km3> header = vs3Var.f412797g;
        o.f(header, "header");
        if (!header.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            o.f(header, "header");
            for (km3 km3Var : header) {
                String str3 = km3Var.f403255d;
                if (!(str3 == null || str3.length() == 0)) {
                    jSONObject.put(km3Var.f403255d, km3Var.f403256e);
                }
            }
            map.put("header", jSONObject);
        }
        int i17 = vs3Var.f412794d;
        if (i17 == 0) {
            cVar.getClass();
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            c0Var.a(i16, cVar.t("ok", map));
            return;
        }
        String str5 = "fail " + vs3Var.f412795e;
        cVar.getClass();
        String str6 = str5 != null ? str5 : "";
        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", Integer.valueOf(i17));
        c0Var.a(i16, cVar.t(str6, map));
    }
}
