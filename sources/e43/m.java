package e43;

import bv4.n0;
import com.tencent.mm.plugin.wallet_core.model.mall.MallNews;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import rg0.j1;

/* loaded from: classes9.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f218490d;

    public m(n nVar, String str) {
        this.f218490d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        sf4.f fVarB = sf4.f.b();
        fVarB.getClass();
        String str = this.f218490d;
        MallNews mallNewsE = sf4.f.e(str);
        if (mallNewsE != null) {
            boolean zEquals = "2".equals(mallNewsE.f169815u);
            Map map = fVarB.f355721a;
            String str2 = mallNewsE.f169803f;
            if (zEquals) {
                Objects.toString(mallNewsE);
                HashMap map2 = (HashMap) map;
                MallNews mallNews = (MallNews) map2.get(str2);
                if (mallNews == null || !mallNews.f169804g.equals(mallNewsE.f169804g) || !mallNews.f169805h.equals(mallNewsE.f169805h)) {
                    m2.j("MicroMsg.MallNewsManager", "onRecieveMsg cancel not found!", null);
                    return;
                }
                m2.j("MicroMsg.MallNewsManager", "onRecieveMsg remove : " + str2, null);
                map2.remove(str2);
                return;
            }
            ((HashMap) map).put(str2, mallNewsE);
            m2.j("MicroMsg.MallNewsManager", "onRecieveMsg : " + str, null);
            fVarB.g();
            j1.i();
            String str3 = (String) j1.u().d().m(y2.USERINFO_MALL_NEWS_MARKED_STRING_SYNC, "");
            ArrayList arrayListP1 = x8.P1(str3.split(","));
            m2.j("MicroMsg.MallNewsManager", "tryCheckOutOfDateRedDot markedString %s", str3);
            if (!x8.K0(mallNewsE.f169804g) && arrayListP1.contains(mallNewsE.f169804g)) {
                m2.j("MicroMsg.MallNewsManager", "set OutOfDateRedDot", null);
                return;
            }
            int i16 = mallNewsE.f169816v;
            if (i16 == 0) {
                int i17 = mallNewsE.f169817w;
                if (i17 == 0 || i17 == 1) {
                    m2.j("MicroMsg.MallNewsManager", "showType New", null);
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().r(262156, true);
                    j1.i();
                    j1.u().d().x(y2.USERINFO_WALLET_ENTRY_REDDOT_PUSH_DATE_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
                } else {
                    m2.j("MicroMsg.MallNewsManager", "showType New with wallet region:%d", Integer.valueOf(i17));
                    j1.i();
                    j1.u().d().x(y2.USERINFO_WALLET_ENTRY_REDDOT_WALLET_REGION_INT_SYNC, Integer.valueOf(mallNewsE.f169817w));
                    j1.i();
                    j1.u().d().x(y2.USERINFO_WALLET_ENTRY_REDDOT_WALLET_REGION_TYPE_INT_SYNC, 1);
                }
            } else if (i16 == 1) {
                int i18 = mallNewsE.f169817w;
                if (i18 == 0 || i18 == 1) {
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().p(262156, true);
                    j1.i();
                    j1.u().d().x(y2.USERINFO_WALLET_ENTRY_REDDOT_PUSH_DATE_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
                } else {
                    m2.j("MicroMsg.MallNewsManager", "showType dot with wallet region:%d", Integer.valueOf(i18));
                    j1.i();
                    j1.u().d().x(y2.USERINFO_WALLET_ENTRY_REDDOT_WALLET_REGION_INT_SYNC, Integer.valueOf(mallNewsE.f169817w));
                    j1.i();
                    j1.u().d().x(y2.USERINFO_WALLET_ENTRY_REDDOT_WALLET_REGION_TYPE_INT_SYNC, 2);
                }
            }
            j1.i();
            j1.u().d().x(y2.USERINFO_LQT_WALLET_RED_DOT_WORDING_STRING, "");
            j1.i();
            j1.u().d().x(y2.USERINFO_LQT_WALLET_RED_DOT_INT, -1);
        }
    }
}
