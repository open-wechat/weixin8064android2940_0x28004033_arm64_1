package com.tencent.youtu.ytcommon.auth;

import android.text.TextUtils;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes6.dex */
public class HttpUtil {
    private static final String CHARSET_UTF8 = "UTF-8";
    private static final int DEFAULT_TIMEOUT_MILLIS = 10000;

    public interface HttpResponseListener {
        void onFail(int i16);

        void onSuccess(String str);
    }

    private static HttpURLConnection buildConnection(String str, int i16) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(i16);
        httpURLConnection.setReadTimeout(i16);
        return httpURLConnection;
    }

    private static String getResponse(HttpURLConnection httpURLConnection, HttpResponseListener httpResponseListener) throws IOException {
        int responseCode;
        try {
            responseCode = httpURLConnection.getResponseCode();
        } catch (Exception unused) {
        }
        if (responseCode != 200) {
            if (httpResponseListener != null) {
                httpResponseListener.onFail(responseCode);
            }
            return null;
        }
        InputStream inputStream = httpURLConnection.getInputStream();
        StringBuilder sb6 = new StringBuilder();
        byte[] bArr = new byte[1024];
        while (true) {
            int i16 = inputStream.read(bArr);
            if (i16 == -1) {
                break;
            }
            sb6.append(new String(bArr, 0, i16));
        }
        inputStream.close();
        String string = sb6.toString();
        if (httpResponseListener != null) {
            httpResponseListener.onSuccess(string);
        }
        return string;
    }

    public static String post(String str, String str2, HttpResponseListener httpResponseListener) throws IOException {
        HttpURLConnection httpURLConnectionBuildConnection = buildConnection(str, 10000);
        httpURLConnectionBuildConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnectionBuildConnection.setRequestMethod("POST");
        if (!TextUtils.isEmpty(str2)) {
            OutputStream outputStream = httpURLConnectionBuildConnection.getOutputStream();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
            bufferedWriter.write(str2);
            bufferedWriter.flush();
            bufferedWriter.close();
            outputStream.close();
        }
        return getResponse(httpURLConnectionBuildConnection, httpResponseListener);
    }
}
