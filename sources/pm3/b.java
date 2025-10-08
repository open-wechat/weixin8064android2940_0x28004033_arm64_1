package pm3;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.nm;
import wq4.vn5;
import wq4.wn5;

/* loaded from: classes9.dex */
public final class b {
    public b(i iVar) {
    }

    public final String a(nm nmVar) {
        wn5 wn5Var;
        String str;
        String str2;
        if (nmVar == null) {
            return "";
        }
        lf0.g gVar = new lf0.g();
        try {
            gVar.o("resp_handshake_type_flag", nmVar.f405753g);
            int i16 = nmVar.f405753g;
            if ((i16 & 1) != 0) {
                vn5 vn5Var = nmVar.f405750d;
                if (vn5Var != null && (str2 = vn5Var.f412681e) != null) {
                    gVar.h("signature_plain_json", str2);
                }
            } else if ((i16 & 2) != 0 && (wn5Var = nmVar.f405751e) != null && (str = wn5Var.f413573f) != null) {
                gVar.h("signature_plain_json", str);
            }
            vn5 vn5Var2 = nmVar.f405750d;
            if (vn5Var2 != null) {
                if ((vn5Var2 != null ? vn5Var2.f412680d : null) != null) {
                    gVar.h("ecdsa_signature", Base64.encodeToString(vn5Var2.f412680d.f181696a, 2));
                }
            }
            wn5 wn5Var2 = nmVar.f405751e;
            if (wn5Var2 != null) {
                if ((wn5Var2 != null ? wn5Var2.f413571d : null) != null) {
                    gVar.h("hmac_signature", Base64.encodeToString(wn5Var2.f413571d.f181696a, 2));
                }
                wn5 wn5Var3 = nmVar.f405751e;
                if ((wn5Var3 != null ? wn5Var3.f413572e : null) != null) {
                    gVar.h("local_base_key", Base64.encodeToString(wn5Var3.f413572e.f181696a, 2));
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.Rtos.NetSceneBuildDeviceSecureChannel", "parse json fail: %s", e16);
        }
        String string = gVar.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final a b(String json) {
        o.g(json, "json");
        a aVar = new a();
        lf0.g gVar = new lf0.g(json);
        aVar.f328885a = gVar.optInt("req_handshake_type_flag", 0);
        lf0.g gVarB = gVar.b("ecdh_req");
        if (gVarB != null) {
            String strOptString = gVarB.optString("device4wxapp_ecdh_pub_key");
            o.f(strOptString, "optString(...)");
            aVar.f328886b = strOptString;
            String strOptString2 = gVarB.optString("wxapp4device_ecdh_pub_key");
            o.f(strOptString2, "optString(...)");
            aVar.f328887c = strOptString2;
            String strOptString3 = gVarB.optString("local_base_key");
            o.f(strOptString3, "optString(...)");
            aVar.f328888d = strOptString3;
        }
        lf0.g gVarB2 = gVar.b("psk_req");
        if (gVarB2 != null) {
            String strOptString4 = gVarB2.optString("ticket_key");
            o.f(strOptString4, "optString(...)");
            aVar.f328889e = strOptString4;
        }
        lf0.g gVarB3 = gVar.b("handshake_base_req");
        if (gVarB3 != null) {
            String strOptString5 = gVarB3.optString("device_random");
            o.f(strOptString5, "optString(...)");
            aVar.f328890f = strOptString5;
            String strOptString6 = gVarB3.optString("wxapp_random");
            o.f(strOptString6, "optString(...)");
            aVar.f328891g = strOptString6;
            String strOptString7 = gVarB3.optString("client_id");
            o.f(strOptString7, "optString(...)");
            aVar.f328892h = strOptString7;
            aVar.f328893i = gVarB3.getInt("hw_client_version");
            String strOptString8 = gVarB3.optString("hw_device_type");
            o.f(strOptString8, "optString(...)");
            aVar.f328894j = strOptString8;
        }
        return aVar;
    }
}
