package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc.b f172372d;

    public n3(o3 o3Var, zc.b bVar) {
        this.f172372d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, IOException {
        zc.b bVar = this.f172372d;
        String strOptString = bVar.f443392b.f380908c.optString("url");
        JSONObject jSONObjectOptJSONObject = bVar.f443392b.f380908c.optJSONObject("header");
        String strOptString2 = bVar.f443392b.f380908c.optString(oa.b.METHOD);
        String strOptString3 = bVar.f443392b.f380908c.optString("body");
        JSONObject jSONObject = new JSONObject();
        if (x8.K0(strOptString)) {
            try {
                jSONObject.put("errMsg", "url is null");
            } catch (JSONException unused) {
            }
            bVar.c("fail", jSONObject);
            return;
        }
        if (x8.K0(strOptString2) || !(strOptString2.equalsIgnoreCase("GET") || strOptString2.equalsIgnoreCase("POST"))) {
            try {
                jSONObject.put("errMsg", "method is valid");
            } catch (JSONException unused2) {
            }
            bVar.c("fail", jSONObject);
            return;
        }
        try {
            URL url = new URL(strOptString);
            String strA = com.tencent.xweb.d.g().a("." + url.getHost());
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(true);
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    httpURLConnection.addRequestProperty(next, jSONObjectOptJSONObject.optString(next));
                }
            }
            httpURLConnection.addRequestProperty("user-agent", ((zc.a) bVar.f443391a).getRuntime().e());
            if (strA != null) {
                httpURLConnection.addRequestProperty("cookie", strA);
            }
            if (strOptString2.equalsIgnoreCase("GET")) {
                httpURLConnection.setRequestMethod("GET");
            } else if (strOptString2.equalsIgnoreCase("POST")) {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoOutput(true);
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(httpURLConnection.getOutputStream(), rv.f32703b));
                bufferedWriter.write(strOptString3);
                bufferedWriter.flush();
                bufferedWriter.close();
            }
            int responseCode = httpURLConnection.getResponseCode();
            String responseMessage = httpURLConnection.getResponseMessage();
            if (responseCode != 200 && responseCode != 206) {
                jSONObject.put("responseMsg", responseMessage);
                bVar.c("fail", jSONObject);
                return;
            }
            String contentEncoding = httpURLConnection.getContentEncoding();
            InputStream inputStream = httpURLConnection.getInputStream();
            InputStream bufferedInputStream = (contentEncoding == null || !contentEncoding.toLowerCase().contains("gzip")) ? new BufferedInputStream(inputStream) : new GZIPInputStream(inputStream);
            InputStreamReader inputStreamReader = new InputStreamReader(bufferedInputStream);
            char[] cArr = new char[4096];
            StringWriter stringWriter = new StringWriter();
            while (true) {
                try {
                    try {
                        int i16 = inputStreamReader.read(cArr);
                        if (-1 == i16) {
                            break;
                        } else {
                            stringWriter.write(cArr, 0, i16);
                        }
                    } catch (Throwable th6) {
                        x8.v1(inputStreamReader);
                        x8.v1(bufferedInputStream);
                        jSONObject.put("responseMsg", responseMessage);
                        jSONObject.put("data", stringWriter.toString());
                        bVar.e(jSONObject);
                        throw th6;
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequest", "convertStreamToString: read, %s", e16.getMessage());
                    jSONObject.put("errMsg", e16.getMessage());
                    bVar.c("fail", jSONObject);
                    x8.v1(inputStreamReader);
                    x8.v1(bufferedInputStream);
                    jSONObject.put("responseMsg", responseMessage);
                    jSONObject.put("data", stringWriter.toString());
                }
            }
            x8.v1(inputStreamReader);
            x8.v1(bufferedInputStream);
            jSONObject.put("responseMsg", responseMessage);
            jSONObject.put("data", stringWriter.toString());
            bVar.e(jSONObject);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequest", e17.getMessage(), null);
            try {
                jSONObject.put("errMsg", e17.getMessage());
            } catch (JSONException unused3) {
            }
            bVar.c("fail", jSONObject);
        }
    }
}
