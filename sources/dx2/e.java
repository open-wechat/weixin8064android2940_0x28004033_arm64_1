package dx2;

import android.util.Pair;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.d3;
import qt1.r;
import r53.g3;

@cv4.b
/* loaded from: classes7.dex */
public class e extends w implements g3 {
    public boolean aa(String str) {
        return d3.A4(str);
    }

    public boolean da(String str) {
        return d3.A4(str);
    }

    public void fa(String str, String str2, String str3, long j16, long j17, String str4) {
        String str5;
        String strAa;
        Pair pairJ;
        Object obj;
        m2.j("MicroMsg.groupsolitaire.GroupSolitaireService", "processGroupSolitatireMessage()3 fromUserName:%s toUserName:%s msgId:%s ", str, str2, Long.valueOf(j16));
        try {
            str5 = str3;
            try {
                strAa = ((nt1.b) ((r) n0.c(r.class))).aa(str5);
            } catch (Exception e16) {
                e = e16;
                m2.e("MicroMsg.groupsolitaire.GroupSolitaireService", "processGroupSolitatireMessage() emojiSoftBank2Unicode %s %s", e.getClass().getSimpleName(), e.getMessage());
                strAa = str5;
                String str6 = z.f182616a;
                pairJ = ((cx2.e) n0.c(cx2.e.class)).aa().j(strAa, 2, str);
                if (((Integer) pairJ.first).intValue() > 0) {
                    return;
                } else {
                    return;
                }
            }
        } catch (Exception e17) {
            e = e17;
            str5 = str3;
        }
        String str62 = z.f182616a;
        try {
            pairJ = ((cx2.e) n0.c(cx2.e.class)).aa().j(strAa, 2, str);
            if (((Integer) pairJ.first).intValue() > 0 || (obj = pairJ.second) == null) {
                return;
            }
            hx2.a aVar = (hx2.a) obj;
            gx2.g.g(str, str2, aVar, j16, false, str4);
            gx2.g.H(aVar, gx2.g.A(aVar, ((cx2.e) n0.c(cx2.e.class)).fa().R0(str, aVar.field_key, true), str2, 1), j16, true, str2, false, false, j17, str4);
            gx2.g.L(j16, str2, aVar, str4);
        } catch (Exception e18) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitaireService", "processGroupSolitatireMessage2() Exception:%s %s", e18.getClass().getSimpleName(), e18.getMessage());
        }
    }
}
