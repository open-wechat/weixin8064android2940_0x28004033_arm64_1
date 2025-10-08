package vj0;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public class h {

    /* renamed from: b */
    public static final h f383360b = new h(null);

    /* renamed from: a */
    public final SharedPreferences f383361a;

    public h(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            this.f383361a = a3.f181960a.getSharedPreferences(a3.e(), 0);
        } else {
            this.f383361a = sharedPreferences;
        }
    }

    public String a(String str, String str2) {
        if (r4.H("MMKV_Name_LastLoginInfo").contains(str)) {
            return r4.H("MMKV_Name_LastLoginInfo").getString(str, str2);
        }
        String string = this.f383361a.getString(str, str2);
        r4.H("MMKV_Name_LastLoginInfo").putString(str, string);
        return string;
    }
}
