package u51;

import android.net.wifi.WifiManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class z extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 529;
    public static final String NAME = "operateLocalServicesScan";

    /* renamed from: g */
    public final Map f370056g = new ConcurrentHashMap();

    /* renamed from: h */
    public WifiManager.MulticastLock f370057h = null;

    /* JADX WARN: Removed duplicated region for block: B:109:0x011c A[Catch: all -> 0x0125, TryCatch #0 {, blocks: (B:95:0x00d5, B:96:0x00e1, B:98:0x00e7, B:100:0x00fb, B:101:0x0104, B:103:0x0108, B:105:0x010e, B:109:0x011c, B:110:0x0123, B:108:0x0113), top: B:117:0x00d5, inners: #2 }] */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r6, org.json.JSONObject r7, int r8) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u51.z.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }

    public final String C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        return lVar.getAppId() + "#" + str;
    }
}
