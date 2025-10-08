package com.tencent.mm.plugin.report.service;

import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import nt0.w1;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.json.JSONArray;
import org.json.JSONObject;
import rg0.j1;
import tq4.lf;

/* loaded from: classes11.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Callable f148965d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f148966e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f148967f;

    public p0(g0 g0Var, Callable callable, String str, long j16) {
        this.f148965d = callable;
        this.f148966e = str;
        this.f148967f = j16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String strS;
        int iH;
        InputStream content;
        InputStream inputStream = null;
        if (a3.q() && j1.a()) {
            iH = j1.b().h();
            strS = j1.u().d() == null ? null : w1.s();
        } else {
            strS = null;
            iH = 0;
        }
        try {
            try {
                try {
                    String string = a3.f181960a.getSharedPreferences("system_config_prefs", 0).getString("support.weixin.qq.com", "support.weixin.qq.com");
                    JSONArray jSONArray = (JSONArray) this.f148965d.call();
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i16);
                        jSONObject.put("tag", this.f148966e);
                        jSONObject.put("uin", iH);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObjectPut = new JSONObject().put("protocol_ver", 1).put("phone", lf.f366623d).put("os_ver", vn.q.f384892a).put("report_time", this.f148967f);
                    String str = com.tencent.mm.sdk.platformtools.z.f182620e;
                    boolean z16 = x8.f182599a;
                    if (str == null) {
                        str = "";
                    }
                    byte[] bytes = jSONObject2.put("head", jSONObjectPut.put("revision", str)).put("items", jSONArray).toString().getBytes();
                    int length2 = bytes.length;
                    String lowerCase = rj.k.g(String.format("weixin#$()%d%d", Integer.valueOf(lf.f366626g), Integer.valueOf(length2)).getBytes()).toLowerCase();
                    byte[] bArrA = rj.y.a(bytes);
                    PByteArray pByteArray = new PByteArray();
                    rj.d.b(pByteArray, bArrA, lowerCase.getBytes());
                    StringBuilder sb6 = new StringBuilder(256);
                    sb6.append("https://");
                    sb6.append(string);
                    sb6.append("/cgi-bin/mmsupport-bin/stackreport");
                    sb6.append("?version=");
                    sb6.append(Integer.toHexString(lf.f366626g));
                    sb6.append("&devicetype=");
                    sb6.append(vn.q.f384892a);
                    sb6.append("&filelength=");
                    sb6.append(length2);
                    sb6.append("&sum=");
                    sb6.append(lowerCase);
                    sb6.append("&reporttype=1&NewReportType=110");
                    if (strS != null && strS.length() != 0) {
                        sb6.append("&username=");
                        sb6.append(strS);
                    }
                    String string2 = sb6.toString();
                    DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
                    HttpPost httpPost = new HttpPost(string2);
                    ByteArrayEntity byteArrayEntity = new ByteArrayEntity(pByteArray.value);
                    byteArrayEntity.setContentType("binary/octet-stream");
                    httpPost.setEntity(byteArrayEntity);
                    content = defaultHttpClient.execute(httpPost).getEntity().getContent();
                    try {
                        m2.j("MicroMsg.cLog", "POST returned: " + x8.d(content), null);
                    } catch (Exception e16) {
                        inputStream = content;
                        e = e16;
                        m2.n("MicroMsg.ReportManagerKvCheck", e, "Failed to upload cLog.", new Object[0]);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return;
                    } catch (Throwable th6) {
                        inputStream = content;
                        th = th6;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused2) {
                    return;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e17) {
            e = e17;
        }
        if (content != null) {
            content.close();
        }
    }
}
