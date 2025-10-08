package q24;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class o {

    /* renamed from: h */
    public static final rj.j f332708h = new mn0.i(100);

    /* renamed from: a */
    public int f332709a;

    /* renamed from: b */
    public int f332710b;

    /* renamed from: c */
    public String f332711c;

    /* renamed from: d */
    public int f332712d;

    /* renamed from: e */
    public int f332713e;

    /* renamed from: f */
    public String f332714f;

    /* renamed from: g */
    public int f332715g;

    public static o a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        int iIndexOf = str.indexOf(60);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf);
        }
        int iHashCode = str.hashCode();
        rj.j jVar = f332708h;
        o oVar = (o) ((on0.f) jVar).get(Integer.valueOf(iHashCode));
        if (oVar != null) {
            return oVar;
        }
        Map mapC = da.c(str, "msg", null);
        if (mapC == null) {
            m2.e("MicroMsg.VoiceRemindAppMsgExInfo", "parse msg failed", null);
            return null;
        }
        try {
            o oVar2 = new o();
            oVar2.f332715g = x8.O((String) mapC.get(".msg.appmsg.appattach.totallen"), 0);
            oVar2.f332714f = (String) mapC.get(".msg.appmsg.appattach.attachid");
            oVar2.f332709a = x8.O((String) mapC.get(".msg.appmsg.voicecmd.reminder.$remindtime"), 0);
            oVar2.f332710b = x8.O((String) mapC.get(".msg.appmsg.voicecmd.reminder.$remindid"), 0);
            oVar2.f332711c = (String) mapC.get(".msg.appmsg.voicecmd.reminder.$remindattachid");
            oVar2.f332712d = x8.O((String) mapC.get(".msg.appmsg.voicecmd.reminder.$remindattachtotallen"), 0);
            x8.O((String) mapC.get(".msg.appmsg.voicecmd.reminder.$remindformat"), 0);
            x8.O((String) mapC.get(".msg.appmsg.voicecmd.reminder.$originformat"), 0);
            oVar2.f332713e = x8.O((String) mapC.get(".msg.appmsg.voicecmd.reminder.$msgsvrid"), 0);
            ((on0.f) jVar).j(Integer.valueOf(iHashCode), oVar2);
            return oVar2;
        } catch (Exception e16) {
            m2.e("MicroMsg.VoiceRemindAppMsgExInfo", "parse amessage xml failed", null);
            m2.n("MicroMsg.VoiceRemindAppMsgExInfo", e16, "", new Object[0]);
            return null;
        }
    }
}
