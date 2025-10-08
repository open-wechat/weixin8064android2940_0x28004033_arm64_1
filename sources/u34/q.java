package u34;

import com.tencent.mm.modelbase.i1;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.n8;
import nt0.w1;
import wq4.b4;
import wq4.f76;
import yy0.j1;

/* loaded from: classes9.dex */
public class q implements i1 {
    public static int b(String str, int i16) {
        if (x8.K0(str)) {
            return i16;
        }
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception e16) {
            m2.n("MicroMsg.TalkRoomExtension", e16, "", new Object[0]);
            return i16;
        }
    }

    @Override // com.tencent.mm.modelbase.t0
    public void S6(com.tencent.mm.modelbase.r0 r0Var) {
    }

    public final String f(String str, List list) {
        int i16;
        List listK = l.ga().k();
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            f76 f76Var = (f76) it.next();
            Iterator it5 = listK.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((f76) it5.next()).f398857e.equals(f76Var.f398857e)) {
                    i16 = 1;
                    break;
                }
            }
            if (i16 == 0) {
                linkedList.add(f76Var.f398857e);
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        while (i16 < linkedList.size()) {
            String str2 = (String) linkedList.get(i16);
            if (!str2.equals(w1.s())) {
                return str2;
            }
            i16++;
        }
        return null;
    }

    public final String l(String str, List list) {
        int i16;
        List listK = l.ga().k();
        LinkedList linkedList = new LinkedList();
        Iterator it = listK.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            f76 f76Var = (f76) it.next();
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (((f76) it5.next()).f398857e.equals(f76Var.f398857e)) {
                    i16 = 1;
                    break;
                }
            }
            if (i16 == 0) {
                linkedList.add(f76Var.f398857e);
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        while (i16 < linkedList.size()) {
            String str2 = (String) linkedList.get(i16);
            if (!str2.equals(w1.s())) {
                return str2;
            }
            i16++;
        }
        return null;
    }

    @Override // com.tencent.mm.modelbase.t0
    public com.tencent.mm.modelbase.q0 v5(com.tencent.mm.modelbase.p0 p0Var) {
        boolean z16;
        String str;
        String strL;
        b4 b4Var = p0Var.f66635a;
        if (b4Var == null) {
            m2.e("MicroMsg.TalkRoomExtension", "onPreAddMessage cmdAM is null", null);
            return null;
        }
        int i16 = b4Var.f395286g;
        if (i16 != 56) {
            m2.e("MicroMsg.TalkRoomExtension", "onPreAddMessage cmdAM.type:%d", Integer.valueOf(i16));
            return null;
        }
        String strG = j1.g(b4Var.f395284e);
        String strG2 = ((String) n8.b().q().l(2, null)).equals(strG) ? j1.g(b4Var.f395285f) : strG;
        d3 d3VarN = ((o3) n8.b().r()).n(strG2, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            ((o3) n8.b().r()).h0(new d3(strG2));
        }
        Map mapC = da.c(j1.g(b4Var.f395287h), "talkroominfo", null);
        if (mapC != null) {
            try {
                if (b((String) mapC.get(".talkroominfo.tracksysmsgtype"), 0) == 0) {
                    b((String) mapC.get(".talkroominfo.sysmsgtype"), 0);
                    z16 = true;
                } else {
                    z16 = false;
                }
                LinkedList linkedList = new LinkedList();
                b((String) mapC.get(".talkroominfo.membersize"), 0);
                int i17 = 0;
                while (true) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(".talkroominfo.memberlist.member");
                    sb6.append(i17 == 0 ? "" : Integer.valueOf(i17));
                    String string = sb6.toString();
                    String str2 = (String) mapC.get(string + ".username");
                    if (x8.K0(str2)) {
                        break;
                    }
                    int iB = b((String) mapC.get(string + ".memberid"), 0);
                    f76 f76Var = new f76();
                    f76Var.f398857e = str2;
                    f76Var.f398856d = iB;
                    linkedList.add(f76Var);
                    i17++;
                }
                if (strG2.equals(l.ga().f369599h)) {
                    String strF = f(strG2, linkedList);
                    if (x8.K0(strF)) {
                        str = strF;
                        strL = l(strG2, linkedList);
                    } else {
                        str = strF;
                        strL = null;
                    }
                } else {
                    str = null;
                    strL = null;
                }
                l.ma().g(strG2, linkedList, str, strL, z16 ? 0 : 1);
                return null;
            } catch (Exception e16) {
                m2.e("MicroMsg.TalkRoomExtension", "parsing memList xml failed", null);
                m2.n("MicroMsg.TalkRoomExtension", e16, "", new Object[0]);
            }
        }
        return null;
    }
}
