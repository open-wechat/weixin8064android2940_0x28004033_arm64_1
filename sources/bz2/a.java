package bz2;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: a */
    public String f18717a = "";

    /* renamed from: b */
    public String f18718b = "";

    /* renamed from: c */
    public String f18719c = "";

    /* renamed from: d */
    public String f18720d = "";

    /* renamed from: e */
    public int f18721e = 0;

    public static a a(String str) {
        a aVar = new a();
        int iIndexOf = str.indexOf("<ActivityInfo");
        if (iIndexOf == -1) {
            m2.e("MicroMsg.IPCallActivityMsgInfo", "msgContent not start with <ActivityInfo", null);
            return aVar;
        }
        Map mapC = da.c(str.substring(iIndexOf), "ActivityInfo", null);
        if (mapC == null) {
            m2.e("MicroMsg.IPCallActivityMsgInfo", "XmlParser values is null, xml %s", str);
            return null;
        }
        if (mapC.containsKey(".ActivityInfo.Title")) {
            aVar.f18717a = (String) mapC.get(".ActivityInfo.Title");
        }
        if (mapC.containsKey(".ActivityInfo.Desc")) {
            aVar.f18718b = (String) mapC.get(".ActivityInfo.Desc");
        }
        if (mapC.containsKey(".ActivityInfo.ImgUrl")) {
            aVar.f18719c = (String) mapC.get(".ActivityInfo.ImgUrl");
        }
        if (mapC.containsKey(".ActivityInfo.StartBtnText")) {
            aVar.f18720d = (String) mapC.get(".ActivityInfo.StartBtnText");
        }
        if (mapC.containsKey(".ActivityInfo.ActivityType")) {
            aVar.f18721e = x8.O((String) mapC.get(".ActivityInfo.ActivityType"), 0);
        }
        return aVar;
    }
}
