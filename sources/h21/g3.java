package h21;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;

/* loaded from: classes4.dex */
public final class g3 extends p3 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f258200f = {ht4.l0.getCreateSQLs(b5.f258121x1, "WxaAttrAvailableBackupTable")};

    /* renamed from: e, reason: collision with root package name */
    public final ht4.i0 f258201e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(ht4.i0 db6) {
        super(db6, "WxaAttrAvailableBackupTable", null);
        kotlin.jvm.internal.o.g(db6, "db");
        this.f258201e = db6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean X1(b5 b5Var) {
        String string;
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoF0;
        if (b5Var == null) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("WxaAttrAvailableBackupStorage.insertOrUpdate(");
        sb6.append(b5Var.field_username);
        sb6.append('|');
        sb6.append(b5Var.field_appId);
        sb6.append('|');
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoF02 = b5Var.F0();
        sb6.append(wxaAttributes$WxaVersionInfoF02 != null ? wxaAttributes$WxaVersionInfoF02.f73023d : -1);
        sb6.append(')');
        String string2 = sb6.toString();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Boolean boolValueOf = Boolean.valueOf(G1(b5Var.field_username, "appId") != null ? updateNotify(b5Var, false, gl.d4.COL_USERNAME) : insertNotify(b5Var, false));
        if (boolValueOf.booleanValue() && (wxaAttributes$WxaVersionInfoF0 = b5Var.F0()) != null) {
            c2(b5Var.field_appId, wxaAttributes$WxaVersionInfoF0.f73023d);
        }
        if (boolValueOf instanceof je.f) {
            string = ((je.f) boolValueOf).R();
        } else {
            string = boolValueOf.toString();
            if (string == null) {
                string = "";
            }
        }
        boolean zA = com.tencent.mm.plugin.appbrand.utils.s4.a();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (jElapsedRealtime2 <= 32 || !zA) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.Utils.Profile", "runProfiled:log:" + string2 + " cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.Utils.Profile", "block main thread and skip " + ((int) (jElapsedRealtime2 / 16)) + " frames! runProfiled:log:" + string2 + " cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
        }
        return boolValueOf.booleanValue();
    }

    public final boolean c2(String str, int i16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaAttrAvailableBackupStorage", "removeForAppIdAndVersionLessThan(appId:" + str + ", version:" + i16 + ')', null);
        try {
            b5 b5VarV1 = v1(str, "versionInfo");
            if (b5VarV1 != null && b5VarV1.F0().f73023d < i16) {
                delete(b5VarV1, false, new String[0]);
                return true;
            }
        } catch (Exception unused) {
            if (Integer.MAX_VALUE == i16) {
                b5 b5Var = new b5();
                b5Var.field_appId = str;
                return super.delete(b5Var, "appId");
            }
        }
        return false;
    }
}
