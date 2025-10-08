package hb5;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public static volatile l f260492a;

    public static l b() {
        if (f260492a == null) {
            synchronized (l.class) {
                if (f260492a == null) {
                    f260492a = new l();
                }
            }
        }
        return f260492a;
    }

    public kb5.e a(String str) {
        String strC;
        if (!j.f260490b.f260481o) {
            g.b.d("MSDKDnsResolver.getAddrsByName() called.", new Object[0]);
            kb5.e eVar = kb5.e.f288282g;
            try {
                return j.b(str, j.f260490b.f260475i, true, false);
            } catch (Exception e16) {
                g.b.c("exception: %s", e16);
                return eVar;
            }
        }
        if (!j.f260491c) {
            throw new IllegalStateException("DnsService".concat(" is not initialized yet"));
        }
        b().getClass();
        g.b.d("MSDKDnsResolver.getDnsDetail() called.", new Object[0]);
        try {
            strC = j.c(str);
        } catch (Exception e17) {
            g.b.d("getDnsDetail exception:" + e17, new Object[0]);
            strC = "";
        }
        kb5.e eVar2 = kb5.e.f288282g;
        if (strC.isEmpty()) {
            ((ib5.c) ib5.d.f269223c).execute(new f(str));
            return eVar2;
        }
        try {
            JSONObject jSONObject = new JSONObject(strC);
            String str2 = (String) jSONObject.get("request_name");
            if (!str2.isEmpty()) {
                ((ib5.c) ib5.d.f269223c).execute(new g(str2));
                if (!j.f260490b.f260481o) {
                    return eVar2;
                }
            }
            String string = jSONObject.get("v4_ips").toString();
            String string2 = jSONObject.get("v6_ips").toString();
            return new kb5.e(string.isEmpty() ? new String[0] : string.split(","), string2.isEmpty() ? new String[0] : string2.split(","));
        } catch (JSONException unused) {
            return eVar2;
        }
    }
}
