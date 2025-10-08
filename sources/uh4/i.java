package uh4;

import com.tencent.mm.autogen.events.SearchSysMsgNotifyEvent;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import mh4.a3;
import mh4.z2;
import r53.b4;

/* loaded from: classes9.dex */
public class i implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        int iD1;
        z2 z2Var;
        if (map == null || str == null || !str.equals("mmsearch_reddot_new") || (iD1 = x8.D1((String) map.get(".sysmsg.mmsearch_reddot_new.entry"), 0)) != 1) {
            return;
        }
        m2.j("FtsRedPointReceiver", "recv %s, %s", "mmsearch_reddot_new", map.toString());
        int iD12 = x8.D1((String) map.get(".sysmsg.mmsearch_reddot_new.clear"), 0);
        String strZ1 = x8.z1((String) map.get(".sysmsg.mmsearch_reddot_new.msgid"), new Object[0]);
        int iD13 = x8.D1((String) map.get(".sysmsg.mmsearch_reddot_new.discovery"), 0);
        int iD14 = x8.D1((String) map.get(".sysmsg.mmsearch_reddot_new.android_cli_version"), 0);
        long jE1 = x8.E1((String) map.get(".sysmsg.mmsearch_reddot_new.expire_time"));
        int iD15 = x8.D1((String) map.get(".sysmsg.mmsearch_reddot_new.h5_version"), 0);
        int iD16 = x8.D1((String) map.get(".sysmsg.mmsearch_reddot_new.reddot_type"), 0);
        String str2 = (String) map.get(".sysmsg.mmsearch_reddot_new.reddot_text");
        String str3 = (String) map.get(".sysmsg.mmsearch_reddot_new.reddot_icon");
        long jE12 = x8.E1((String) map.get(".sysmsg.mmsearch_reddot_new.timestamp"));
        a3 a3Var = a3.f305013d;
        if (iD1 != 1) {
            a3Var.getClass();
            z2Var = null;
        } else {
            z2Var = a3Var.f305014a;
        }
        if (z2Var == null) {
            z2Var = new z2();
        }
        if (z2Var.f305344i < jE12) {
            z2Var.f305336a = strZ1;
            z2Var.f305345j = iD13;
            z2Var.f305337b = iD1;
            z2Var.f305338c = iD14;
            z2Var.f305339d = jE1;
            z2Var.f305340e = iD15;
            z2Var.f305341f = iD16;
            z2Var.f305342g = str2;
            z2Var.f305343h = str3;
            z2Var.f305344i = jE12;
            z2Var.f305348m = iD12;
            z2Var.f305346k = System.currentTimeMillis();
        } else {
            m2.j("MicroMsg.WebSearch.WebSearchRedPointMgr", "timestamp %d not big than last msg %d", Long.valueOf(jE12), Long.valueOf(z2Var.f305344i));
        }
        a3Var.b();
        new SearchSysMsgNotifyEvent().e();
    }
}
