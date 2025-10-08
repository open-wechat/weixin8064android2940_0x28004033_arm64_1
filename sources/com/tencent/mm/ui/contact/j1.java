package com.tencent.mm.ui.contact;

import com.tencent.wcdb.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class j1 {

    /* renamed from: a, reason: collision with root package name */
    public List f194030a = null;

    /* renamed from: b, reason: collision with root package name */
    public List f194031b = null;

    /* renamed from: c, reason: collision with root package name */
    public List f194032c = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final List f194033d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public Map f194034e;

    public void a(List list) {
        if (this.f194030a != null) {
            if (this.f194031b != null) {
                if (list.contains(nt0.w1.s())) {
                    list.remove(nt0.w1.s());
                }
                this.f194032c = f(this.f194031b, list);
                return;
            }
            return;
        }
        if (list.contains(nt0.w1.s())) {
            list.remove(nt0.w1.s());
        }
        i6.a(list);
        LinkedList linkedList = new LinkedList();
        i6.f193880b = linkedList;
        linkedList.addAll(list);
        List listB = b(list);
        this.f194031b = listB;
        if (((LinkedList) listB).size() > 0) {
            this.f194030a = c(listB, list, 10);
            this.f194032c = f(this.f194031b, list);
        }
        List list2 = this.f194030a;
        if (list2 != null && list2.size() < 10 && list.size() > 1) {
            List listB2 = b(list.subList(list.size() - 1, list.size()));
            if (((LinkedList) listB2).size() > 0) {
                LinkedList linkedList2 = new LinkedList();
                linkedList2.addAll(this.f194030a);
                linkedList2.addAll(list);
                this.f194030a = c(listB2, linkedList2, 10 - this.f194030a.size());
            }
        }
        List list3 = this.f194030a;
        if (list3 != null) {
            i6.f193881c = list3.subList(0, list3.size() <= 6 ? this.f194030a.size() : 6);
        }
    }

    public final List b(List list) {
        LinkedList linkedList = new LinkedList();
        if (list.size() == 0) {
            return linkedList;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = list.iterator();
        String string = "select chatroomname,memberlist from chatroom where memberCount < 50 ";
        while (it.hasNext()) {
            String str = (String) it.next();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append(" and memberlist like \"%");
            com.tencent.mm.sdk.platformtools.x8.n(str);
            sb6.append(str);
            sb6.append("%\" ");
            string = sb6.toString();
        }
        Cursor cursorRawQuery = rg0.j1.u().f345459f.r().rawQuery(string, null);
        while (cursorRawQuery.moveToNext()) {
            com.tencent.mm.storage.e2 e2Var = new com.tencent.mm.storage.e2();
            e2Var.convertFrom(cursorRawQuery);
            linkedList.add(e2Var);
        }
        cursorRawQuery.close();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactRecommendHelper", "getChatroomByMembername cnt:%d time:%d", Integer.valueOf(linkedList.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return linkedList;
    }

    public final List c(List list, List list2, int i16) {
        HashMap map = new HashMap();
        String strS = nt0.w1.s();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.e2 e2Var = (com.tencent.mm.storage.e2) it.next();
            if (((HashMap) this.f194034e).get(e2Var.field_chatroomname) != null) {
                boolean zR0 = e2Var.R0(strS);
                for (String str : e2Var.J0()) {
                    if (map.get(str) != null) {
                        iIntValue = (zR0 ? 2 : 1) + ((Integer) map.get(str)).intValue();
                    }
                    map.put(str, Integer.valueOf(iIntValue));
                }
            }
        }
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            map.remove((String) it5.next());
        }
        map.remove(strS);
        ArrayList arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, new g1(this));
        LinkedList linkedList = new LinkedList();
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            linkedList.add((String) ((Map.Entry) it6.next()).getKey());
        }
        if (linkedList.size() <= i16) {
            i16 = linkedList.size();
        }
        return linkedList.subList(0, i16);
    }

    public android.database.Cursor d() {
        rg0.j1.i();
        android.database.Cursor cursorD = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().D();
        List list = this.f194030a;
        if (list == null || list.size() <= 0) {
            return cursorD;
        }
        rg0.j1.i();
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        List list2 = this.f194030a;
        o3VarFa.getClass();
        StringBuilder sb6 = new StringBuilder("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact  where (type & 1!=0) and type & 32=0   and ( ");
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        sb6.append(o3VarFa.P(list2));
        sb6.append(" ) ");
        String str = sb6.toString() + " order by case username ";
        for (int i16 = 0; i16 < list2.size(); i16++) {
            str = str + " when '" + ((String) list2.get(i16)) + "' then " + i16;
        }
        return ((xu4.a0) o3VarFa.f183662d).a((str + " end ") + " limit 6", null, 0);
    }

    public void e(List list) {
        if (this.f194034e != null) {
            return;
        }
        this.f194034e = new HashMap();
        android.database.Cursor cursorR = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().r(list, 0, 200);
        int columnIndex = cursorR.getColumnIndex(gl.d4.COL_USERNAME);
        int i16 = 1;
        while (cursorR.moveToNext()) {
            this.f194034e.put(cursorR.getString(columnIndex), Integer.valueOf(i16));
            i16++;
        }
        cursorR.close();
    }

    public final List f(List list, List list2) {
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.e2 e2Var = (com.tencent.mm.storage.e2) it.next();
            List listJ0 = e2Var.J0();
            boolean z16 = true;
            if (listJ0.size() == list2.size() + 1) {
                Iterator it5 = listJ0.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    String str = (String) it5.next();
                    if (!list2.contains(str) && !nt0.w1.K(str)) {
                        z16 = false;
                        break;
                    }
                }
                if (z16) {
                    linkedList.add(e2Var);
                }
            }
        }
        return linkedList;
    }

    public final List g(List list) {
        if (list == null || list.size() == 0) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedList3.add(((com.tencent.mm.storage.e2) it.next()).field_chatroomname);
        }
        rg0.j1.i();
        android.database.Cursor cursorZ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().z(linkedList3, false);
        LinkedList<com.tencent.mm.storage.d3> linkedList4 = new LinkedList();
        while (cursorZ.moveToNext()) {
            com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
            d3Var.convertFrom(cursorZ);
            linkedList4.add(d3Var);
        }
        cursorZ.close();
        for (com.tencent.mm.storage.d3 d3Var2 : linkedList4) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(d3Var2.S0())) {
                linkedList2.add(d3Var2.h1());
            } else {
                linkedList.add(d3Var2.h1());
            }
        }
        Collections.sort(linkedList, new h1(this));
        Collections.sort(linkedList2, new i1(this));
        if (linkedList.size() == 0 && linkedList2.size() > 0) {
            return linkedList2.subList(0, 1);
        }
        if (linkedList2.size() == 0 && linkedList.size() > 0) {
            return linkedList.subList(0, linkedList.size() <= 3 ? linkedList.size() : 3);
        }
        LinkedList linkedList5 = new LinkedList();
        if (linkedList.size() > 0 && linkedList2.size() > 0) {
            for (int i16 = 0; i16 < linkedList.size() && i16 < 2; i16++) {
                linkedList5.add((String) linkedList.get(i16));
            }
            linkedList5.add((String) linkedList2.get(0));
        }
        return linkedList5;
    }
}
