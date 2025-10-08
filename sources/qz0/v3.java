package qz0;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.account.bind.ui.GoogleFriendUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class v3 extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final Context f341151a;

    /* renamed from: b, reason: collision with root package name */
    public final String f341152b;

    /* renamed from: c, reason: collision with root package name */
    public u3 f341153c = u3.OTHER;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GoogleFriendUI f341154d;

    public v3(GoogleFriendUI googleFriendUI, Context context, String str, p3 p3Var) {
        this.f341154d = googleFriendUI;
        this.f341151a = context;
        this.f341152b = str;
    }

    public final String a(String str, String str2, int i16, int i17, String str3) throws IOException {
        URL url = new URL("https://www.google.com/m8/feeds/contacts/default/property-email?alt=" + str2 + "&max-results=" + i16 + "&start-index=" + i17 + "&access_token=" + str3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleAPIAsyncTask", "requestURL:%s", url.toString());
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setConnectTimeout(20000);
        int responseCode = httpURLConnection.getResponseCode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleAPIAsyncTask", "responseCode:%d", Integer.valueOf(responseCode));
        if (responseCode != 200) {
            if (responseCode == 401) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.GoogleAPIAsyncTask", "Server OAuth Error,Please Try Again.", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.GoogleAPIAsyncTask", "Unknow Error.", null);
            }
            try {
                httpURLConnection.getInputStream().close();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.GoogleAPIAsyncTask", e16.getMessage(), null);
            }
            httpURLConnection.disconnect();
            return null;
        }
        InputStream inputStream = httpURLConnection.getInputStream();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[20480];
        while (true) {
            int i18 = inputStream.read(bArr, 0, 20480);
            if (i18 == -1) {
                String str4 = new String(byteArrayOutputStream.toByteArray(), rv.f32703b);
                inputStream.close();
                return str4;
            }
            byteArrayOutputStream.write(bArr, 0, i18);
        }
    }

    public final void b(String str) throws JSONException {
        String string;
        int iLastIndexOf;
        JSONArray jSONArray = new JSONObject(str).getJSONObject("feed").getJSONArray("entry");
        if (jSONArray != null) {
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.getJSONObject(i16).optJSONObject(gl.d4.COL_ID);
                JSONObject jSONObjectOptJSONObject2 = jSONArray.getJSONObject(i16).optJSONObject(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                JSONArray jSONArrayOptJSONArray = jSONArray.getJSONObject(i16).optJSONArray("gd$email");
                JSONArray jSONArrayOptJSONArray2 = jSONArray.getJSONObject(i16).optJSONArray("link");
                String string2 = "";
                String strSubstring = (jSONObjectOptJSONObject == null || (iLastIndexOf = (string = jSONObjectOptJSONObject.getString("$t")).lastIndexOf("/")) <= 0) ? "" : string.substring(iLastIndexOf + 1);
                String string3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.getString("$t") : "";
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i17 = 0; i17 < jSONArrayOptJSONArray2.length(); i17++) {
                        String string4 = jSONArrayOptJSONArray2.getJSONObject(i17).getString("rel");
                        int iLastIndexOf2 = string4.lastIndexOf("#");
                        if (iLastIndexOf2 > 0) {
                            String strSubstring2 = string4.substring(iLastIndexOf2 + 1);
                            if (!TextUtils.isEmpty(strSubstring2) && "photo".equals(strSubstring2)) {
                                string2 = jSONArrayOptJSONArray2.getJSONObject(i17).getString("href");
                            }
                        }
                    }
                }
                if (jSONArrayOptJSONArray != null) {
                    for (int i18 = 0; i18 < jSONArrayOptJSONArray.length(); i18++) {
                        String string5 = jSONArrayOptJSONArray.getJSONObject(i18).getString("address");
                        if (!TextUtils.isEmpty(string5) && x8.Y0(string5)) {
                            GoogleFriendUI googleFriendUI = this.f341154d;
                            if (!string5.equals(googleFriendUI.f68841m)) {
                                rz0.r0 r0Var = new rz0.r0();
                                r0Var.field_googleid = strSubstring;
                                r0Var.field_googleitemid = strSubstring + string5;
                                r0Var.field_googlename = string3;
                                r0Var.field_googlephotourl = string2;
                                r0Var.field_googlegmail = string5;
                                if (!googleFriendUI.f68848t.containsKey(string5)) {
                                    googleFriendUI.f68847s.add(r0Var);
                                    googleFriendUI.f68848t.put(string5, r0Var);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final int c(String str) {
        return new JSONObject(str).getJSONObject("feed").getJSONObject("openSearch$totalResults").getInt("$t");
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleAPIAsyncTask", "doInBackground", null);
        int i16 = 0;
        int i17 = 1;
        while (true) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleAPIAsyncTask", "startInde:%d, totalCount:%d", Integer.valueOf(i17), Integer.valueOf(i16));
                String strA = a("https://www.google.com/m8/feeds/contacts/default/full", "json", 100, i17, this.f341152b);
                int iC = c(strA);
                if (iC > 0) {
                    b(strA);
                }
                if (iC - i17 > 100) {
                    i17 += 100;
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (!z16 || this.f341154d.f68844p) {
                    break;
                }
                i16 = iC;
            } catch (IOException e16) {
                this.f341153c = u3.ACCESS_DEDY;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.GoogleAPIAsyncTask", "IOException" + e16.getMessage(), null);
            } catch (JSONException e17) {
                this.f341153c = u3.OTHER;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GoogleContact.GoogleAPIAsyncTask", "JSONException" + e17.getMessage(), null);
            }
        }
        this.f341153c = u3.SUCCESS;
        return null;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        super.onPostExecute((Void) obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleAPIAsyncTask", "onPostExecute", null);
        u3 u3Var = this.f341153c;
        u3 u3Var2 = u3.SUCCESS;
        GoogleFriendUI googleFriendUI = this.f341154d;
        if (u3Var != u3Var2) {
            GoogleFriendUI.K6(googleFriendUI, u3Var, null);
            return;
        }
        ArrayList arrayList = googleFriendUI.f68847s;
        if (arrayList == null || arrayList.size() <= 0) {
            GoogleFriendUI.K6(googleFriendUI, u3.NO_CONTACT, null);
        } else {
            GoogleFriendUI.K6(googleFriendUI, u3Var2, googleFriendUI.f68847s);
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GoogleContact.GoogleAPIAsyncTask", "onPreExecute", null);
        GoogleFriendUI googleFriendUI = this.f341154d;
        googleFriendUI.f68847s.clear();
        googleFriendUI.f68848t.clear();
    }
}
