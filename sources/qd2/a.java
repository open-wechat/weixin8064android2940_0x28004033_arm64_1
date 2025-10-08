package qd2;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import s00.x0;
import sf2.j5;
import wq4.ah1;
import wq4.ay1;
import wq4.bh1;
import wq4.cu2;
import wq4.cw2;
import wq4.df1;
import wq4.dy3;
import wq4.ea0;
import wq4.g21;
import wq4.i21;
import wq4.i35;
import wq4.iz3;
import wq4.jp1;
import wq4.ku1;
import wq4.ls1;
import wq4.mw3;
import wq4.ns1;
import wq4.pr0;
import wq4.ps;
import wq4.s62;
import wq4.th1;
import wq4.tz3;
import wq4.u52;
import wq4.uz1;
import wq4.vz1;
import wq4.w12;
import wq4.wy3;
import wq4.wz1;
import wq4.x12;
import wq4.xa1;
import wq4.ym2;
import wq4.zs5;
import wq4.zv2;
import zd2.v0;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a */
    public static final a f335566a = new a();

    public static String i(a aVar, jp1 jp1Var, String source, boolean z16, int i16, Object obj) {
        String string;
        String string2;
        String string3;
        uz1 uz1Var;
        uz1 uz1Var2;
        if ((i16 & 1) != 0) {
            source = "";
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        aVar.getClass();
        kotlin.jvm.internal.o.g(source, "source");
        if (z16) {
            String string4 = jp1Var != null ? jp1Var.getString(29) : null;
            return string4 == null ? "" : string4;
        }
        if (jp1Var == null || (uz1Var2 = (uz1) jp1Var.getCustom(44)) == null || (string = uz1Var2.getString(10)) == null) {
            string = "";
        }
        if (jp1Var == null || (uz1Var = (uz1) jp1Var.getCustom(44)) == null || (string2 = uz1Var.getString(11)) == null) {
            string2 = "";
        }
        if (string.length() > 0) {
            if (string2.length() > 0) {
                m2.j("MicroMsg.DataUtil", source + " encode player url:" + string, null);
                return string;
            }
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(source);
        sb6.append(" normal player url:");
        sb6.append(jp1Var != null ? jp1Var.getString(29) : null);
        m2.j("MicroMsg.DataUtil", sb6.toString(), null);
        return (jp1Var == null || (string3 = jp1Var.getString(29)) == null) ? "" : string3;
    }

    public final boolean a(jp1 jp1Var, String source) {
        kotlin.jvm.internal.o.g(source, "source");
        x0 x0Var = (x0) n0.c(x0.class);
        long j16 = jp1Var != null ? jp1Var.getLong(0) : 0L;
        u52 u52Var = jp1Var != null ? (u52) jp1Var.getCustom(27) : null;
        ((v4) x0Var).getClass();
        dy3 dy3VarA = l62.l.f296163a.a(j16, u52Var);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(source);
        sb6.append(" chargeLiveCanPlay feed:");
        sb6.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
        sb6.append(" freeTimeInfo:");
        sb6.append(r(dy3VarA));
        m2.j("MicroMsg.DataUtil", sb6.toString(), null);
        return (dy3VarA.getInteger(1) > 0 && !dy3VarA.getBoolean(5)) || dy3VarA.getBoolean(4);
    }

    public final ea0 b(cu2 cu2Var) {
        Object next;
        com.tencent.mm.protobuf.g byteString;
        kotlin.jvm.internal.o.g(cu2Var, "<this>");
        LinkedList list = cu2Var.getList(29);
        kotlin.jvm.internal.o.f(list, "getShow_box_items(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = false;
            if (((zs5) next).getInteger(0) == 5) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        zs5 zs5Var = (zs5) next;
        if (zs5Var == null || (byteString = zs5Var.getByteString(1)) == null) {
            return null;
        }
        ea0 ea0Var = new ea0();
        ea0Var.parseFrom(byteString.g());
        return ea0Var;
    }

    public final mw3 c(cu2 cu2Var) {
        Object next;
        com.tencent.mm.protobuf.g byteString;
        kotlin.jvm.internal.o.g(cu2Var, "<this>");
        LinkedList list = cu2Var.getList(29);
        kotlin.jvm.internal.o.f(list, "getShow_box_items(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = false;
            if (((zs5) next).getInteger(0) == 1) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        zs5 zs5Var = (zs5) next;
        if (zs5Var == null || (byteString = zs5Var.getByteString(1)) == null) {
            return null;
        }
        mw3 mw3Var = new mw3();
        mw3Var.parseFrom(byteString.g());
        return mw3Var;
    }

    public final String d(List list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sb6.append("[" + f335566a.x((FinderObject) obj, i16) + ']');
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String e(zv2 item) {
        String string;
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("[offset:");
        sb6.append(item.getInteger(0));
        sb6.append(",msgList:(");
        g21 g21Var = (g21) item.getCustom(1);
        LinkedList list = g21Var != null ? g21Var.getList(2) : null;
        String string2 = "";
        if (list == null || list.isEmpty()) {
            string = "";
        } else {
            StringBuilder sb7 = new StringBuilder();
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ku1 ku1Var = (ku1) obj;
                sb7.append(i16 + ",type:" + ku1Var.getInteger(3) + ",sec:" + ku1Var.getInteger(17) + ",nickname:" + ku1Var.getString(0) + ",content:" + ku1Var.getString(2) + "; \n");
                i16 = i17;
            }
            string = sb7.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        sb6.append(string);
        sb6.append("),appMsgList:(");
        g21 g21Var2 = (g21) item.getCustom(1);
        LinkedList list2 = g21Var2 != null ? g21Var2.getList(14) : null;
        if (list2 != null && !list2.isEmpty()) {
            StringBuilder sb8 = new StringBuilder();
            int i18 = 0;
            for (Object obj2 : list2) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                xa1 xa1Var = (xa1) obj2;
                StringBuilder sb9 = new StringBuilder();
                sb9.append(i18);
                sb9.append(",type:");
                sb9.append(xa1Var.getInteger(1));
                sb9.append(",from user:");
                th1 th1Var = (th1) xa1Var.getCustom(13);
                sb9.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname());
                sb9.append("; ");
                sb8.append(sb9.toString());
                i18 = i19;
            }
            string2 = sb8.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
        }
        sb6.append(string2);
        sb6.append(")]");
        return sb6.toString();
    }

    public final String f(List msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        if (msgList.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        for (Object obj : msgList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sb6.append("{" + i16 + ',' + f335566a.e((zv2) obj) + "}\n");
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final cw2 g(cu2 cu2Var) {
        Object next;
        com.tencent.mm.protobuf.g byteString;
        kotlin.jvm.internal.o.g(cu2Var, "<this>");
        LinkedList list = cu2Var.getList(29);
        kotlin.jvm.internal.o.f(list, "getShow_box_items(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = false;
            if (((zs5) next).getInteger(0) == 4) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        zs5 zs5Var = (zs5) next;
        if (zs5Var == null || (byteString = zs5Var.getByteString(1)) == null) {
            return null;
        }
        cw2 cw2Var = new cw2();
        cw2Var.parseFrom(byteString.g());
        return cw2Var;
    }

    public final String h(i21 msgInfo) {
        String string;
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        StringBuilder sb6 = new StringBuilder("interval_in_second:");
        sb6.append(msgInfo.getInteger(5));
        sb6.append(",detail:");
        LinkedList list = msgInfo.getList(1);
        kotlin.jvm.internal.o.f(list, "getItems(...)");
        sb6.append(f(list));
        sb6.append(",continue_flag:");
        sb6.append(msgInfo.getInteger(4));
        sb6.append(",mic_info:");
        ns1 ns1Var = (ns1) msgInfo.getCustom(2);
        if ((ns1Var != null ? ns1Var.getList(6) : null) == null || ns1Var.getList(6).isEmpty()) {
            string = "null";
        } else {
            StringBuilder sb7 = new StringBuilder();
            LinkedList list2 = ns1Var.getList(6);
            if (list2 != null) {
                int i16 = 0;
                for (Object obj : list2) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    sb7.append("[" + i16 + ',' + ((ls1) obj).getString(2) + ']');
                    i16 = i17;
                }
            }
            string = sb7.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        sb6.append(string);
        return sb6.toString();
    }

    public final int j(u52 u52Var, int i16) {
        int iE = kc.e();
        int integer = 0;
        if (i16 != 1) {
            if (i16 == 2) {
                if (iE != 0) {
                    int integer2 = (u52Var != null ? u52Var.getInteger(3) : iE) - iE;
                    if (integer2 >= 0) {
                        integer = integer2;
                    }
                } else if (u52Var != null) {
                    integer = u52Var.getInteger(1);
                }
            }
        } else if (u52Var != null) {
            integer = u52Var.getInteger(1);
        }
        m2.j("FinderLiveUrlOption", "getTimeLimit type:" + i16 + ",result:" + integer + ",info:" + p(u52Var) + ",serverTime:" + iE + '!', null);
        return integer;
    }

    public final String k(bh1 bh1Var) {
        i35 i35Var;
        s62 s62Var;
        StringBuilder sb6 = new StringBuilder();
        String strS = null;
        sb6.append(bh1Var != null ? Integer.valueOf(bh1Var.getInteger(0)) : null);
        sb6.append(',');
        sb6.append(bh1Var != null ? Integer.valueOf(bh1Var.getInteger(1)) : null);
        sb6.append(",whiteList:");
        sb6.append((bh1Var == null || (s62Var = (s62) bh1Var.getCustom(2)) == null) ? null : q(s62Var));
        sb6.append(",previewInfo:");
        if (bh1Var != null && (i35Var = (i35) bh1Var.getCustom(3)) != null) {
            strS = s(i35Var);
        }
        sb6.append(strS);
        return sb6.toString();
    }

    public final String l(ay1 ay1Var) {
        if (ay1Var == null) {
            return "PurchaseInfo:NULL!";
        }
        return "PurchaseInfo:[" + ay1Var.getInteger(0) + ',' + ay1Var.getBoolean(1) + ',' + ay1Var.getInteger(2) + ',' + ay1Var.getLong(3) + ',' + ay1Var.getInteger(4) + ",prompt_wording:" + ay1Var.getString(7) + ']';
    }

    public final String m(uz1 uz1Var) {
        if (uz1Var == null) {
            return "FinderLiveReplayInfo:NULL!";
        }
        return "FinderLiveReplayInfo:{" + uz1Var.getInteger(0) + ',' + uz1Var.getLong(1) + ',' + uz1Var.getInteger(2) + ',' + uz1Var.getInteger(3) + ',' + n((vz1) uz1Var.getCustom(5)) + ',' + o((wz1) uz1Var.getCustom(6)) + '}';
    }

    public final String n(vz1 vz1Var) {
        String string;
        if (vz1Var == null) {
            return "NULL!";
        }
        StringBuilder sb6 = new StringBuilder("{");
        sb6.append(vz1Var.getLong(3));
        sb6.append(',');
        sb6.append(vz1Var.getInteger(5));
        sb6.append(',');
        sb6.append(vz1Var.getString(4));
        sb6.append(',');
        sb6.append(vz1Var.getInteger(2));
        sb6.append(',');
        sb6.append(vz1Var.getInteger(1));
        sb6.append(',');
        LinkedList<ps> list = vz1Var.getList(0);
        if (list == null) {
            string = "CdnTransInfoList:NULL!";
        } else {
            StringBuilder sb7 = new StringBuilder("CdnTransInfoList:[");
            for (ps psVar : list) {
                sb7.append(psVar == null ? "CdnTransInfo:NULL!" : "[" + psVar.f407598m + ',' + psVar.f407597i + ',' + psVar.f407593e + ',' + psVar.f407599n + ']');
            }
            sb7.append("]");
            string = sb7.toString();
            kotlin.jvm.internal.o.d(string);
        }
        sb6.append(string);
        sb6.append('}');
        return sb6.toString();
    }

    public final String o(wz1 wz1Var) {
        if (wz1Var != null) {
            LinkedList list = wz1Var.getList(0);
            if (!(list == null || list.isEmpty())) {
                StringBuilder sb6 = new StringBuilder("FinderLiveReplayTransitionPreloadInfo:");
                LinkedList<ah1> list2 = wz1Var.getList(0);
                kotlin.jvm.internal.o.f(list2, "getPreload_infos(...)");
                for (ah1 ah1Var : list2) {
                    sb6.append("{level:" + ah1Var.getInteger(0) + ",tag:" + ah1Var.getString(8) + ',' + ah1Var.getLong(7) + ',' + ah1Var.getInteger(2) + '/' + ah1Var.getInteger(3) + '(' + ah1Var.getInteger(5) + '/' + ah1Var.getInteger(6) + ")}");
                }
                String string = sb6.toString();
                kotlin.jvm.internal.o.d(string);
                return string;
            }
        }
        return "FinderLiveReplayTransitionPreloadInfo:EMPTY!";
    }

    public final String p(u52 u52Var) {
        if (u52Var == null) {
            return "FinderLiveUrlOption:NULL!";
        }
        return "FinderLiveUrlOption:[" + u52Var.getInteger(1) + ',' + u52Var.getInteger(3) + ']';
    }

    public final String q(s62 s62Var) {
        String string;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(s62Var != null ? s62Var.getList(2) : null);
        sb6.append("(room list:");
        sb6.append(s62Var != null ? s62Var.getList(0) : null);
        sb6.append(",user list:");
        sb6.append(s62Var != null ? s62Var.getList(1) : null);
        sb6.append(",audience list:");
        LinkedList list = s62Var != null ? s62Var.getList(3) : null;
        if (list == null || list.isEmpty()) {
            string = "";
        } else {
            StringBuilder sb7 = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb7.append(((df1) it.next()).getString(1) + ';');
            }
            string = sb7.toString();
            kotlin.jvm.internal.o.d(string);
        }
        sb6.append(string);
        sb6.append(')');
        return sb6.toString();
    }

    public final String r(dy3 dy3Var) {
        if (dy3Var == null) {
            return "LiveFreeTimeInfo:NULL!";
        }
        return "LiveFreeTimeInfo:" + dy3Var.getInteger(0) + ',' + dy3Var.getInteger(1) + ',' + dy3Var.getInteger(2) + ',' + dy3Var.getInteger(3) + ',' + dy3Var.getBoolean(4) + ',' + dy3Var.getBoolean(5) + '!';
    }

    public final String s(i35 i35Var) {
        StringBuilder sb6 = new StringBuilder("type:");
        sb6.append(i35Var != null ? Integer.valueOf(i35Var.getInteger(0)) : null);
        sb6.append(",duration:");
        sb6.append(i35Var != null ? Integer.valueOf(i35Var.getInteger(2)) : null);
        sb6.append('-');
        sb6.append(i35Var != null ? Integer.valueOf(i35Var.getInteger(1)) : null);
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:203:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean t(com.tencent.mm.protocal.protobuf.FinderObject r12) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qd2.a.t(com.tencent.mm.protocal.protobuf.FinderObject):boolean");
    }

    public final boolean u(jp1 jp1Var, String source, long j16) {
        kotlin.jvm.internal.o.g(source, "source");
        if (!((v4) ((x0) n0.c(x0.class))).we(jp1Var)) {
            return true;
        }
        x0 x0Var = (x0) n0.c(x0.class);
        u52 u52Var = jp1Var != null ? (u52) jp1Var.getCustom(27) : null;
        ((v4) x0Var).getClass();
        dy3 dy3VarA = l62.l.f296163a.a(j16, u52Var);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(source);
        sb6.append(" liveCanPlay feed:");
        sb6.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
        sb6.append('(');
        sb6.append(j16);
        sb6.append(") freeTimeInfo:");
        sb6.append(r(dy3VarA));
        m2.j("MicroMsg.DataUtil", sb6.toString(), null);
        return (dy3VarA.getInteger(1) > 0 && !dy3VarA.getBoolean(5)) || dy3VarA.getBoolean(4);
    }

    public final void v(xd2.m liveData, FinderObject finderObject, int i16) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        v0 v0Var = (v0) liveData.f422691e.a(v0.class);
        if (i16 != v0Var.V1) {
            m2.j(v0Var.f444143f, "liveMode " + i16, null);
        }
        v0Var.V1 = i16;
        ((v0) liveData.f422691e.a(v0.class)).Y5(finderObject);
        v0 v0Var2 = (v0) liveData.f422691e.a(v0.class);
        String username = finderObject.getUsername();
        if (username == null) {
            username = "";
        }
        v0Var2.f444185n = username;
        jp1 liveInfo = finderObject.getLiveInfo();
        if (liveInfo != null) {
            ((zd2.x0) liveData.f422691e.a(zd2.x0.class)).X3(liveInfo);
            ((v0) liveData.f422691e.a(v0.class)).f444197p1 = (iz3) liveInfo.getCustom(54);
            tz3 tz3Var = (tz3) liveInfo.getCustom(23);
            if (tz3Var != null) {
                ((zd2.x0) liveData.f422691e.a(zd2.x0.class)).f444316p = tz3Var;
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("toFinderLiveReplayData", "parseFinderObject liveSdkInfo is null!", null);
            }
            v0 v0Var3 = (v0) liveData.f422691e.a(v0.class);
            uz1 uz1Var = (uz1) liveInfo.getCustom(44);
            v0Var3.f444156h2 = uz1Var != null ? uz1Var.getInteger(0) : ((v0) liveData.f422691e.a(v0.class)).f444156h2;
        }
        ((zd2.x0) liveData.f422691e.a(zd2.x0.class)).c4(finderObject.getId());
        zd2.x0 x0Var = (zd2.x0) liveData.f422691e.a(zd2.x0.class);
        String objectNonceId = finderObject.getObjectNonceId();
        if (objectNonceId == null) {
            objectNonceId = "";
        }
        x0Var.f444321u = objectNonceId;
        zd2.x0 x0Var2 = (zd2.x0) liveData.f422691e.a(zd2.x0.class);
        String sessionBuffer = finderObject.getSessionBuffer();
        if (sessionBuffer == null) {
            sessionBuffer = "";
        }
        x0Var2.f444322v = sessionBuffer;
        zd2.x0 x0Var3 = (zd2.x0) liveData.f422691e.a(zd2.x0.class);
        String nickname = finderObject.getNickname();
        x0Var3.f444323w = nickname != null ? nickname : "";
        ((zd2.x0) liveData.f422691e.a(zd2.x0.class)).d4(String.valueOf(finderObject.hashCode()));
    }

    public final String w(j5 j5Var) {
        if (j5Var == null) {
            return "";
        }
        if (j5Var instanceof l0) {
            throw null;
        }
        if (j5Var instanceof h0) {
            return "";
        }
        if (j5Var instanceof m0) {
            return "";
        }
        if (!(j5Var instanceof k0)) {
            return "";
        }
        return "";
    }

    public final String x(FinderObject finderObject, int i16) {
        FinderObjectDesc objectDesc;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(ah0.v.t(finderObject != null ? finderObject.getId() : 0L));
        sb6.append(',');
        sb6.append((finderObject == null || (objectDesc = finderObject.getObjectDesc()) == null) ? null : objectDesc.getDescription());
        sb6.append(',');
        sb6.append(finderObject != null ? finderObject.getNickname() : null);
        sb6.append(',');
        sb6.append(y(finderObject != null ? finderObject.getLiveInfo() : null));
        sb6.append(",pos:");
        sb6.append(i16);
        return sb6.toString();
    }

    public final String y(jp1 jp1Var) {
        if (jp1Var == null) {
            return "LiveInfo:NULL!";
        }
        StringBuilder sb6 = new StringBuilder("liveId:");
        sb6.append(ah0.v.t(jp1Var.getLong(0)));
        sb6.append(" live_status:");
        sb6.append(jp1Var.getInteger(2));
        sb6.append(" replay_status:");
        sb6.append(jp1Var.getInteger(31));
        sb6.append(" replay_url is empty:");
        String string = jp1Var.getString(29);
        sb6.append(string == null || string.length() == 0);
        sb6.append(',');
        sb6.append(m((uz1) jp1Var.getCustom(44)));
        sb6.append(", status_desc:");
        sb6.append(jp1Var.getString(49));
        sb6.append(',');
        sb6.append(l((ay1) jp1Var.getCustom(28)));
        sb6.append(',');
        sb6.append(p((u52) jp1Var.getCustom(27)));
        sb6.append(",newOnlineInfo:");
        wy3 wy3Var = (wy3) jp1Var.getCustom(74);
        sb6.append(wy3Var != null ? wy3Var.toJSON() : null);
        sb6.append(';');
        return sb6.toString();
    }

    public final j5 z(x12 x12Var) {
        kotlin.jvm.internal.o.g(x12Var, "<this>");
        com.tencent.mm.protobuf.g byteString = x12Var.getByteString(1);
        if (byteString == null) {
            return null;
        }
        int integer = x12Var.getInteger(0);
        if (integer == 0) {
            cu2 cu2Var = new cu2();
            try {
                cu2Var.parseFrom(byteString.g());
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
                cu2Var = null;
            }
            if (cu2Var != null) {
                return new m0(cu2Var);
            }
            return null;
        }
        if (integer == 1) {
            w12 w12Var = new w12();
            try {
                w12Var.parseFrom(byteString.g());
            } catch (Exception e17) {
                m2.m("safeParser", "", e17);
                w12Var = null;
            }
            if (w12Var != null) {
                return new h0(w12Var);
            }
            return null;
        }
        if (integer == 2) {
            ym2 ym2Var = new ym2();
            try {
                ym2Var.parseFrom(byteString.g());
            } catch (Exception e18) {
                m2.m("safeParser", "", e18);
                ym2Var = null;
            }
            if (ym2Var != null) {
                return new k0(ym2Var);
            }
            return null;
        }
        if (integer != 3) {
            return null;
        }
        pr0 pr0Var = new pr0();
        try {
            pr0Var.parseFrom(byteString.g());
        } catch (Exception e19) {
            m2.m("safeParser", "", e19);
            pr0Var = null;
        }
        if (pr0Var != null) {
            return new i0(pr0Var);
        }
        return null;
    }
}
