package by2;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLDecoder;
import java.util.Map;
import nt0.w1;
import r53.b4;
import sn0.g0;

/* loaded from: classes4.dex */
public class l implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        if (x8.O((String) map.get(".sysmsg.paymsg.PayMsgType"), 0) == 35) {
            m2.j("HoneyPayNewXmlListener", "receive honey pay newxml", null);
            String str2 = (String) map.get(".sysmsg.paymsg.appmsgcontent");
            String str3 = (String) map.get(".sysmsg.paymsg.fromusername");
            String str4 = (String) map.get(".sysmsg.paymsg.tousername");
            String str5 = (String) map.get(".sysmsg.paymsg.paymsgid");
            String str6 = (String) map.get(".sysmsg.paymsg.systip");
            if (!x8.K0(str2)) {
                dy2.h.k(str5, URLDecoder.decode(str2), str4, str3);
            }
            if (x8.K0(str6)) {
                return;
            }
            String strDecode = URLDecoder.decode(str6);
            dy2.b bVar = new dy2.b();
            bVar.field_payMsgId = str5;
            ((dy2.c) ((zx2.f) n0.c(zx2.f.class)).f447891d.a()).get(bVar, new String[0]);
            long j16 = bVar.field_msgId;
            if (j16 <= 0) {
                m2.j("HoneyPayNewXmlListener", "can not found honey pay record, will not insert sysmsg", null);
                return;
            }
            if (g0.ch("talker-ignore", j16).getMsgId() <= 0) {
                m2.j("HoneyPayNewXmlListener", "can not found honey bubble, will not insert sysmsg", null);
            } else if (w1.K(str3)) {
                dy2.h.f(str4, strDecode, str3);
            } else {
                dy2.h.f(str3, strDecode, str4);
            }
        }
    }
}
