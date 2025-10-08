package w93;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.appbrand.jsapi.pay.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class a {
    public static int a(int i16) {
        m2.j("MicroMsg.Audio.AudioPlayIdKeyReport", "getQQAudioPlayerErrIdKey, errCode:" + i16, null);
        switch (i16) {
            case 702:
                return 98;
            case 703:
                return 99;
            case 704:
                return 100;
            case 705:
                return 101;
            case 706:
                return 102;
            case 707:
                return 103;
            case 708:
                return 104;
            case 709:
                return 105;
            case 710:
                return 106;
            case 711:
                return 107;
            case 712:
                return 108;
            case 713:
                return 119;
            case v0.CTRL_INDEX /* 714 */:
                return 120;
            case 715:
                return 109;
            case 716:
                return 110;
            default:
                return 115;
        }
    }

    public static void b(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IDKey iDKey = (IDKey) it.next();
            StringBuilder sb6 = new StringBuilder(", key:");
            sb6.append(iDKey.GetKey());
            sb6.append(" value:");
            sb6.append(iDKey.GetValue());
        }
        int i16 = uk.b.f373543a;
    }
}
