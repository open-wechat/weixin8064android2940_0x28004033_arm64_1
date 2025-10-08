package e81;

import android.app.Activity;
import android.content.Context;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import ue.u;

/* loaded from: classes11.dex */
public class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 316;
    public static final String NAME = "connectWifi";

    public static Pair C(e eVar, Context context, com.tencent.mm.plugin.appbrand.jsapi.l lVar, Map map) {
        eVar.getClass();
        if (!l2.a()) {
            map.put("errCode", 12006);
            m2.e("MicroMsg.JsApiConnectWifi", "fixErrInfo, may be not open GPS", null);
            return new Pair("fail:may be not open GPS", f51.c.f225933w);
        }
        boolean zB = u.b((Activity) context, lVar, "android.permission.ACCESS_FINE_LOCATION");
        m2.j("MicroMsg.JsApiConnectWifi", "fixErrInfo, checkLocation:%b", Boolean.valueOf(zB));
        if (zB) {
            map.put("errCode", 12010);
            return null;
        }
        map.put("errCode", 12012);
        m2.e("MicroMsg.JsApiConnectWifi", "fixErrInfo, may be not obtain GPS Perrmission", null);
        return new Pair("fail:may be not obtain GPS Perrmission", f51.c.f225934x);
    }

    /* JADX WARN: Removed duplicated region for block: B:482:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x081a  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r32, org.json.JSONObject r33, int r34) throws org.json.JSONException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 2130
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e81.e.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }
}
