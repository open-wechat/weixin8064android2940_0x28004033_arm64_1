package qz0;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.google.android.gms.common.Scopes;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactUI;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f341098a;

    /* renamed from: b, reason: collision with root package name */
    public String f341099b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f341100c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindGoogleContactUI f341101d;

    public p(BindGoogleContactUI bindGoogleContactUI, String str) {
        this.f341101d = bindGoogleContactUI;
        this.f341098a = str;
    }

    public final String a(String str) {
        return new JSONObject(str).optString(Scopes.EMAIL);
    }

    public final String b(String str) throws IOException {
        String string;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://www.googleapis.com/oauth2/v1/userinfo?access_token=" + str).openConnection();
        httpURLConnection.setRequestProperty("Charset", rv.f32703b);
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setConnectTimeout(20000);
        httpURLConnection.setReadTimeout(20000);
        int responseCode = httpURLConnection.getResponseCode();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.BindGoogleContactUI", "responseCode:" + responseCode, null);
        if (200 == responseCode) {
            StringBuffer stringBuffer = new StringBuffer();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), rv.f32703b));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                stringBuffer.append(line);
            }
            bufferedReader.close();
            string = stringBuffer.toString();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.BindGoogleContactUI", "get EmailAccount respone:%s", string);
        } else {
            string = "";
        }
        try {
            httpURLConnection.getInputStream().close();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.BindGoogleContactUI", e16.getMessage(), null);
        }
        httpURLConnection.disconnect();
        return string;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.BindGoogleContactUI", "doInBackground", null);
        try {
            String strA = a(b(this.f341098a));
            this.f341099b = strA;
            if (!TextUtils.isEmpty(strA)) {
                this.f341100c = true;
            }
        } catch (UnsupportedEncodingException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.BindGoogleContactUI", "UnsupportedEncodingException:%s", e16.getMessage());
        } catch (MalformedURLException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.BindGoogleContactUI", "MalformedURLException:%s", e17.getMessage());
        } catch (ProtocolException e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.BindGoogleContactUI", "ProtocolException:%s", e18.getMessage());
        } catch (IOException e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.BindGoogleContactUI", "IOException:%s", e19.getMessage());
        } catch (JSONException e26) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GoogleContact.BindGoogleContactUI", e26, "", new Object[0]);
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        super.onPostExecute((Void) obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.BindGoogleContactUI", "onPostExecute", null);
        boolean z16 = this.f341100c;
        String str = this.f341099b;
        BindGoogleContactUI bindGoogleContactUI = this.f341101d;
        if (z16) {
            bindGoogleContactUI.getClass();
            if (!TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(bindGoogleContactUI.f68706h) || TextUtils.isEmpty(str) || bindGoogleContactUI.f68706h.equalsIgnoreCase(str)) {
                    bindGoogleContactUI.f68706h = str;
                    bindGoogleContactUI.K6(0);
                    return;
                } else {
                    bindGoogleContactUI.L6();
                    tw4.e1.t(bindGoogleContactUI, bindGoogleContactUI.getString(R.string.fqv), "", new k(bindGoogleContactUI, str), new l(bindGoogleContactUI));
                    return;
                }
            }
        }
        bindGoogleContactUI.L6();
        bindGoogleContactUI.N6();
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.BindGoogleContactUI", "onPreExecute", null);
        this.f341100c = false;
    }
}
