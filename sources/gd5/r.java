package gd5;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class r {

    /* renamed from: a */
    public long f237624a;

    /* renamed from: b */
    public int f237625b;

    /* renamed from: c */
    public String f237626c;

    /* renamed from: d */
    public final String f237627d;

    /* renamed from: e */
    public String f237628e;

    /* renamed from: f */
    public final ArrayList f237629f;

    /* renamed from: g */
    public String f237630g;

    public r(String str, String str2) throws JSONException {
        this.f237624a = -1L;
        this.f237625b = -1;
        this.f237626c = "";
        this.f237627d = "";
        this.f237629f = null;
        this.f237630g = "";
        this.f237628e = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("certs")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("certs");
                if (jSONArrayOptJSONArray.length() < 2) {
                    h.b("Soter.SoterPubKeyModel", "certificates train not enough", new Object[0]);
                }
                h.c("Soter.SoterPubKeyModel", "certs size: [%d]", Integer.valueOf(jSONArrayOptJSONArray.length()));
                this.f237629f = new ArrayList();
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    this.f237629f.add(jSONArrayOptJSONArray.getString(i16));
                }
                try {
                    a.a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(((String) this.f237629f.get(0)).getBytes())), this);
                } catch (Exception e16) {
                    h.d("Soter.SoterPubKeyModel", e16, "soter: loadDeviceInfo from attestationCert failed");
                }
                jSONObject.put("cpu_id", this.f237626c);
                jSONObject.put("uid", this.f237625b);
                jSONObject.put("counter", this.f237624a);
                this.f237628e = jSONObject.toString();
            } else {
                this.f237624a = jSONObject.optLong("counter");
                this.f237625b = jSONObject.optInt("uid");
                this.f237626c = jSONObject.optString("cpu_id");
                this.f237627d = jSONObject.optString("pub_key");
            }
        } catch (Exception unused) {
            h.b("Soter.SoterPubKeyModel", "soter: pub key model failed", new Object[0]);
        }
        this.f237630g = str2;
    }

    public String toString() {
        return "SoterPubKeyModel{counter=" + this.f237624a + ", uid=" + this.f237625b + ", cpu_id='" + this.f237626c + "', pub_key_in_x509='" + this.f237627d + "', rawJson='" + this.f237628e + "', signature='" + this.f237630g + "'}";
    }

    public r(Certificate[] certificateArr) throws JSONException {
        this.f237624a = -1L;
        this.f237625b = -1;
        this.f237626c = "";
        this.f237627d = "";
        this.f237628e = "";
        this.f237629f = null;
        this.f237630g = "";
        if (certificateArr != null) {
            try {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = new JSONArray();
                for (int i16 = 0; i16 < certificateArr.length; i16++) {
                    Certificate certificate = certificateArr[i16];
                    Base64.encodeToString(certificate.getEncoded(), 2);
                    String strB = a.b(certificate);
                    if (i16 == 0) {
                        try {
                            a.a((X509Certificate) certificate, this);
                        } catch (Exception e16) {
                            h.d("Soter.SoterPubKeyModel", e16, "soter: loadDeviceInfo from attestationCert failed");
                        }
                    }
                    jSONArray.put(strB);
                    arrayList.add(strB);
                }
                this.f237629f = arrayList;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("certs", jSONArray);
                jSONObject.put("cpu_id", this.f237626c);
                jSONObject.put("uid", this.f237625b);
                jSONObject.put("counter", this.f237624a);
                this.f237628e = jSONObject.toString();
            } catch (Exception unused) {
                h.b("Soter.SoterPubKeyModel", "soter: pub key model failed", new Object[0]);
            }
        }
    }
}
