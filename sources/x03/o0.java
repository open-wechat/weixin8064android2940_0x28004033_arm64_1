package x03;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.modelbase.i1;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.w1;
import wq4.b4;
import yy0.j1;

/* loaded from: classes7.dex */
public class o0 extends nt0.j implements i1 {
    public final String f(String str, List list) {
        int i16;
        v0 v0VarSa = j0.sa();
        v0VarSa.getClass();
        LinkedList linkedListB = j0.ya().b(v0VarSa.f419290u);
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            Iterator it5 = linkedListB.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((String) it5.next()).equals(str2)) {
                    i16 = 1;
                    break;
                }
            }
            if (i16 == 0) {
                linkedList.add(str2);
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        while (i16 < linkedList.size()) {
            String str3 = (String) linkedList.get(i16);
            if (!str3.equals(w1.s())) {
                return str3;
            }
            i16++;
        }
        return null;
    }

    public final String l(String str, List list) {
        int i16;
        v0 v0VarSa = j0.sa();
        v0VarSa.getClass();
        LinkedList linkedListB = j0.ya().b(v0VarSa.f419290u);
        LinkedList linkedList = new LinkedList();
        Iterator it = linkedListB.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((String) it5.next()).equals(str2)) {
                    i16 = 1;
                    break;
                }
            }
            if (i16 == 0) {
                linkedList.add(str2);
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        while (i16 < linkedList.size()) {
            String str3 = (String) linkedList.get(i16);
            if (!str3.equals(w1.s())) {
                return str3;
            }
            i16++;
        }
        return null;
    }

    @Override // nt0.j, com.tencent.mm.modelbase.t0
    public com.tencent.mm.modelbase.q0 v5(com.tencent.mm.modelbase.p0 p0Var) {
        int i16;
        StringBuffer stringBuffer;
        String str;
        double dF;
        double dF2;
        String strF;
        String str2;
        String strL;
        b4 b4Var = p0Var.f66635a;
        if (b4Var == null) {
            m2.e("MicroMsg.TrackMsgExtension", "onPreAddMessage cmdAM is null", null);
            return null;
        }
        LinkedList linkedList = new LinkedList();
        String strG = j1.g(b4Var.f395284e);
        String strG2 = j1.g(b4Var.f395285f);
        String str3 = ((String) rg0.j1.u().d().l(2, null)).equals(strG) ? strG2 : strG;
        Map mapC = da.c(j1.g(b4Var.f395287h), "sysmsg", null);
        if (mapC == null) {
            return null;
        }
        try {
            stringBuffer = new StringBuffer();
            stringBuffer.append("talk  " + str3 + APLogFileUtil.SEPARATOR_LINE);
            stringBuffer.append("from fromUser " + strG + APLogFileUtil.SEPARATOR_LINE);
            stringBuffer.append("from toUser " + strG2 + APLogFileUtil.SEPARATOR_LINE);
            str = (String) mapC.get(".sysmsg.trackmsg.trackroominfo.trackroompoi.addr");
            String str4 = (String) mapC.get(".sysmsg.trackmsg.trackroominfo.trackroompoi.latitude");
            dF = str4 == null ? 0.0d : x8.F(str4, 0.0d);
            stringBuffer.append("lat " + dF + APLogFileUtil.SEPARATOR_LINE);
            String str5 = (String) mapC.get(".sysmsg.trackmsg.trackroominfo.trackroompoi.longitude");
            dF2 = str5 == null ? 0.0d : x8.F(str5, 0.0d);
            stringBuffer.append("lng " + dF2 + APLogFileUtil.SEPARATOR_LINE);
            i16 = 0;
        } catch (Exception e16) {
            e = e16;
            i16 = 0;
        }
        try {
            stringBuffer.append("times " + x8.O((String) mapC.get(".sysmsg.trackmsg.trackroominfo.timestamp"), 0) + APLogFileUtil.SEPARATOR_LINE);
            int i17 = 0;
            while (true) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(".sysmsg.trackmsg.trackroominfo.trackmemberlist.member");
                sb6.append(i17 == 0 ? "" : Integer.valueOf(i17));
                String str6 = (String) mapC.get(sb6.toString() + ".username");
                if (x8.K0(str6)) {
                    break;
                }
                double d16 = dF;
                i17++;
                linkedList.add(str6);
                dF = d16;
            }
            stringBuffer.append("userNameList size " + linkedList.size() + APLogFileUtil.SEPARATOR_LINE);
            StringBuilder sb7 = new StringBuilder();
            sb7.append("xml : ");
            sb7.append(stringBuffer.toString());
            m2.j("MicroMsg.TrackMsgExtension", sb7.toString(), null);
        } catch (Exception e17) {
            e = e17;
            m2.n("MicroMsg.TrackMsgExtension", e, "", new Object[i16]);
            return null;
        }
        if (str3.equals(j0.sa().f419290u)) {
            strF = f(str3, linkedList);
            if (x8.K0(strF)) {
                strL = l(str3, linkedList);
                str2 = strF;
            }
            j0.ya().g(str3, linkedList, dF, dF2, str, str2, strL);
            return null;
        }
        strF = null;
        str2 = strF;
        strL = null;
        j0.ya().g(str3, linkedList, dF, dF2, str, str2, strL);
        return null;
    }
}
