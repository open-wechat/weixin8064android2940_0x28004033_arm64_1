package vn0;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f384981a;

    /* renamed from: b, reason: collision with root package name */
    public String f384982b;

    /* renamed from: c, reason: collision with root package name */
    public String f384983c;

    /* renamed from: d, reason: collision with root package name */
    public String f384984d;

    /* renamed from: e, reason: collision with root package name */
    public String f384985e;

    /* renamed from: f, reason: collision with root package name */
    public int f384986f;

    /* renamed from: g, reason: collision with root package name */
    public int f384987g;

    /* renamed from: h, reason: collision with root package name */
    public String f384988h;

    /* renamed from: i, reason: collision with root package name */
    public String f384989i;

    public static a a(String str) {
        Map mapC = da.c(str, "sysmsg", null);
        a aVar = new a();
        if (mapC == null) {
            m2.j("AppBrandNotifyMsgContent", "values map is null.", null);
            return aVar;
        }
        aVar.f384981a = (String) mapC.get(".sysmsg.weapp_pushmsg.title");
        aVar.f384982b = (String) mapC.get(".sysmsg.weapp_pushmsg.wxa_nickname");
        x8.O((String) mapC.get(".sysmsg.weapp_pushmsg.op"), 0);
        aVar.f384983c = (String) mapC.get(".sysmsg.weapp_pushmsg.busi_msgid");
        aVar.f384984d = (String) mapC.get(".sysmsg.weapp_pushmsg.weappinfo.username");
        aVar.f384985e = (String) mapC.get(".sysmsg.weapp_pushmsg.weappinfo.appid");
        aVar.f384986f = x8.O((String) mapC.get(".sysmsg.weapp_pushmsg.weappinfo.type"), 0);
        aVar.f384987g = x8.O((String) mapC.get(".sysmsg.weapp_pushmsg.weappinfo.version"), 0);
        aVar.f384988h = (String) mapC.get(".sysmsg.weapp_pushmsg.weappinfo.weappiconurl");
        aVar.f384989i = (String) mapC.get(".sysmsg.weapp_pushmsg.weappinfo.pagepath");
        return aVar;
    }
}
