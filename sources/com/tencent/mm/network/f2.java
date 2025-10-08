package com.tencent.mm.network;

import com.tencent.mm.sdk.platformtools.w4;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class f2 implements g2 {

    /* renamed from: a, reason: collision with root package name */
    public HttpURLConnection f67849a;

    /* renamed from: b, reason: collision with root package name */
    public final int f67850b;

    /* renamed from: c, reason: collision with root package name */
    public String f67851c;

    /* renamed from: d, reason: collision with root package name */
    public URL f67852d;

    /* renamed from: e, reason: collision with root package name */
    public Map f67853e = null;

    public f2(URL url, int i16) {
        this.f67852d = url;
        this.f67850b = i16;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        this.f67849a = httpURLConnection;
        if (1 == i16) {
            httpURLConnection.setInstanceFollowRedirects(false);
        }
    }

    @Override // com.tencent.mm.network.g2
    public String a() {
        return this.f67849a.getContentType();
    }

    @Override // com.tencent.mm.network.g2
    public int b() throws Exception {
        int i16 = this.f67850b;
        if (1 == i16 && this.f67853e == null) {
            this.f67853e = this.f67849a.getRequestProperties();
        }
        int responseCode = -1;
        try {
            responseCode = this.f67849a.getResponseCode();
            if (1 != i16 || 302 != responseCode) {
                if (1 == i16 && 200 != responseCode && w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                    n.g(this.f67851c);
                }
                return responseCode;
            }
            String headerField = this.f67849a.getHeaderField("Location");
            if (headerField == null) {
                return responseCode;
            }
            this.f67852d = new URL(this.f67852d, headerField);
            try {
                this.f67849a.getInputStream().close();
            } catch (Exception e16) {
                e16.getMessage();
            }
            this.f67849a.disconnect();
            HttpURLConnection httpURLConnection = (HttpURLConnection) this.f67852d.openConnection();
            this.f67849a = httpURLConnection;
            httpURLConnection.setInstanceFollowRedirects(false);
            Map map = this.f67853e;
            if (map != null) {
                for (String str : map.keySet()) {
                    if (!str.equals("Host") && !str.equals("X-Online-Host")) {
                        List list = (List) this.f67853e.get(str);
                        for (int i17 = 0; i17 < list.size(); i17++) {
                            this.f67849a.setRequestProperty(str, (String) list.get(i17));
                        }
                    }
                }
            }
            this.f67849a.setRequestProperty("Host", this.f67852d.getHost());
            this.f67849a.setRequestProperty("X-Online-Host", this.f67852d.getHost());
            return b();
        } catch (Exception e17) {
            if (1 == i16 && 200 != responseCode && w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                n.g(this.f67851c);
            }
            throw e17;
        }
    }

    @Override // com.tencent.mm.network.g2
    public void c(String str) {
        this.f67849a.setRequestProperty("Referer", str);
    }

    @Override // com.tencent.mm.network.g2
    public void d(int i16) {
        this.f67849a.setConnectTimeout(i16);
    }

    @Override // com.tencent.mm.network.g2
    public void disconnect() throws IOException {
        HttpURLConnection httpURLConnection = this.f67849a;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.getInputStream().close();
            } catch (Exception e16) {
                e16.getMessage();
            }
            this.f67849a.disconnect();
        }
    }

    @Override // com.tencent.mm.network.g2
    public void e(String str, String str2) {
        this.f67849a.setRequestProperty(str, str2);
    }

    @Override // com.tencent.mm.network.g2
    public String f(String str) {
        if (1 == this.f67850b && this.f67853e == null) {
            this.f67853e = this.f67849a.getRequestProperties();
        }
        return this.f67849a.getHeaderField(str);
    }

    @Override // com.tencent.mm.network.g2
    public void g(boolean z16) {
        this.f67849a.setUseCaches(z16);
    }

    @Override // com.tencent.mm.network.g2
    public InputStream getInputStream() throws Exception {
        if (1 == this.f67850b) {
            if (this.f67853e == null) {
                this.f67853e = this.f67849a.getRequestProperties();
            }
            b();
        }
        return this.f67849a.getInputStream();
    }

    @Override // com.tencent.mm.network.g2
    public void h(int i16) {
        this.f67849a.setReadTimeout(i16);
    }

    public void i() throws IOException {
        if (1 == this.f67850b && this.f67853e == null) {
            this.f67853e = this.f67849a.getRequestProperties();
        }
        this.f67849a.connect();
    }

    public Map j() {
        if (1 == this.f67850b && this.f67853e == null) {
            this.f67853e = this.f67849a.getRequestProperties();
        }
        return this.f67849a.getHeaderFields();
    }

    public void k(String str) {
        this.f67849a.setRequestMethod(str);
    }

    public String toString() {
        return this.f67849a.toString();
    }
}
