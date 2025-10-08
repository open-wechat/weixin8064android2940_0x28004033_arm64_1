package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.HashMap;
import java.util.Map;
import lb1.j2;

/* loaded from: classes8.dex */
public final class g0 implements lb1.f0 {

    /* renamed from: a */
    public final /* synthetic */ PhoneItem f428971a;

    /* renamed from: b */
    public final /* synthetic */ j2 f428972b;

    /* renamed from: c */
    public final /* synthetic */ p5 f428973c;

    /* renamed from: d */
    public final /* synthetic */ e65.b f428974d;

    public g0(PhoneItem phoneItem, j2 j2Var, p5 p5Var, e65.b bVar) {
        this.f428971a = phoneItem;
        this.f428972b = j2Var;
        this.f428973c = p5Var;
        this.f428974d = bVar;
    }

    public void a(boolean z16, Map result) {
        kotlin.jvm.internal.o.g(result, "result");
        e65.b bVar = this.f428974d;
        if (!z16) {
            bVar.a(result.get("errMsg"));
            return;
        }
        PhoneItem phoneItem = this.f428971a;
        boolean z17 = phoneItem.f82309n;
        j2 j2Var = this.f428972b;
        if (z17) {
            if (j2Var != null) {
                Long lValueOf = Long.valueOf(j2Var.f297175g);
                kotlin.jvm.internal.o.d(lValueOf);
                j2Var.f297175g = lValueOf.longValue() + 1;
            }
        } else if (j2Var != null) {
            Long lValueOf2 = Long.valueOf(j2Var.f297176h);
            kotlin.jvm.internal.o.d(lValueOf2);
            j2Var.f297176h = lValueOf2.longValue() + 1;
        }
        String appId = this.f428973c.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        j2Var.getClass();
        j2Var.A = appId;
        String strA = z2.a(z2.a(phoneItem.f82302d));
        kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
        j2Var.B = strA;
        Object[] objArr = new Object[1];
        com.tencent.mm.plugin.appbrand.jsapi.i0 i0Var = new com.tencent.mm.plugin.appbrand.jsapi.i0("ok", new Object[0]);
        HashMap map = new HashMap();
        String str = (String) result.get("encryptedData");
        if (str == null) {
            str = "";
        }
        map.put("encryptedData", str);
        String str2 = (String) result.get("iv");
        if (str2 == null) {
            str2 = "";
        }
        map.put("iv", str2);
        String str3 = (String) result.get("cloud_id");
        map.put("cloud_id", str3 != null ? str3 : "");
        ((HashMap) i0Var.f76510a).put("data", result.get("data"));
        i0Var.a(map);
        objArr[0] = i0Var;
        bVar.c(objArr);
        lb1.o0.f297233a.e(phoneItem);
    }
}
