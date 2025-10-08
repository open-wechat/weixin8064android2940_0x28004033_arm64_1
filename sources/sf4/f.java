package sf4;

import bv4.n0;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.plugin.wallet_core.model.mall.MallNews;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import rg0.j1;
import x20.i;

/* loaded from: classes9.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    public static f f355720b;

    /* renamed from: a, reason: collision with root package name */
    public final Map f355721a;

    public f() {
        HashMap map = new HashMap();
        this.f355721a = map;
        map.clear();
        j1.i();
        Iterator it = x8.P1(((String) j1.u().d().l(270339, "")).split(";")).iterator();
        while (it.hasNext()) {
            MallNews mallNewsE = e((String) it.next());
            if (mallNewsE != null) {
                map.put(mallNewsE.f169803f, mallNewsE);
            }
        }
    }

    public static void a() {
        ((w20.e) ((i) n0.c(i.class))).getClass();
        ke0.a.g().h(262156, 266248);
    }

    public static f b() {
        if (f355720b == null) {
            f355720b = new f();
        }
        return f355720b;
    }

    public static MallNews e(String str) {
        Map mapC;
        if (x8.K0(str) || (mapC = da.c(str, "sysmsg", null)) == null) {
            return null;
        }
        try {
            String str2 = (String) mapC.get(".sysmsg.mallactivity.functionid");
            MallNews mallNews = new MallNews(str2);
            mallNews.f169804g = (String) mapC.get(".sysmsg.mallactivity.activityid");
            mallNews.f169805h = (String) mapC.get(".sysmsg.mallactivity.ticket");
            mallNews.f169815u = (String) mapC.get(".sysmsg.mallactivity.type");
            mallNews.f169816v = x8.O((String) mapC.get(".sysmsg.mallactivity.showtype"), 0);
            mallNews.f169817w = x8.O((String) mapC.get(".sysmsg.mallactivity.walletregion"), 0);
            if (mapC.containsKey(".sysmsg.mallactivity.showflag")) {
                mallNews.f169801d = (String) mapC.get(".sysmsg.mallactivity.showflag");
            } else {
                mallNews.f169801d = "0";
            }
            if (mapC.containsKey(".sysmsg.mallactivity.newsTipFlag")) {
                mallNews.f169802e = (String) mapC.get(".sysmsg.mallactivity.newsTipFlag");
            } else {
                mallNews.f169802e = "0";
            }
            mallNews.f169812r = str;
            if (x8.K0(str2)) {
                return null;
            }
            return mallNews;
        } catch (Exception unused) {
            m2.e("MicroMsg.MallNewsManager", "cmdid error", null);
            return null;
        }
    }

    public String c(String str) {
        MallNews mallNews = (MallNews) ((HashMap) this.f355721a).get(str);
        if (mallNews == null || x8.K0(mallNews.f169805h)) {
            return null;
        }
        return mallNews.f169805h;
    }

    public void d(MallFunction mallFunction) {
        try {
            if (x8.K0(mallFunction.f169797o.f169804g)) {
                return;
            }
            j1.i();
            ArrayList arrayListP1 = x8.P1(((String) j1.u().d().m(y2.USERINFO_MALL_NEWS_MARKED_STRING_SYNC, "")).split(","));
            while (arrayListP1.size() > 20) {
                arrayListP1.remove(0);
            }
            if (arrayListP1.contains(mallFunction.f169797o.f169804g)) {
                return;
            }
            arrayListP1.add(mallFunction.f169797o.f169804g);
            String strC1 = x8.c1(arrayListP1, ",");
            m2.j("MicroMsg.MallNewsManager", "doSelectFunction %s, markedString %s", mallFunction.f169797o.f169804g, strC1);
            j1.i();
            j1.u().d().x(y2.USERINFO_MALL_NEWS_MARKED_STRING_SYNC, strC1);
        } catch (Exception e16) {
            m2.n("MicroMsg.MallNewsManager", e16, "error in markedFunction", new Object[0]);
        }
    }

    public MallNews f(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Map map = this.f355721a;
        if (!((HashMap) map).containsKey(str)) {
            return null;
        }
        MallNews mallNews = (MallNews) ((HashMap) map).get(str);
        if ("0".equals(mallNews.f169801d)) {
            mallNews.f169801d = "1";
            g();
        }
        return mallNews;
    }

    public boolean g() {
        Map map = this.f355721a;
        ((HashMap) map).size();
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : ((HashMap) map).keySet()) {
            if (!x8.K0(str)) {
                MallNews mallNews = (MallNews) ((HashMap) map).get(str);
                stringBuffer.append(mallNews.f169812r.replace("</mallactivity></sysmsg>", "").replaceAll("<showflag>([^<]*)</showflag>", "").replaceAll("<newsTipFlag>([^<]*)</newsTipFlag>", "") + "<showflag>" + mallNews.f169801d + "</showflag><newsTipFlag>" + mallNews.f169802e + "</newsTipFlag></mallactivity></sysmsg>;");
            }
        }
        j1.i();
        j1.u().d().w(270339, stringBuffer.toString());
        return true;
    }
}
