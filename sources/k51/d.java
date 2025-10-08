package k51;

import com.tencent.mapsdk.internal.ep;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static int f286312a = -1;

    /* renamed from: b, reason: collision with root package name */
    public static int f286313b;

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f286314c = {R.string.a2b, R.string.a2b, R.string.a2_, R.string.a2a, R.string.a2b};

    public static int a(String str, String str2, int i16) {
        int i17;
        JSONObject jSONObject;
        if (i6.a(str2).f73923s) {
            m2.j(str, "can send open for xwechat", null);
            return 0;
        }
        f286312a = i6.a(str2).f73920p;
        f286313b = i6.a(str2).f73921q;
        boolean z16 = i6.a(str2).f73922r;
        if (!z16 || (i17 = f286312a) == -1 || f286313b == 0) {
            m2.j(str, "invalid login,isWXOnline: %b , iconType : %d ,clientVersion: %d", Boolean.valueOf(z16), Integer.valueOf(f286312a), Integer.valueOf(f286313b));
            return 2;
        }
        if (i17 != 1 && i17 != 2) {
            m2.j(str, "invalid login,iconType:" + f286312a, null);
            return 2;
        }
        if (x8.K0("{ \"windows_appbrand\":1,\"windows_appbrand_version\":1661009920,\"windows_appbrand_game\":1,\"windows_appbrand_game_version\":1661009920,\"mac_appbrand\":1,\"mac_appbrand_version\":318898186,\"mac_appbrand_game\":0,\"mac_appbrand_game_version\":0}")) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject("{ \"windows_appbrand\":1,\"windows_appbrand_version\":1661009920,\"windows_appbrand_game\":1,\"windows_appbrand_game_version\":1661009920,\"mac_appbrand\":1,\"mac_appbrand_version\":318898186,\"mac_appbrand_game\":0,\"mac_appbrand_game_version\":0}");
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandHandoffUtil", e16.getMessage(), null);
            }
        }
        String strConcat = f286312a == 2 ? "mac_appbrand" : "windows_appbrand";
        boolean z17 = i16 == 4;
        if (z17) {
            strConcat = strConcat.concat("_game");
        }
        String str3 = strConcat + ep.f30813t;
        if (jSONObject == null || !jSONObject.has(strConcat) || !jSONObject.has(str3)) {
            m2.j(str, "xclient data format wrong ,jsonObject:" + jSONObject, null);
            return 4;
        }
        int iOptInt = jSONObject.optInt(strConcat, 0);
        int iOptInt2 = jSONObject.optInt(str3, 0);
        if (1 != iOptInt || iOptInt2 == 0) {
            m2.j(str, "pc not supported ,iconType: %d ,isGame :%b", Integer.valueOf(f286312a), Boolean.valueOf(z17));
            return 4;
        }
        int i18 = f286313b;
        if (i18 >= iOptInt2) {
            return 0;
        }
        m2.j(str, "version is old,clientVersion: %d ,isGame :%b", Integer.valueOf(i18), Boolean.valueOf(z17));
        return 3;
    }
}
