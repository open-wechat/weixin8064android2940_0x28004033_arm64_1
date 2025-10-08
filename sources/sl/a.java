package sl;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.Locale;

/* loaded from: classes6.dex */
public abstract class a {
    public static String a(String str) {
        Locale locale = k2.f182306a;
        boolean z16 = false;
        if (!x8.K0(str) && (str.equalsIgnoreCase("zh_TW") || str.equalsIgnoreCase("zh_HK") || str.equalsIgnoreCase("zh_CN") || str.equalsIgnoreCase("en") || str.equalsIgnoreCase("th") || str.equals(d4.COL_ID) || str.equals("in") || str.equals("vi") || str.equalsIgnoreCase("pt") || str.equalsIgnoreCase("es") || str.equalsIgnoreCase("ru") || str.equalsIgnoreCase("ar") || str.equalsIgnoreCase("ja") || str.equalsIgnoreCase("it") || str.equalsIgnoreCase("ko") || str.equalsIgnoreCase("ms") || str.equalsIgnoreCase("tr") || str.equalsIgnoreCase("de") || str.equalsIgnoreCase("fr"))) {
            z16 = true;
        }
        if (!z16) {
            return "words-en.json";
        }
        if (str.equals("in")) {
            str = d4.COL_ID;
        }
        return "words-" + str + ".json";
    }

    public static String b() {
        String str;
        String str2 = d9.f182035a;
        if (c()) {
            str = "brand/2/" + a(str2);
        } else {
            str = "brand/1/" + a(str2);
        }
        m2.j("MicroMsg.XAgreementResManager", "getDefWordsTablePath:  targetLang:%s, isWeChatUser:%s, wordPath:%s ", str2, String.valueOf(c()), str);
        return str;
    }

    public static boolean c() {
        int iN;
        if ((r4.H(a3.e()).n("repairer_separation_use_default_agreement", 1) != 1) && (iN = r4.H(a3.e()).n("repairer_separation_agreement", -1)) != -1) {
            if (iN == 0) {
                return false;
            }
            if (iN == 1) {
                return true;
            }
        }
        return TextUtils.isEmpty(r4.H("mmkv_crossprocess_infos").t("mmkv_key_user_reg_ic", null)) ? !d9.f182035a.equals("zh_CN") : !"CN".equalsIgnoreCase(r0);
    }
}
