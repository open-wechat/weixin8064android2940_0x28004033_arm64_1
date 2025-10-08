package qz0;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.account.bind.ui.GoogleFriendUI;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class w3 extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f341158a;

    /* renamed from: b, reason: collision with root package name */
    public String f341159b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f341160c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GoogleFriendUI f341161d;

    public w3(GoogleFriendUI googleFriendUI, String str) {
        this.f341161d = googleFriendUI;
        this.f341158a = str;
    }

    public final String a(String str) {
        return new JSONObject(str).optString("access_token");
    }

    public final String b() throws IOException {
        String string;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/token").openConnection();
        httpURLConnection.setRequestProperty("Charset", rv.f32703b);
        httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setConnectTimeout(20000);
        httpURLConnection.setReadTimeout(20000);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("refresh_token", this.f341158a));
        arrayList.add(new BasicNameValuePair("client_id", "369820936870.apps.googleusercontent.com"));
        arrayList.add(new BasicNameValuePair("client_secret", "wcFhvo-s7wNcmQ9Zjr00H06u"));
        arrayList.add(new BasicNameValuePair("grant_type", "refresh_token"));
        String strA = rz0.q0.a(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "QueryString:%s" + strA, null);
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(httpURLConnection.getOutputStream(), rv.f32703b));
        bufferedWriter.write(strA);
        bufferedWriter.flush();
        bufferedWriter.close();
        int responseCode = httpURLConnection.getResponseCode();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.GoogleFriendUI", "responseCode:" + responseCode, null);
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "exchange token respone:%s" + string, null);
        } else {
            string = "";
        }
        try {
            httpURLConnection.getInputStream().close();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.GoogleFriendUI", e16.getMessage(), null);
        }
        httpURLConnection.disconnect();
        return string;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "doInBackground", null);
        try {
            String strB = b();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "refresh response:%s", strB);
            this.f341159b = a(strB);
            this.f341160c = true;
        } catch (MalformedURLException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.GoogleFriendUI", "MalformedURLException:%s", e16.getMessage());
        } catch (ProtocolException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.GoogleFriendUI", "ProtocolException:%s", e17.getMessage());
        } catch (IOException e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.GoogleFriendUI", "IOException:%s", e18.getMessage());
        } catch (JSONException e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.GoogleFriendUI", "JSONException:%s", e19.getMessage());
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        super.onPostExecute((Void) obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "onPostExecute", null);
        boolean z16 = this.f341160c;
        String str = this.f341159b;
        int i16 = GoogleFriendUI.f68835v;
        GoogleFriendUI googleFriendUI = this.f341161d;
        if (z16) {
            googleFriendUI.getClass();
            if (!TextUtils.isEmpty(str)) {
                googleFriendUI.f68842n = str;
                rg0.j1.u().d().w(208902, str);
                googleFriendUI.f68844p = false;
                googleFriendUI.O6();
                new v3(googleFriendUI, googleFriendUI, googleFriendUI.f68842n, null).execute(new Void[0]);
                return;
            }
        }
        googleFriendUI.M6();
        googleFriendUI.N6(false);
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleFriendUI", "onPreExecute", null);
        this.f341160c = false;
    }
}
