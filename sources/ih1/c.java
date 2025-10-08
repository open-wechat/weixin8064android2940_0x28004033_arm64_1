package ih1;

import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.wechat.aff.affroam.u;
import hh1.l;
import java.util.Iterator;
import kh1.v;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class c {
    public c(i iVar) {
    }

    public final d a(u device) {
        Object next;
        o.g(device, "device");
        if (o.b(device.f202604e, "deviceId@raom-at")) {
            return l.f261626a.a();
        }
        v vVar = v.f289500a;
        String str = device.f202604e;
        o.f(str, "getDeviceId(...)");
        d dVarE = vVar.e(str);
        if (dVarE == null) {
            Iterator it = l3.Fa().x0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (o.b(((zv1.f) next).field_deviceId, device.f202604e)) {
                    break;
                }
            }
            zv1.f fVar = (zv1.f) next;
            if (fVar != null) {
                String field_deviceId = fVar.field_deviceId;
                o.f(field_deviceId, "field_deviceId");
                g gVarA = g.f270032d.a(fVar.field_productType);
                String field_nickName = fVar.field_nickName;
                o.f(field_nickName, "field_nickName");
                String field_nickName2 = fVar.field_nickName;
                o.f(field_nickName2, "field_nickName");
                dVarE = new d(field_deviceId, gVarA, field_nickName, field_nickName2, "", "", "");
            }
        }
        if (dVarE != null) {
            return dVarE;
        }
        String str2 = device.f202604e;
        o.f(str2, "getDeviceId(...)");
        g gVarA2 = g.f270032d.a(device.f202603d);
        String str3 = device.f202606g;
        o.f(str3, "getDeviceNickname(...)");
        String str4 = device.f202606g;
        o.f(str4, "getDeviceNickname(...)");
        String str5 = device.f202605f;
        o.f(str5, "getDevicePath(...)");
        return new d(str2, gVarA2, str3, str4, str5, "", "");
    }

    public final d b(String str) {
        JSONObject jSONObject;
        String strOptString;
        int iOptInt;
        String strOptString2;
        String strOptString3;
        if (str == null || (strOptString = (jSONObject = new JSONObject(str)).optString("deviceId", null)) == null || (iOptInt = jSONObject.optInt("deviceType", -1)) == -1 || (strOptString2 = jSONObject.optString("deviceNickname", null)) == null) {
            return null;
        }
        String strOptString4 = jSONObject.optString("deviceRemark", "");
        String strOptString5 = jSONObject.optString("devicePath", null);
        if (strOptString5 == null || (strOptString3 = jSONObject.optString("deviceUUID", null)) == null) {
            return null;
        }
        String strOptString6 = jSONObject.optString("uriPath", "");
        g gVarA = g.f270032d.a(iOptInt);
        o.d(strOptString4);
        o.d(strOptString6);
        return new d(strOptString, gVarA, strOptString2, strOptString4, strOptString5, strOptString3, strOptString6);
    }
}
