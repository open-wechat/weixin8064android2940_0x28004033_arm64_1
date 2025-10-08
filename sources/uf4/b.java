package uf4;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import nt0.w1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public abstract class b {

    /* renamed from: a */
    public static final String f372634a = com.tencent.mm.wallet_core.f.a();

    /* renamed from: b */
    public static Map f372635b = null;

    public static String a(String str) throws NoSuchAlgorithmException {
        if (x8.K0(str)) {
            m2.s("MicroMsg.WalletBankLogoStorage", "getStoragePath: but url is null", null);
            return null;
        }
        return String.format("%s/%s", f372634a, rj.k.g(str.getBytes()));
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static rf4.k b(android.content.Context r13, java.lang.String r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uf4.b.b(android.content.Context, java.lang.String):rf4.k");
    }

    public static rf4.k c(Context context, String str, boolean z16) throws Throwable {
        if (!z16) {
            return b(context, str);
        }
        if (!"CITIC_CREDIT".equals(str)) {
            return null;
        }
        rf4.k kVar = new rf4.k();
        kVar.f345053e = R.drawable.chn;
        kVar.f345054f = R.drawable.chp;
        rf4.k kVarB = b(context, str);
        if (kVarB == null) {
            return kVar;
        }
        kVar.f345049a = kVarB.f345049a;
        return kVar;
    }

    public static void d() {
        f372635b = new HashMap();
        for (Map.Entry<String, ?> entry : a3.f181960a.getSharedPreferences("bank_logo", 0).getAll().entrySet()) {
            f372635b.put(entry.getKey(), (String) entry.getValue());
        }
    }

    public static boolean e(String str) throws JSONException {
        try {
            if (f372635b == null) {
                f372635b = new HashMap();
            }
            SharedPreferences.Editor editorEdit = a3.f181960a.getSharedPreferences("bank_logo", 0).edit();
            JSONArray jSONArray = new JSONObject(str).getJSONArray("bank_urls_list");
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                String strOptString = w1.J() ? jSONObject.optString("bank_desc") : jSONObject.optString("bank_type");
                String string = jSONObject.toString();
                if (x8.K0(strOptString) || x8.K0(string)) {
                    break;
                }
                editorEdit.putString(strOptString, string);
                f372635b.put(strOptString, string);
            }
            editorEdit.commit();
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.WalletBankLogoStorage", "parse band logo error. %s", e16.getMessage());
            m2.n("MicroMsg.WalletBankLogoStorage", e16, "", new Object[0]);
            return false;
        }
    }
}
