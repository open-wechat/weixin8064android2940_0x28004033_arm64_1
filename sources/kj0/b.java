package kj0;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes10.dex */
public abstract class b {
    public static rj0.d a(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(20000);
        if (httpURLConnection.getResponseCode() >= 300) {
            try {
                httpURLConnection.getInputStream().close();
            } catch (Exception e16) {
                m2.e("MicroMsg.Loader.DefaultImageDownloader.HttpClientFactory", e16.getMessage(), null);
            }
            httpURLConnection.disconnect();
            m2.s("MicroMsg.Loader.DefaultImageDownloader.HttpClientFactory", "dz[httpURLConnectionGet 300]", null);
            return null;
        }
        InputStream inputStream = httpURLConnection.getInputStream();
        String contentType = httpURLConnection.getContentType();
        byte[] bArrA = h.a(inputStream);
        try {
            httpURLConnection.getInputStream().close();
        } catch (Exception e17) {
            m2.e("MicroMsg.Loader.DefaultImageDownloader.HttpClientFactory", e17.getMessage(), null);
        }
        httpURLConnection.disconnect();
        return new rj0.d(bArrA, contentType, new rj0.c(bArrA));
    }
}
