package s74;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes6.dex */
public abstract class l {
    public static yu0.b a(String str, int i16, int i17) throws Throwable {
        InputStream inputStream;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        m2.j("MicroMsg.imageload.TingImageDownloader.TingHttpClientFactory", "openConnection %d, %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 <= 0) {
            i16 = 15000;
        }
        httpURLConnection.setConnectTimeout(i16);
        if (i17 <= 0) {
            i17 = 20000;
        }
        httpURLConnection.setReadTimeout(i17);
        InputStream inputStream2 = null;
        if (httpURLConnection.getResponseCode() >= 300) {
            try {
                httpURLConnection.getInputStream().close();
            } catch (Exception e16) {
                m2.e("MicroMsg.imageload.TingImageDownloader.TingHttpClientFactory", e16.getMessage(), null);
            }
            httpURLConnection.disconnect();
            m2.s("MicroMsg.imageload.TingImageDownloader.TingHttpClientFactory", "dz[httpURLConnectionGet 300]", null);
            return null;
        }
        try {
            inputStream = httpURLConnection.getInputStream();
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            String contentType = httpURLConnection.getContentType();
            byte[] bArrD = com.tencent.mm.modelimage.loader.impr.f.d(inputStream, 0L, false);
            try {
                httpURLConnection.getInputStream().close();
            } catch (Exception e17) {
                m2.e("MicroMsg.imageload.TingImageDownloader.TingHttpClientFactory", e17.getMessage(), null);
            }
            httpURLConnection.disconnect();
            yu0.b bVar = new yu0.b(bArrD, contentType);
            try {
                inputStream.close();
            } catch (Exception e18) {
                m2.n("MicroMsg.imageload.TingImageDownloader.TingHttpClientFactory", e18, "httpURLConnectionGet exception", new Object[0]);
            }
            return bVar;
        } catch (Throwable th7) {
            th = th7;
            inputStream2 = inputStream;
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                } catch (Exception e19) {
                    m2.n("MicroMsg.imageload.TingImageDownloader.TingHttpClientFactory", e19, "httpURLConnectionGet exception", new Object[0]);
                }
            }
            throw th;
        }
    }
}
