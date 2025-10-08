package bj;

import android.database.Cursor;
import com.tencent.mm.plugin.appbrand.appcache.g0;
import com.tencent.mm.plugin.appbrand.appcache.m5;
import com.tencent.mm.plugin.appbrand.appcache.m9;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Locale;

/* loaded from: classes4.dex */
public final class k {

    /* renamed from: a */
    public static final k f16403a = new k();

    /* renamed from: b */
    public static final oh5.g f16404b = oh5.h.a(j.f16402d);

    public final r4 a() {
        return (r4) ((oh5.n) f16404b).getValue();
    }

    public final w8 b() {
        String string;
        String str;
        w8 w8Var = null;
        m2.j("MagicPlayablePkgRecordMgr", "getPkgRecord", null);
        String str2 = "";
        String strT = a().t("AppID", "");
        String strT2 = a().t("ModuleName", "");
        int iN = a().n("VersionType", 0);
        m2.j("MagicPlayablePkgRecordMgr", "getWxaPkg appId:" + strT + " moduleName:" + strT2 + " versionType:" + iN, null);
        String strA = m5.a(strT2);
        m9 m9Var = m9.f71279a;
        if (x8.K0(null)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(strT);
            if (!x8.K0(strA)) {
                str2 = "$" + strA;
            }
            sb6.append(str2);
            string = sb6.toString();
        } else {
            string = null;
        }
        String[] strArr = new String[0];
        if (!x8.K0(string)) {
            if (g0.b(iN)) {
                str = "version desc";
            } else {
                if (!g0.a(iN)) {
                    throw new RuntimeException("Illegal pkgType " + iN);
                }
                str = "createTime desc";
            }
            Cursor cursorQuery = a3.f181960a.getContentResolver().query(m9.f71280b, x8.N0(strArr) ? null : strArr, String.format(Locale.US, "%s=? and %s=?", "appId", "debugType"), new String[]{string, String.valueOf(iN)}, str);
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst()) {
                    w8Var = new w8();
                    w8Var.convertFrom(cursorQuery);
                    w8Var.field_appId = string;
                    w8Var.field_debugType = iN;
                }
                cursorQuery.close();
            }
        }
        return w8Var;
    }
}
