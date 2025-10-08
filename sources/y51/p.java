package y51;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f430049a = Pattern.compile("^\\d{6,20}_[a-zA-Z0-9]+@pay$");

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b16 : bArr) {
            stringBuffer.append(Integer.toString((b16 & 255) + 256, 16).substring(1));
        }
        return stringBuffer.toString();
    }

    public static List b() {
        r4 r4VarH;
        String[] strArrB;
        ArrayList arrayList = new ArrayList();
        try {
            r4VarH = r4.H("LITEAPP_MMKV_DB_NAME");
            strArrB = r4VarH.b();
        } catch (Exception e16) {
            m2.n("HCEService.Utils", e16, "getLiteAppAidList error", new Object[0]);
        }
        if (strArrB == null) {
            m2.e("HCEService.Utils", "getLiteAppAidList mmkv allKeys is null", null);
            return arrayList;
        }
        for (String str : strArrB) {
            if (f430049a.matcher(str).matches()) {
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(r4VarH.getString(str, "{}")).optJSONArray("aidList");
                    ArrayList arrayList2 = new ArrayList();
                    if (jSONArrayOptJSONArray != null) {
                        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                            arrayList2.add(jSONArrayOptJSONArray.optString(i16));
                        }
                    }
                    arrayList.addAll(arrayList2);
                    arrayList.toString();
                } catch (JSONException e17) {
                    m2.e("HCEService.Utils", "parse register option error", e17);
                }
            }
        }
        m2.j("HCEService.Utils", "loadNFCLiteAppInfo liteAppAidList=%s", arrayList.toString());
        return arrayList;
    }
}
