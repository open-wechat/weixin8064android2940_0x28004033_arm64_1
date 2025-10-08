package r33;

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
    public final /* synthetic */ c f341773a;

    public b(c cVar) {
        this.f341773a = cVar;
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
        int i16 = result.f88507d;
        String str = result.f88508e;
        m2.j("MicroMsg.MBJsApiTransferBase", "errCode:" + i16 + " errMsg:" + str, null);
        ((m) ((y) j1.s(y.class))).a(map, result);
        c cVar = this.f341773a;
        if (vs3Var == null) {
            cVar.r().invoke(cVar.h(2, "errCode:" + i16 + str));
            return;
        }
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
        if (vs3Var.f412794d == 0) {
            cVar.r().invoke(cVar.l(map));
            return;
        }
        cVar.r().invoke(cVar.h(1, "fail ret:" + vs3Var.f412794d + " retData:" + map + " errMsg:" + str));
    }
}
