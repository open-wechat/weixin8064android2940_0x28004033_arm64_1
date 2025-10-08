package pz4;

import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dv0.o2;
import java.util.List;
import nt0.w1;
import xr.y1;
import yr.y3;

/* loaded from: classes3.dex */
public abstract class x0 {
    public static final boolean a(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return false;
        }
        kotlin.jvm.internal.o.d(str2);
        List listB0 = wk5.n0.b0(str2, new String[]{","}, false, 0, 6, null);
        int iA = vt0.d.a(str);
        return (iA == 3 || iA == 4) ? ph5.n0.M(listB0, str) : ph5.n0.M(listB0, str) && listB0.contains(w1.s());
    }

    public static final String b(i8 i8Var) {
        if (i8Var == null) {
            return "";
        }
        return ((y1) ((y3) bv4.n0.c(y3.class))).aa(i8Var.G);
    }

    public static final boolean c(rn0.q qVar) {
        WxaInfo wxaInfoE;
        return (qVar == null || (wxaInfoE = e(qVar)) == null || wxaInfoE.f67125i != 1) ? false : true;
    }

    public static final WxaInfo d(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        o2 o2Var = WxaInfo.f67119n;
        WxaInfo wxaInfoB = o2Var.b(msgInfo.j());
        if (wxaInfoB != null) {
            return wxaInfoB;
        }
        String str = msgInfo.G;
        if (str != null) {
            if (str.length() > 0) {
                un4.b bVar = new un4.b();
                bVar.fromXml(str);
                return o2Var.a(bVar.y());
            }
        }
        return null;
    }

    public static final WxaInfo e(rn0.q qVar) {
        if (qVar == null) {
            return null;
        }
        rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
        un4.v vVar = aVar != null ? aVar.N : null;
        if (vVar == null) {
            m2.j("MicroMsg.WxaInfo", "from, msgSrcWxaInfo is null", null);
            return null;
        }
        String appId = vVar.getAppId();
        if (appId == null) {
            m2.j("MicroMsg.WxaInfo", "from, appId is null", null);
            return null;
        }
        String nickname = vVar.getNickname();
        if (nickname == null) {
            m2.e("MicroMsg.WxaInfo", "from, nickname is null", null);
            return null;
        }
        String iconUrl = vVar.getIconUrl();
        if (iconUrl == null) {
            iconUrl = "";
        }
        return new WxaInfo(appId, nickname, iconUrl, vVar.k(), vVar.m(), vVar.o(), vVar.p());
    }
}
