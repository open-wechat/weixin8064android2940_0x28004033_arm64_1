package com.tencent.mm.storage;

import android.database.Cursor;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.fw;

/* loaded from: classes7.dex */
public class e2 extends gl.v1 {
    public static final ht4.e0 V1 = gl.v1.initAutoDBInfo(e2.class);
    public final mn.a R1;
    public mn.a S1;
    public List T1;
    public final Map U1;

    public e2() {
        mn.a aVar = new mn.a();
        this.R1 = aVar;
        this.S1 = aVar;
        this.T1 = new LinkedList();
        this.U1 = new ConcurrentHashMap();
    }

    public static int Y0(String str) {
        try {
            return com.tencent.mm.sdk.platformtools.x8.O(str, 0);
        } catch (Exception unused) {
            if (str == null) {
                return 0;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatRoomMember", "parserInt error ".concat(str), null);
            return 0;
        }
    }

    public static List f1(String str) {
        LinkedList linkedList = new LinkedList();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return linkedList;
        }
        for (String str2 : str.split(";")) {
            linkedList.add(str2);
        }
        return linkedList;
    }

    public final void D0(mn.a aVar) {
        String str;
        if (this.field_roomdata == null) {
            aVar = new mn.a();
        }
        Iterator it = aVar.f305921d.iterator();
        while (it.hasNext()) {
            mn.b bVar = (mn.b) it.next();
            if (bVar != null && (str = bVar.f305929d) != null) {
                ((ConcurrentHashMap) this.U1).put(str, bVar);
            }
        }
    }

    public mn.b E0(String str) {
        Map map = this.U1;
        if (map == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatRoomMember", "getChatroomData hashMap is null!", null);
            return null;
        }
        if (((ConcurrentHashMap) map).size() <= 0) {
            y0();
        }
        return (mn.b) ((ConcurrentHashMap) map).get(str);
    }

    public int F0() {
        if (P0(this.S1)) {
            y0();
        }
        return this.S1.f305925h;
    }

    public int G0() {
        if (P0(this.S1)) {
            y0();
        }
        return this.S1.f305923f;
    }

    public String I0(String str) {
        mn.b bVarE0 = E0(str);
        if (bVarE0 == null) {
            return "";
        }
        String str2 = bVarE0.f305930e;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return str2 == null ? "" : str2;
    }

    public List J0() {
        List list = this.T1;
        if (list == null || list.size() == 0) {
            this.T1 = f1(this.field_memberlist);
        }
        return this.T1;
    }

    public int K0() {
        if (P0(this.S1)) {
            y0();
        }
        return this.S1.f305927m;
    }

    public mn.a L0() {
        if (P0(this.S1)) {
            y0();
        }
        return this.S1;
    }

    public boolean O0(String str) {
        mn.b bVarE0 = E0(str);
        return (bVarE0 == null || (bVarE0.f305931f & 2048) == 0) ? false : true;
    }

    public final boolean P0(mn.a aVar) {
        return this.R1.computeSize() == aVar.computeSize();
    }

    public boolean Q0() {
        int i16 = this.field_openIMRoomMigrateStatus;
        return i16 == 3 || i16 == 4;
    }

    public boolean R0(String str) {
        return !com.tencent.mm.sdk.platformtools.x8.K0(this.field_roomowner) && this.field_roomowner.equals(str);
    }

    public boolean S0() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.field_roomowner)) {
            return false;
        }
        String strS = nt0.w1.s();
        if (((ao1.f) rg0.j1.s(ao1.f.class)) != null) {
            return (((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).b(this.field_chatroomname) && O0(strS)) || this.field_roomowner.equals(strS);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatRoomMember", "service is null", null);
        return false;
    }

    public boolean V0() {
        if (P0(this.S1)) {
            y0();
        }
        mn.a aVar = this.S1;
        return aVar.f305927m < aVar.f305928n;
    }

    public void W0(String str, List list, List list2, List list3) {
        Map map;
        if (P0(this.S1)) {
            y0();
        }
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.U1;
            if (!zHasNext) {
                break;
            }
            fw fwVar = (fw) it.next();
            if (((ConcurrentHashMap) map).containsKey(fwVar.f399434d)) {
                mn.b bVar = (mn.b) ((ConcurrentHashMap) map).get(fwVar.f399434d);
                bVar.f305930e = fwVar.f399436f;
                bVar.f305931f = fwVar.f399439i;
                bVar.f305932g = fwVar.f399440m;
            } else if (list2 != null && list2.contains(fwVar.f399434d)) {
                mn.b bVar2 = new mn.b();
                String str2 = fwVar.f399434d;
                bVar2.f305929d = str2;
                bVar2.f305932g = fwVar.f399440m;
                bVar2.f305931f = fwVar.f399439i;
                bVar2.f305930e = fwVar.f399436f;
                ((ConcurrentHashMap) map).put(str2, bVar2);
            }
        }
        this.S1.f305921d.clear();
        for (String str3 : ((ConcurrentHashMap) map).keySet()) {
            if (list2 == null || list2.contains(str3)) {
                mn.b bVar3 = (mn.b) ((ConcurrentHashMap) map).get(str3);
                if (list3 != null) {
                    if (list3.contains(str3)) {
                        bVar3.f305931f |= 2048;
                    } else {
                        bVar3.f305931f &= -2049;
                    }
                }
                this.S1.f305921d.add(bVar3);
            }
        }
        e1(str, this.S1, false);
    }

    public e2 Z0(List list) {
        String str = "";
        if (list != null && list.size() != 0) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                str = str + ((String) list.get(i16));
                if (i16 < list.size() - 1) {
                    str = str + ";";
                }
            }
        }
        this.field_memberlist = str;
        return this;
    }

    public void c1(int i16) {
        if (P0(this.S1)) {
            y0();
        }
        mn.a aVar = this.S1;
        aVar.f305927m = i16;
        try {
            this.field_roomdata = aVar.toByteArray();
        } catch (Exception e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatRoomMember", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
    }

    @Override // gl.v1, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
    }

    public e2 d1(String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        mn.a aVar = new mn.a();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            int iIndexOf = str2.indexOf(60);
            if (iIndexOf > 0) {
                str2 = str2.substring(iIndexOf);
            }
            Map mapC = com.tencent.mm.sdk.platformtools.da.c(str2, "RoomData", null);
            if (mapC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatRoomMember", "parse RoomData failed", null);
                aVar = null;
            } else {
                int i16 = 0;
                while (true) {
                    try {
                        mn.b bVar = new mn.b();
                        if (i16 == 0) {
                            str3 = ".RoomData.Member.$UserName";
                            str4 = ".RoomData.Member.DisplayName";
                            str5 = ".RoomData.Member.Flag";
                        } else if (i16 != 0) {
                            str3 = ".RoomData.Member" + i16 + ".$UserName";
                            str4 = ".RoomData.Member" + i16 + ".DisplayName";
                            str5 = ".RoomData.Member" + i16 + ".Flag";
                        } else {
                            str3 = null;
                            str4 = null;
                            str5 = null;
                        }
                        String str7 = (String) mapC.get(str3);
                        str6 = "";
                        if (str7 == null) {
                            str7 = "";
                        }
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str7)) {
                            break;
                        }
                        bVar.f305929d = str7;
                        String str8 = (String) mapC.get(str4);
                        if (str8 != null) {
                            str6 = str8;
                        }
                        bVar.f305930e = str6;
                        bVar.f305931f = Y0((String) mapC.get(str5));
                        aVar.f305921d.add(bVar);
                        i16++;
                    } catch (Exception unused) {
                    }
                }
                aVar.f305923f = Y0((String) mapC.get(".RoomData.Type"));
                aVar.f305924g = Y0((String) mapC.get(".RoomData.Status"));
                aVar.f305925h = Y0((String) mapC.get(".RoomData.MaxCount"));
                String str9 = (String) mapC.get(".RoomData.ExtInfo.Upgrader");
                if (str9 != null) {
                    str6 = str9;
                }
                aVar.f305926i = str6;
            }
        }
        e1(str, aVar, false);
        return this;
    }

    public e2 e1(String str, mn.a aVar, boolean z16) {
        int i16;
        this.field_modifytime = System.currentTimeMillis();
        if (!z16) {
            Iterator it = aVar.f305921d.iterator();
            mn.b bVar = null;
            while (it.hasNext()) {
                mn.b bVar2 = (mn.b) it.next();
                String str2 = bVar2.f305929d;
                if (str2 != null && str2.equals(str)) {
                    bVar = bVar2;
                }
            }
            if (bVar != null) {
                this.field_selfDisplayName = bVar.f305930e;
                i16 = bVar.f305931f;
                this.field_isShowname = i16 & 1;
            } else {
                i16 = 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatRoomMember", "displayName[%s] roomFlag[%d] flag[%d]", this.field_selfDisplayName, Integer.valueOf(this.field_chatroomdataflag), Integer.valueOf(i16));
            int i17 = (i16 & 2) | (aVar.f305922e & (-3));
            aVar.f305922e = i17;
            this.field_chatroomdataflag = i17;
        }
        try {
            this.field_roomdata = aVar.toByteArray();
            this.S1 = aVar;
        } catch (Exception e16) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatRoomMember", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
        D0(aVar);
        return this;
    }

    @Override // gl.v1, ht4.f0
    public ht4.e0 getDBInfo() {
        return V1;
    }

    public final void y0() {
        if (com.tencent.mm.sdk.platformtools.x8.M0(this.field_roomdata)) {
            return;
        }
        try {
            this.S1 = (mn.a) new mn.a().parseFrom(this.field_roomdata);
        } catch (Exception unused) {
            this.S1 = new mn.a();
        }
        D0(this.S1);
    }
}
