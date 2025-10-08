package xp4;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* loaded from: classes14.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public static final y f426174a = new y();

    public final yu0.b a(String url, boolean z16, a0 a0Var) {
        InputStream inputStream;
        InputStream inputStream2;
        kotlin.jvm.internal.o.g(url, "url");
        z zVar = new z(url, z16, a0Var);
        try {
            zVar.c();
            int iB = zVar.b();
            HttpURLConnection httpURLConnection = zVar.f426179a;
            InputStream inputStream3 = httpURLConnection != null ? httpURLConnection.getInputStream() : null;
            if (iB >= 300) {
                if (a0Var != null) {
                    System.currentTimeMillis();
                }
                x8.v1(inputStream3);
                if (a0Var != null) {
                    System.currentTimeMillis();
                }
                try {
                    HttpURLConnection httpURLConnection2 = zVar.f426179a;
                    if (httpURLConnection2 != null && (inputStream2 = httpURLConnection2.getInputStream()) != null) {
                        inputStream2.close();
                    }
                    HttpURLConnection httpURLConnection3 = zVar.f426179a;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                    }
                } catch (Exception unused) {
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizImageHttpClientFactory", "httpURLConnectionGet responseCode: %d", Integer.valueOf(iB));
                zVar.d(iB);
                return null;
            }
            yu0.b bVarA = zVar.a(inputStream3);
            if (a0Var != null) {
                System.currentTimeMillis();
            }
            x8.v1(inputStream3);
            if (a0Var != null) {
                System.currentTimeMillis();
            }
            try {
                HttpURLConnection httpURLConnection4 = zVar.f426179a;
                if (httpURLConnection4 != null && (inputStream = httpURLConnection4.getInputStream()) != null) {
                    inputStream.close();
                }
                HttpURLConnection httpURLConnection5 = zVar.f426179a;
                if (httpURLConnection5 != null) {
                    httpURLConnection5.disconnect();
                }
            } catch (Exception unused2) {
            }
            zVar.e(bVarA);
            return bVarA;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BizImageHttpClientFactory", e16, "httpURLConnectionGet exception: ", new Object[0]);
            zVar.d(-1);
            return null;
        }
    }
}
