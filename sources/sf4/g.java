package sf4;

import com.tencent.mm.plugin.wallet_core.model.mall.MallNews;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import rg0.j1;

/* loaded from: classes9.dex */
public class g {

    /* renamed from: b */
    public static g f355722b;

    /* renamed from: a */
    public final Map f355723a;

    public g() {
        Map mapC;
        HashMap map = new HashMap();
        this.f355723a = map;
        map.clear();
        j1.i();
        Iterator it = x8.P1(((String) j1.u().d().l(270341, "")).split(";")).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            MallNews mallNews = null;
            if (!x8.K0(str) && (mapC = da.c(str, "sysmsg", null)) != null) {
                try {
                    String str2 = (String) mapC.get(".sysmsg.mallactivitynew.functionid");
                    MallNews mallNews2 = new MallNews(str2);
                    mallNews2.f169804g = (String) mapC.get(".sysmsg.mallactivitynew.activityid");
                    mallNews2.f169815u = (String) mapC.get(".sysmsg.mallactivitynew.type");
                    mallNews2.f169816v = x8.O((String) mapC.get(".sysmsg.mallactivitynew.showtype"), 0);
                    if (mapC.containsKey(".sysmsg.mallactivitynew.showflag")) {
                        mallNews2.f169801d = (String) mapC.get(".sysmsg.mallactivitynew.showflag");
                    } else {
                        mallNews2.f169801d = "0";
                    }
                    if (mapC.containsKey(".sysmsg.mallactivitynew.newsTipFlag")) {
                        mallNews2.f169802e = (String) mapC.get(".sysmsg.mallactivitynew.newsTipFlag");
                    } else {
                        mallNews2.f169802e = "0";
                    }
                    mallNews2.f169812r = str;
                    if (!x8.K0(str2)) {
                        mallNews = mallNews2;
                    }
                } catch (Exception unused) {
                    m2.e("MicroMsg.MallNewsManagerNewVersion", "cmdid error", null);
                }
            }
            if (mallNews != null) {
                map.put(mallNews.f169803f, mallNews);
            }
        }
    }

    public static g b() {
        if (f355722b == null) {
            f355722b = new g();
        }
        return f355722b;
    }

    public void a(MallNews mallNews) {
        if (mallNews == null) {
            m2.s("MicroMsg.MallNewsManagerNewVersion", "null obj", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("<sysmsg><mallactivitynew><functionid>");
        String str = mallNews.f169803f;
        sb6.append(str);
        sb6.append("</functionid><activityid>");
        sb6.append(mallNews.f169804g);
        sb6.append("</activityid><type>");
        sb6.append(mallNews.f169815u);
        sb6.append("</type><showflag>");
        sb6.append(mallNews.f169801d);
        sb6.append("</showflag><newsTipFlag>");
        sb6.append(mallNews.f169802e);
        sb6.append("</newsTipFlag></mallactivitynew></sysmsg>;");
        mallNews.f169812r = sb6.toString();
        ((HashMap) this.f355723a).put(str, mallNews);
        e();
    }

    public MallNews c(String str) {
        return (MallNews) ((HashMap) this.f355723a).get(str);
    }

    public MallNews d(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Map map = this.f355723a;
        if (!((HashMap) map).containsKey(str)) {
            return null;
        }
        MallNews mallNews = (MallNews) ((HashMap) map).get(str);
        if ("0".equals(mallNews.f169801d)) {
            mallNews.f169801d = "1";
            e();
        }
        return mallNews;
    }

    public boolean e() {
        Map map = this.f355723a;
        ((HashMap) map).size();
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : ((HashMap) map).keySet()) {
            if (!x8.K0(str)) {
                MallNews mallNews = (MallNews) ((HashMap) map).get(str);
                stringBuffer.append(mallNews.f169812r.replace("</mallactivitynew></sysmsg>;", "").replaceAll("<activityid>([^<]*)</activityid>", "").replaceAll("<type>([^<]*)</type>", "").replaceAll("<showflag>([^<]*)</showflag>", "").replaceAll("<newsTipFlag>([^<]*)</newsTipFlag>", "") + "<activityid>" + mallNews.f169804g + "</activityid><type>" + mallNews.f169815u + "</type><showflag>" + mallNews.f169801d + "</showflag><newsTipFlag>" + mallNews.f169802e + "</newsTipFlag></mallactivitynew></sysmsg>;");
            }
        }
        j1.i();
        j1.u().d().w(270341, stringBuffer.toString());
        return true;
    }
}
