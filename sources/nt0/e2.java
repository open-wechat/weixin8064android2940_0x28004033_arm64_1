package nt0;

import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.mm.pointers.PInt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class e2 {

    /* renamed from: a */
    public static final Comparator f314195a = new c2();

    /* renamed from: b */
    public static final List f314196b = new ArrayList();

    public static int a(String str, String str2) {
        boolean zA;
        int i16 = 0;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return 0;
        }
        if ("notification_messages".equals(str)) {
            return 8;
        }
        if (str2 != null && str2.endsWith("@chatroom")) {
            return 2;
        }
        PInt pInt = new PInt();
        synchronized (f314196b) {
            int i17 = 0;
            zA = false;
            while (true) {
                List list = f314196b;
                if (i17 < ((ArrayList) list).size()) {
                    d2 d2Var = (d2) ((ArrayList) list).get(i17);
                    if (d2Var != null && (zA = ((ti1.j1) d2Var).a(str, str2, pInt))) {
                        i16 = pInt.value;
                        break;
                    }
                    i17++;
                } else {
                    break;
                }
            }
        }
        if (zA) {
            return i16;
        }
        return 1;
    }

    public static int b(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return 0;
        }
        if (com.tencent.mm.storage.d3.E4(str)) {
            return b2.G(str) ? 3 : 4;
        }
        if (com.tencent.mm.storage.d3.b4(str)) {
            return 5;
        }
        if (com.tencent.mm.storage.d3.B3(str) || com.tencent.mm.storage.d3.A3(str) || com.tencent.mm.storage.d3.a4(str)) {
            return 7;
        }
        if (com.tencent.mm.storage.d3.f4(str)) {
            return 9;
        }
        if (com.tencent.mm.storage.d3.p4(str)) {
            return 8;
        }
        if (b2.E(str)) {
            return 6;
        }
        if (com.tencent.mm.storage.d3.g4(str)) {
            return 10;
        }
        if (com.tencent.mm.storage.d3.I4(str)) {
            return 11;
        }
        return b2.O(str) ? 2 : 1;
    }

    public static int c(int i16) {
        int iG1 = 0;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationLogic", "get total unread with black list, but has not set uin", null);
            return 0;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator it = f(i16).values().iterator();
        while (it.hasNext()) {
            iG1 += ((com.tencent.mm.storage.p3) it.next()).g1();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationLogic", "get count %d with black list use %d ms", Integer.valueOf(iG1), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return iG1;
    }

    public static int d(String str, String[] strArr) {
        boolean zEndsWith;
        boolean zEndsWith2;
        int i16 = 0;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationLogic", "get total unread, but has not set uin", null);
            return 0;
        }
        com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        q3VarGa.getClass();
        Cursor cursorJ = q3VarGa.f183699d.j("select unReadCount, parentRef from rconversation where username = '" + str + "' AND unReadCount > 0 ", null);
        if (cursorJ != null && cursorJ.getCount() > 0) {
            cursorJ.moveToFirst();
            boolean z16 = true;
            String string = cursorJ.getString(1);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().getClass();
            int iN = com.tencent.mm.sdk.platformtools.r4.M("message_fold_config2").n("fold_button_status_int_sync", 65536);
            if (!(iN == 262144 || iN == 65536) ? !(string == null || string.isEmpty()) : !(string == null || string.isEmpty() || string.equalsIgnoreCase("message_fold"))) {
                Set set = b2.f314095a;
                if (strArr != null) {
                    boolean z17 = false;
                    for (String str2 : strArr) {
                        if ("@all.android".equals(str2)) {
                            z17 = true;
                        } else {
                            if ("@micromsg.qq.com".equals(str2)) {
                                zEndsWith2 = str.contains("@");
                            } else {
                                if ("@chatroom".equals(str2)) {
                                    zEndsWith = str.endsWith("@chatroom");
                                } else if ("@talkroom".equals(str2)) {
                                    zEndsWith = str.endsWith("@talkroom");
                                } else if ("@t.qq.com".equals(str2)) {
                                    zEndsWith = str.endsWith("@t.qq.com");
                                } else if ("@qqim".equals(str2)) {
                                    zEndsWith = str.endsWith("@qqim");
                                } else if ("@chatroom_exclusive".equals(str2)) {
                                    zEndsWith2 = str.endsWith("@chatroom");
                                } else if ("@app".equals(str2)) {
                                    zEndsWith = str.endsWith("@app");
                                } else if ("@openim".equals(str2)) {
                                    zEndsWith = str.endsWith("@openim");
                                } else if ("@im.chatroom".equals(str2)) {
                                    zEndsWith = str.endsWith("@im.chatroom");
                                } else if ("@kefu.openim".equalsIgnoreCase(str2)) {
                                    zEndsWith = str.endsWith("@kefu.openim");
                                }
                                z17 |= zEndsWith;
                            }
                            zEndsWith = !zEndsWith2;
                            z17 |= zEndsWith;
                        }
                    }
                    z16 = z17;
                }
                if (z16) {
                    i16 = cursorJ.getInt(0);
                }
            }
        }
        if (cursorJ != null) {
            cursorJ.close();
        }
        return i16;
    }

    public static Map e(String str) {
        HashMap map = new HashMap();
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConversationLogic", "get Total Unread Talker, but has not set uin", null);
            return map;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        StringBuilder sb6 = new StringBuilder("SELECT rcontact.* FROM rcontact,rconversation WHERE unReadCount > 0 AND ");
        sb6.append(q3VarGa.Q());
        sb6.append(" AND rconversation.username = rcontact.username");
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(" ORDER BY flag DESC, conversationTime DESC ");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "get total unread contact with black list, sql is %s", string);
        Cursor cursorJ = q3VarGa.f183699d.j(string, null);
        if (cursorJ != null) {
            List listG = g();
            while (cursorJ.moveToNext()) {
                com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
                d3Var.convertFrom(cursorJ);
                if (!((ArrayList) listG).contains(d3Var.h1()) && !i(d3Var)) {
                    map.put(d3Var.h1(), d3Var);
                }
            }
            cursorJ.close();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationLogic", "[getTotalUnreadTalker] cost %d ms  unread contact: %s, stack %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), map.keySet(), new com.tencent.mm.sdk.platformtools.c4());
        return map;
    }

    public static HashMap f(int i16) {
        String string;
        Cursor cursorB;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        q3VarGa.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationStorage", "getUnreadConversationCursor filterType[%d] [%s]", Integer.valueOf(i16), new com.tencent.mm.sdk.platformtools.c4());
        StringBuilder sb6 = new StringBuilder("SELECT rconversation.username, rconversation.unReadCount, rconversation.conversationTime from ");
        boolean zA = com.tencent.mm.contact.d.f61766g.a();
        Set set = b2.f314095a;
        if (zA) {
            StringBuilder sb7 = new StringBuilder();
            StringBuilder sb8 = new StringBuilder(128);
            sb8.append("rconversation inner join rcontact WHERE rconversation.username=rcontact.username");
            sb7.append(sb8.toString());
            sb7.append(" AND ");
            string = sb7.toString();
        } else {
            string = "rconversation WHERE ";
        }
        sb6.append(string);
        ht4.e0 e0Var = no.a.K1;
        sb6.append("unReadCount > 0 AND (parentRef is null or parentRef = '' ) ");
        sb6.append(b2.a(zA, i16));
        Cursor cursorJ = q3VarGa.f183699d.j(sb6.toString(), null);
        HashMap map = new HashMap();
        if (cursorJ == null) {
            return map;
        }
        HashSet hashSet = new HashSet();
        while (cursorJ.moveToNext()) {
            com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
            p3Var.convertFrom(cursorJ);
            hashSet.add(p3Var.l1());
            map.put(p3Var.l1(), p3Var);
        }
        cursorJ.close();
        List listG = g();
        HashSet hashSet2 = new HashSet(listG);
        HashSet hashSet3 = new HashSet(hashSet);
        hashSet3.removeAll(listG);
        if (!hashSet3.isEmpty() && (cursorB = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().B(new ArrayList(hashSet3))) != null) {
            while (cursorB.moveToNext()) {
                com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
                d3Var.convertFrom(cursorB);
                if (i(d3Var)) {
                    hashSet2.add(d3Var.h1());
                }
            }
            cursorB.close();
        }
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            map.remove((String) it.next());
        }
        Collection<com.tencent.mm.storage.p3> collectionValues = map.values();
        String strB = com.tencent.mm.sdk.platformtools.c4.b(true);
        if (collectionValues == null) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationLogic", "print2log conversations=null, cost=%d, stack=%s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), strB);
        } else {
            Comparator comparator = f314195a;
            PriorityQueue priorityQueue = new PriorityQueue(10, comparator);
            for (com.tencent.mm.storage.p3 p3Var2 : collectionValues) {
                if (priorityQueue.size() < 10) {
                    priorityQueue.offer(p3Var2);
                } else if (((c2) comparator).compare((com.tencent.mm.storage.p3) priorityQueue.peek(), p3Var2) < 0) {
                    priorityQueue.poll();
                    priorityQueue.offer(p3Var2);
                }
            }
            StringBuilder sb9 = new StringBuilder(collectionValues.size() * 24);
            while (priorityQueue.size() > 0) {
                com.tencent.mm.storage.p3 p3Var3 = (com.tencent.mm.storage.p3) priorityQueue.poll();
                sb9.append(p3Var3.l1());
                sb9.append('(');
                sb9.append(p3Var3.g1());
                sb9.append("), ");
            }
            Integer numValueOf = Integer.valueOf(collectionValues.size());
            String string2 = sb9.toString();
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationLogic", "print2log totalSize=%d, conversations=%s; cost=%d, stack=%s", numValueOf, string2, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), strB);
        }
        return map;
    }

    public static List g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("floatbottle");
        if (!rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC, true)) {
            arrayList.add("notifymessage");
        }
        if (!rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_WXA_CUSTOM_SESSION_MESSAGE_NOTICE_BOOLEAN_SYNC, true)) {
            arrayList.add("appbrandcustomerservicemsg");
        }
        arrayList.add("appbrand_notify_message");
        arrayList.add("BrandEcsTemplateMsg@fakeuser");
        arrayList.add("officialaccounts");
        arrayList.add("service_officialaccounts");
        arrayList.add("conversationboxservice");
        arrayList.add("message_fold");
        arrayList.add("qmessage");
        return arrayList;
    }

    public static boolean h(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        if (((ArrayList) g()).contains(str)) {
            return true;
        }
        return i(b2.j(str));
    }

    public static boolean i(com.tencent.mm.storage.d3 d3Var) {
        if (d3Var == null || ((int) d3Var.f61774x2) == 0) {
            return false;
        }
        if (b2.N(d3Var) && d3Var.E2()) {
            return true;
        }
        return com.tencent.mm.storage.d3.E4(d3Var.h1()) && d3Var.T == 0;
    }

    public static void j(String str) {
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(str);
        if (p3VarP == null || !(com.tencent.mm.sdk.platformtools.x8.K0(p3VarP.Z0()) || "message_fold".equalsIgnoreCase(p3VarP.Z0()) || "conversationboxservice".equalsIgnoreCase(p3VarP.Z0()))) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().k(str);
        } else {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().R(new String[]{str}, "hidden_conv_parent");
        }
    }
}
