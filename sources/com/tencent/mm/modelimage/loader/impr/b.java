package com.tencent.mm.modelimage.loader.impr;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes6.dex */
public abstract class b {
    public static yu0.b a(String str, long j16) throws Throwable {
        InputStream inputStream;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(20000);
        InputStream inputStream2 = null;
        if (httpURLConnection.getResponseCode() >= 300) {
            try {
                httpURLConnection.getInputStream().close();
            } catch (Exception e16) {
                m2.e("MicroMsg.imageload.DefaultImageDownloader.HttpClientFactory", e16.getMessage(), null);
            }
            httpURLConnection.disconnect();
            m2.s("MicroMsg.imageload.DefaultImageDownloader.HttpClientFactory", "dz[httpURLConnectionGet 300]", null);
            return null;
        }
        try {
            inputStream = httpURLConnection.getInputStream();
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            String contentType = httpURLConnection.getContentType();
            byte[] bArrD = f.d(inputStream, j16, false);
            try {
                httpURLConnection.getInputStream().close();
            } catch (Exception e17) {
                m2.e("MicroMsg.imageload.DefaultImageDownloader.HttpClientFactory", e17.getMessage(), null);
            }
            httpURLConnection.disconnect();
            yu0.b bVar = new yu0.b(bArrD, contentType);
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
            return bVar;
        } catch (Throwable th7) {
            th = th7;
            inputStream2 = inputStream;
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }
}
