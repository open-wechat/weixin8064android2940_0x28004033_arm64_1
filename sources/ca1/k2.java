package ca1;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes4.dex */
public class k2 extends bv4.w implements vt0.q0 {

    /* renamed from: d */
    public static final Map f21176d = new HashMap();

    /* renamed from: e */
    public static final Map f21177e = new HashMap();

    public synchronized void aa(String str, String str2, String str3, int i16, int i17, String str4, vt0.p0 p0Var) {
        if (!x8.K0(str) && !x8.K0(str2) && !x8.K0(str3)) {
            Map map = f21177e;
            List arrayList = (List) ((HashMap) map).get(str);
            if (arrayList == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaUpdateableMsgService", "addOnUpdatableMsgInfoChange token:%s", str);
                arrayList = new ArrayList();
                ((HashMap) map).put(str, arrayList);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaUpdateableMsgService", "addOnUpdatableMsgInfoChange shareKeyHash:%d msgType:%d", Integer.valueOf(str3.hashCode()), Integer.valueOf(i17));
            e2 e2Var = new e2(null);
            e2Var.f21134a = str2;
            e2Var.f21135b = str3;
            e2Var.f21136c = i16;
            e2Var.f21140g = p0Var;
            e2Var.f21138e = i17;
            e2Var.f21139f = str4;
            e2Var.a();
            arrayList.add(e2Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaUpdateableMsgService", "token appId or shareKey is null, return", null);
    }

    public vn0.e da(String str) {
        vn0.f fVar = (vn0.f) h9.Ma(vn0.f.class);
        if (fVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaUpdateableMsgService", "wxaUpdateableMsgStorage is null", null);
            return null;
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaUpdateableMsgService", "shareKey is null, return", null);
            return null;
        }
        int iHashCode = str.hashCode();
        vn0.e eVar = new vn0.e();
        eVar.field_shareKeyHash = iHashCode;
        if (!fVar.get(eVar, "shareKeyHash")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaUpdateableMsgStorage", "WxaUpdateableMsg is null", null);
            eVar = null;
        }
        if (eVar != null) {
            return eVar;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaUpdateableMsgService", "shareKey:%s, shareKeyHash:%d, wxaUpdateableMsg is null", str, Integer.valueOf(str.hashCode()));
        return null;
    }

    public boolean fa(String str, int i16, int i17) {
        vn0.f fVar = (vn0.f) h9.Ma(vn0.f.class);
        boolean zUpdate = false;
        if (fVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaUpdateableMsgService", "wxaUpdateableMsgStorage is null, err", null);
            return false;
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaUpdateableMsgStorage", "shareKey is null, err", null);
        } else {
            vn0.e eVar = new vn0.e();
            eVar.field_shareKeyHash = str.hashCode();
            boolean z16 = fVar.get(eVar, new String[0]);
            eVar.field_btnState = i16;
            eVar.field_msgType = i17;
            zUpdate = z16 ? fVar.update(eVar, new String[0]) : fVar.insert(eVar);
        }
        str.getClass();
        if (zUpdate) {
            s.e.a(((HashMap) f21176d).get(str));
        }
        return zUpdate;
    }
}
