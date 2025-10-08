package pm4;

import android.content.ContentResolver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.l;
import wk5.n0;

/* loaded from: classes7.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f328938a = new k();

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f328939b;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("send_big_emoji");
        hashSet.add("send_img");
        hashSet.add("verify_identity");
        hashSet.add("verify_identity_token");
        hashSet.add("check_identity_token");
        hashSet.add("verify_file");
        f328939b = hashSet;
    }

    public final String a() {
        ContentResolver contentResolver = a3.f181960a.getContentResolver();
        ArrayList arrayList = new ArrayList();
        arrayList.add("default_input_method");
        arrayList.add(contentResolver);
        Object obj = new Object();
        Collections.reverse(arrayList);
        String str = (String) ie0.a.k(obj, arrayList.toArray(), "com/tencent/mm/plugin/wxime/WxImeHelper", "getCurIme", "()Ljava/lang/String;", "android/provider/Settings$Secure", "getString", "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        if (str == null) {
            return "";
        }
        m2.j("WxImeHelper", "getCurIme: ".concat(str), null);
        return (String) n0.b0(str, new String[]{"/"}, false, 0, 6, null).get(0);
    }

    public final String b(boolean z16) {
        String string = r4.H("mmkv_sns_wetype").getString("mmkv_sns_key_verify_token_wx_id", "");
        String strX = string != null ? string : "";
        if (z16 || x8.K0(strX)) {
            strX = x8.X(16);
            r4.H("mmkv_sns_wetype").putString("mmkv_sns_key_verify_token_wx_id", strX);
        }
        m2.j("WxImeHelper", "getTempWxId result:" + strX, null);
        o.d(strX);
        return strX;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0453  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(android.view.View r18, pm4.b r19, java.lang.String r20, android.os.Bundle r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pm4.k.c(android.view.View, pm4.b, java.lang.String, android.os.Bundle):boolean");
    }

    public final l d(String str) {
        String string = r4.H("mmkv_sns_wetype").getString("mmkv_sns_key_verify_token_success_str", "");
        m2.j("WxImeHelper", "verifyIdentityTokenValid curToken:" + string + ", identityToken:" + str, null);
        if (!x8.D0(string, str)) {
            Boolean bool = Boolean.FALSE;
            return new l(bool, bool);
        }
        long j16 = r4.H("mmkv_sns_wetype").getLong("mmkv_sns_key_verify_token_valid_time", 0L);
        long jB = kc.b();
        m2.j("WxImeHelper", "verifyIdentityTokenValid validTimestamp:" + j16 + ", current:" + jB, null);
        return new l(Boolean.TRUE, Boolean.valueOf(j16 > jB));
    }
}
