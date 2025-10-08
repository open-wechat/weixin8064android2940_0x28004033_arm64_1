package com.tencent.mm.plugin.wallet.pwd.ui;

import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class s2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t2 f169055d;

    public s2(t2 t2Var) {
        this.f169055d = t2Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, IOException {
        byte[] bArrDecode;
        byte[] bArrA;
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + Environment.DIRECTORY_DOWNLOADS + "/.tmfs/sk_k_g.dat");
        String str = "";
        String str2 = (!file.exists() || (bArrA = xe4.y.a(file.getAbsolutePath())) == null || bArrA.length <= 0) ? "" : new String(bArrA);
        boolean z16 = false;
        if (!TextUtils.isEmpty(str2)) {
            String string = null;
            try {
                String strB = xe4.y.b();
                if (TextUtils.isEmpty(strB)) {
                    strB = xe4.y.c();
                }
                if (TextUtils.isEmpty(strB)) {
                    str = strB;
                } else {
                    try {
                        bArrDecode = Base64.decode(strB.getBytes(), 0);
                    } catch (Exception unused) {
                        bArrDecode = null;
                    }
                    str = new String(xe4.x.a(bArrDecode, null), "gbk");
                }
            } catch (Throwable unused2) {
            }
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("guid", str);
                    jSONObject2.put("secretId", str2);
                    jSONObject.put("req", jSONObject2);
                } catch (JSONException unused3) {
                }
                String string2 = jSONObject.toString();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SgLiveChecker", "url: https://jprx.m.qq.com/data/2241/forward request: " + string2, null);
                try {
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL("https://jprx.m.qq.com/data/2241/forward").openConnection();
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setUseCaches(false);
                    httpsURLConnection.setRequestProperty("User-Agent", "QQPimSecure");
                    httpsURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpsURLConnection.setRequestMethod("POST");
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(httpsURLConnection.getOutputStream(), rv.f32703b));
                    bufferedWriter.write(string2);
                    bufferedWriter.close();
                    int responseCode = httpsURLConnection.getResponseCode();
                    com.tencent.mm.sdk.platformtools.m2.j("http_test", "responseCode: " + responseCode, null);
                    StringBuilder sb6 = new StringBuilder();
                    if (responseCode == 200) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb6.append(line);
                            sb6.append("\n");
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SgLiveChecker", "result: " + sb6.toString(), null);
                    string = sb6.toString();
                } catch (MalformedURLException | ProtocolException | IOException unused4) {
                }
                try {
                    JSONObject jSONObject3 = new JSONObject(string);
                    if (jSONObject3.getInt("ret") == 0) {
                        if (jSONObject3.getJSONObject("data").getJSONObject("resp").getInt("status") == 1) {
                            z16 = true;
                        }
                    }
                } catch (Exception unused5) {
                }
            }
        }
        this.f169055d.f169066i.runOnUiThread(new r2(this, z16));
    }
}
