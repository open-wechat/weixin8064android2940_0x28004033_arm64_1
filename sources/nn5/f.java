package nn5;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class f {

    /* renamed from: a */
    public final String f312918a;

    /* renamed from: b */
    public final j f312919b;

    /* renamed from: c */
    public final e f312920c = new e();

    /* renamed from: d */
    public final e f312921d = new e();

    /* renamed from: e */
    public final Map f312922e = new HashMap();

    /* renamed from: f */
    public HttpURLConnection f312923f;

    public f(j jVar, String str) {
        this.f312919b = jVar;
        this.f312918a = str;
    }

    public g a() throws IOException {
        HttpURLConnection httpURLConnection = this.f312923f;
        j jVar = this.f312919b;
        httpURLConnection.setRequestMethod(jVar.name());
        HttpURLConnection httpURLConnection2 = this.f312923f;
        HashMap map = (HashMap) this.f312922e;
        for (String str : map.keySet()) {
            httpURLConnection2.setRequestProperty(str, (String) map.get(str));
        }
        if (jVar.equals(j.PUT) || jVar.equals(j.POST)) {
            HttpURLConnection httpURLConnection3 = this.f312923f;
            try {
                byte[] bytes = this.f312921d.a().getBytes(Charset.defaultCharset().name());
                httpURLConnection3.setRequestProperty("Content-Length", String.valueOf(bytes.length));
                if (httpURLConnection3.getRequestProperty("Content-Type") == null) {
                    httpURLConnection3.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                }
                httpURLConnection3.setDoOutput(true);
                httpURLConnection3.getOutputStream().write(bytes);
            } catch (UnsupportedEncodingException e16) {
                throw new ln5.b("Unsupported Charset: " + Charset.defaultCharset().name(), e16);
            }
        }
        return new g(this.f312923f);
    }

    public String b() {
        e eVar = this.f312920c;
        eVar.getClass();
        String str = this.f312918a;
        pn5.c.b(str, "Cannot append to null URL");
        String strA = eVar.a();
        if (strA.equals("")) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder(String.valueOf(str));
        sb6.append(str.indexOf(63) != -1 ? "&" : '?');
        return String.valueOf(sb6.toString()).concat(strA);
    }

    public g c() {
        try {
            String strB = b();
            if (this.f312923f == null) {
                System.setProperty("http.keepAlive", "false");
                this.f312923f = (HttpURLConnection) new URL(strB).openConnection();
            }
            return a();
        } catch (Exception e16) {
            throw new ln5.a(e16);
        }
    }
}
