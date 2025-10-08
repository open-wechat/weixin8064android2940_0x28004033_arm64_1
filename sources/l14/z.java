package l14;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class z extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public String f295140b;

    /* renamed from: c, reason: collision with root package name */
    public String f295141c;

    /* renamed from: d, reason: collision with root package name */
    public String f295142d;

    /* renamed from: e, reason: collision with root package name */
    public String f295143e;

    /* renamed from: f, reason: collision with root package name */
    public String f295144f;

    /* renamed from: g, reason: collision with root package name */
    public String f295145g;

    /* renamed from: h, reason: collision with root package name */
    public String f295146h;

    /* renamed from: i, reason: collision with root package name */
    public String f295147i;

    /* renamed from: j, reason: collision with root package name */
    public String f295148j;

    /* renamed from: k, reason: collision with root package name */
    public String f295149k;

    /* renamed from: l, reason: collision with root package name */
    public String f295150l;

    /* renamed from: m, reason: collision with root package name */
    public String f295151m;

    /* renamed from: n, reason: collision with root package name */
    public String f295152n;

    /* renamed from: o, reason: collision with root package name */
    public String f295153o;

    /* renamed from: p, reason: collision with root package name */
    public final Map f295154p = new HashMap();

    @Override // rn0.h
    public rn0.h a() {
        z zVar = new z();
        zVar.f295140b = this.f295140b;
        zVar.f295141c = this.f295141c;
        zVar.f295142d = this.f295142d;
        Map map = this.f295154p;
        zVar.f295143e = (String) ((HashMap) map).get("Werun_202401_Open");
        zVar.f295144f = (String) ((HashMap) map).get("Werun_202401_Icon");
        zVar.f295150l = (String) ((HashMap) map).get("Werun_202401_Liteapp_Appid");
        zVar.f295151m = (String) ((HashMap) map).get("Werun_202401_Liteapp_Page");
        zVar.f295152n = (String) ((HashMap) map).get("Werun_202401_Liteapp_Query");
        zVar.f295153o = (String) ((HashMap) map).get("Werun_202401_Liteapp_Min_Version");
        zVar.f295146h = (String) ((HashMap) map).get("Werun_202401_TitleColorInLightMode");
        zVar.f295147i = (String) ((HashMap) map).get("Werun_202401_TitleColorInDarkMode");
        zVar.f295145g = (String) ((HashMap) map).get("Werun_202401_MsgWording");
        zVar.f295148j = (String) ((HashMap) map).get("Werun_202401_BackgroundColorInLightMode");
        zVar.f295149k = (String) ((HashMap) map).get("Werun_202401_BackgroundColorInDarkMode");
        return zVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
    }

    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        this.f295140b = (String) map.get(".msg.appmsg.hardwareinfo.messagenodeinfo.rankinfo.sharetostatus.iconid");
        this.f295141c = (String) map.get(".msg.appmsg.hardwareinfo.messagenodeinfo.rankinfo.sharetostatus.text");
        this.f295142d = (String) map.get(".msg.appmsg.hardwareinfo.messagenodeinfo.rankinfo.sharetostatus.expiretime");
        int i16 = 0;
        while (true) {
            StringBuilder sb6 = new StringBuilder(".msg.appmsg.hardwareinfo.extinfolist.extinfo");
            sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
            sb6.append(".key");
            String str = (String) map.get(sb6.toString());
            StringBuilder sb7 = new StringBuilder(".msg.appmsg.hardwareinfo.extinfolist.extinfo");
            sb7.append(i16 != 0 ? Integer.valueOf(i16) : "");
            sb7.append(".value");
            String str2 = (String) map.get(sb7.toString());
            boolean zK0 = x8.K0(str);
            Map map2 = this.f295154p;
            if (zK0) {
                m2.j("MicroMsg.SportsAppMsgContent", "should break now : %d", Integer.valueOf(i16));
                this.f295143e = (String) ((HashMap) map2).get("Werun_202401_Open");
                this.f295144f = (String) ((HashMap) map2).get("Werun_202401_Icon");
                this.f295150l = (String) ((HashMap) map2).get("Werun_202401_Liteapp_Appid");
                this.f295151m = (String) ((HashMap) map2).get("Werun_202401_Liteapp_Page");
                this.f295152n = (String) ((HashMap) map2).get("Werun_202401_Liteapp_Query");
                this.f295153o = (String) ((HashMap) map2).get("Werun_202401_Liteapp_Min_Version");
                this.f295146h = (String) ((HashMap) map2).get("Werun_202401_TitleColorInLightMode");
                this.f295147i = (String) ((HashMap) map2).get("Werun_202401_TitleColorInDarkMode");
                this.f295145g = (String) ((HashMap) map2).get("Werun_202401_MsgWording");
                this.f295148j = (String) ((HashMap) map2).get("Werun_202401_BackgroundColorInLightMode");
                this.f295149k = (String) ((HashMap) map2).get("Werun_202401_BackgroundColorInDarkMode");
                m2.j("MicroMsg.SportsAppMsgContent", "parseContent: olympic data: %s , %s ,%s , %s ,%s %s", this.f295143e, this.f295144f, this.f295150l, this.f295151m, this.f295152n, this.f295153o);
                return;
            }
            m2.j("MicroMsg.SportsAppMsgContent", "parseContent: key:%s , value :%s", str, str2);
            ((HashMap) map2).put(str, str2);
            i16++;
        }
    }
}
