package com.tencent.mm.plugin.multitalk.model;

import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import k83.d4;
import wq4.on6;
import wq4.zm6;

@cv4.b
/* loaded from: classes7.dex */
public class d2 extends bv4.w implements y {

    /* renamed from: e, reason: collision with root package name */
    public final List f141106e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public HashSet f141107f = null;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f141108g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f141109h = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f141105d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    public boolean Ba() {
        return nd4.p0.f() || e3.sa().z() || e3.sa().x() || e3.sa().y();
    }

    public boolean Ca(String str) {
        d4 d4VarCa = e3.Ca();
        if (str != null) {
            Intent intent = d4VarCa.f287349f;
            if (intent != null) {
                String stringExtra = intent.getStringExtra("enterMainUiWxGroupId");
                k83.q3 q3Var = d4VarCa.f287347d;
                if (!TextUtils.isEmpty(stringExtra) && kotlin.jvm.internal.o.b(str, stringExtra) && q3Var != null && q3Var.getVisibility() == 0) {
                    return true;
                }
            }
        } else {
            k83.q3 q3Var2 = d4VarCa.f287347d;
            if (q3Var2 != null) {
                if (q3Var2.getVisibility() == 0) {
                    k83.q3 q3Var3 = d4VarCa.f287347d;
                    if (q3Var3 != null && q3Var3.isShown()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void Fa(String str) {
        if (com.tencent.mm.storage.d3.E4(str)) {
            if (this.f141107f == null) {
                Ka();
            }
            HashSet hashSet = this.f141107f;
            if (hashSet != null && hashSet.contains(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "isKicked! now clean banner and check if i am in multitalk.", null);
                if (e3.sa().f141370t != null && e3.sa().f141370t.f67484f.equals(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "yes i am now in multitalk so i exit now!", null);
                    e3.sa().f(false, false);
                }
                this.f141105d.postDelayed(new b2(this, str), 2000L);
            }
        }
    }

    public final boolean Ia(String str, zm6 zm6Var) {
        if (zm6Var == null) {
            return false;
        }
        wv0.j jVar = new wv0.j();
        jVar.field_wxGroupId = str;
        jVar.field_groupId = zm6Var.f416225f;
        long j16 = zm6Var.f416224e;
        jVar.field_roomId = (int) j16;
        jVar.field_roomKey = 0L;
        jVar.field_routeId = 0;
        jVar.field_inviteUserName = zm6Var.f416229m;
        jVar.field_ilinkRoomId = j16;
        LinkedList linkedList = zm6Var.f416226g;
        jVar.field_memberCount = linkedList.size() > 0 ? linkedList.size() : 0;
        jVar.field_createTime = System.currentTimeMillis();
        if (e3.ma().x0(str) == null) {
            h83.b bVarMa = e3.ma();
            bVarMa.getClass();
            String str2 = jVar.field_wxGroupId;
            if (TextUtils.isEmpty(str2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "save. multiTalkInfo wxGroupId is empty!", null);
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "save. wxGroupId=%s, groupId=%s, roomId =%d, roomKey =%d, routeId =%d, inviteUser=%s,memberCount=%d,createTime=%d, ilinkroomid=%d", str2, jVar.field_groupId, Integer.valueOf(jVar.field_roomId), Long.valueOf(jVar.field_roomKey), Integer.valueOf(jVar.field_routeId), jVar.field_inviteUserName, Integer.valueOf(jVar.field_memberCount), Long.valueOf(jVar.field_createTime), Long.valueOf(jVar.field_ilinkRoomId));
            try {
                boolean zInsert = bVarMa.insert(jVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "insert ret " + zInsert + " for id=%s" + str2, null);
                return zInsert;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "save mulitalTalk failure!" + e16.toString(), null);
                return false;
            }
        }
        h83.b bVarMa2 = e3.ma();
        bVarMa2.getClass();
        String str3 = jVar.field_wxGroupId;
        if (TextUtils.isEmpty(str3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "update. multiTalkInfo wxGroupId is empty!", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "update. wxGroupId=%s, groupId=%s, roomId =%d, roomKey =%d, routeId =%d, inviteUser=%s,memberCount=%d,createTime=%d,state=%d,ilinkroomid=%d", str3, jVar.field_groupId, Integer.valueOf(jVar.field_roomId), Long.valueOf(jVar.field_roomKey), Integer.valueOf(jVar.field_routeId), jVar.field_inviteUserName, Integer.valueOf(jVar.field_memberCount), Long.valueOf(jVar.field_createTime), Integer.valueOf(jVar.field_state), Long.valueOf(jVar.field_ilinkRoomId));
        try {
            boolean zUpdate = bVarMa2.update(jVar, "wxGroupId");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "update ret " + zUpdate + " for id=%s" + str3, null);
            return zUpdate;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalk.storage.MultiTalkInfoStorage", "save mulitalTalk failure!" + e17.toString(), null);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c0 A[LOOP:1: B:23:0x00ba->B:25:0x00c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ka() {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.d2.Ka():void");
    }

    public void Ma(String str, zm6 zm6Var) {
        LinkedList linkedList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "showBanner  wxGroupId = %s", str);
        if (zm6Var != null && (linkedList = zm6Var.f416226g) != null && linkedList.size() > 0) {
            e3.ya().e(str);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                on6 on6Var = (on6) it.next();
                h83.c cVar = new h83.c();
                cVar.field_wxGroupId = str;
                cVar.field_inviteUserName = zm6Var.f416229m;
                cVar.field_memberUuid = 0L;
                cVar.field_userName = on6Var.f406691d.f405853d;
                int i16 = on6Var.f406692e;
                cVar.field_status = 20;
                if (i16 == 1) {
                    cVar.field_status = 10;
                }
                if (i16 == 2 || i16 == 3) {
                    cVar.field_status = 1;
                }
                if (!e3.ya().R0(cVar)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomListMsg", "save multiTalkMember failure! wxGroupId = %s,userName = %s,field_memberUuid = %d,multiTalkMember.field_inviteUserName = %s", str, on6Var.f406691d.f405853d, Long.valueOf(cVar.field_memberUuid), cVar.field_inviteUserName);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "save multiTalkMember success! wxGroupId = %s,userName = %s,field_memberUuid = %d,multiTalkMember.field_inviteUserName = %s, status=%d", str, on6Var.f406691d.f405853d, Long.valueOf(cVar.field_memberUuid), cVar.field_inviteUserName, Integer.valueOf(cVar.field_status));
            }
        }
        if (Ia(str, zm6Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "addwxGroupIdInMap:" + str, null);
            HashSet hashSet = this.f141107f;
            if (hashSet != null) {
                hashSet.add(str);
            } else {
                Ka();
                HashSet hashSet2 = this.f141107f;
                if (hashSet2 != null) {
                    hashSet2.add(str);
                }
            }
        }
        aa(str);
    }

    public void Na(String str, zm6 zm6Var) {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "updateBanner  wxGroupId = %s", str);
        wv0.j jVarX0 = e3.ma().x0(str);
        Object[] objArr = null;
        if (jVarX0 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "change,still show banner.", null);
            Ma(str, zm6Var);
            return;
        }
        if (jVarX0.field_ilinkRoomId != zm6Var.f416224e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "roomid has changed! now return!multiTalkInfo.field_roomId:" + jVarX0.field_roomId + "bannerinfo.roomid:" + zm6Var.f416224e, null);
            return;
        }
        LinkedList linkedList = zm6Var.f416226g;
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList2.add(((on6) it.next()).f406691d.f405853d);
        }
        int i17 = 2;
        String str2 = (String) rg0.j1.u().d().l(2, null);
        int i18 = 1;
        if (str2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "myUserName is null , go save delete all logic.", null);
            Ia(str, zm6Var);
        } else {
            LinkedList<h83.c> linkedListO0 = e3.ya().O0(str);
            LinkedList linkedList3 = new LinkedList();
            h83.c cVar = null;
            for (h83.c cVar2 : linkedListO0) {
                linkedList3.add(cVar2.field_userName);
                if (cVar2.field_userName.equals(str2)) {
                    cVar = cVar2;
                }
            }
            long j16 = 0;
            int i19 = 3;
            if (cVar == null || !linkedList2.contains(str2)) {
                i16 = 1;
            } else {
                Iterator it5 = linkedList.iterator();
                i16 = 1;
                while (it5.hasNext()) {
                    on6 on6Var = (on6) it5.next();
                    int i26 = on6Var.f406692e;
                    int i27 = (i26 == i17 || i26 == i19) ? 1 : i26 == 1 ? 10 : 20;
                    String str3 = on6Var.f406691d.f405853d;
                    if (str3 != null && str3.equals(str2) && on6Var.f406692e != cVar.field_status) {
                        h83.c cVar3 = new h83.c();
                        cVar3.field_wxGroupId = str;
                        cVar3.field_inviteUserName = zm6Var.f416229m;
                        cVar3.field_memberUuid = j16;
                        cVar3.field_userName = on6Var.f406691d.f405853d;
                        cVar3.field_status = i27;
                        if (!e3.ya().R0(cVar3)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomListMsg", "updateMultiTalkMembers update myself failure! wxGroupId = %s,userName = %s,field_memberUuid = %d,multiTalkMember.field_inviteUserName = %s", str, on6Var.f406691d.f405853d, Long.valueOf(cVar3.field_memberUuid), cVar3.field_inviteUserName);
                            i16 = 0;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "updateMultiTalkMembers update myself success! wxGroupId = %s,userName = %s,field_memberUuid = %d,multiTalkMember.field_inviteUserName = %s, status=%d", str, on6Var.f406691d.f405853d, Long.valueOf(cVar3.field_memberUuid), cVar3.field_inviteUserName, Integer.valueOf(cVar3.field_status));
                    }
                    i17 = 2;
                    j16 = 0;
                    i19 = 3;
                }
            }
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                on6 on6Var2 = (on6) it6.next();
                if (!linkedList3.contains(on6Var2.f406691d.f405853d)) {
                    h83.c cVar4 = new h83.c();
                    cVar4.field_wxGroupId = str;
                    cVar4.field_inviteUserName = zm6Var.f416229m;
                    cVar4.field_memberUuid = 0L;
                    cVar4.field_userName = on6Var2.f406691d.f405853d;
                    cVar4.field_status = 20;
                    int i28 = on6Var2.f406692e;
                    if (i28 == i18) {
                        cVar4.field_status = 10;
                    }
                    if (i28 == 2 || i28 == 3) {
                        cVar4.field_status = i18;
                    }
                    if (!e3.ya().R0(cVar4)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomListMsg", "updateMultiTalkMembers save multiTalkMember failure! wxGroupId = %s,userName = %s,field_memberUuid = %d,multiTalkMember.field_inviteUserName = %s", str, on6Var2.f406691d.f405853d, Long.valueOf(cVar4.field_memberUuid), cVar4.field_inviteUserName);
                        i16 = 0;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "updateMultiTalkMembers save multiTalkMember success! wxGroupId = %s,userName = %s,field_memberUuid = %d,multiTalkMember.field_inviteUserName = %s, status=%d", str, on6Var2.f406691d.f405853d, Long.valueOf(cVar4.field_memberUuid), cVar4.field_inviteUserName, Integer.valueOf(cVar4.field_status));
                }
                i18 = 1;
            }
            Iterator it7 = linkedList3.iterator();
            i18 = i16;
            while (it7.hasNext()) {
                String str4 = (String) it7.next();
                if (!linkedList2.contains(str4)) {
                    if (e3.ya().x0(str, str4)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "updateMultiTalkMembers delete success for wxGroupId = " + str + ", username = " + str4, null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomListMsg", "updateMultiTalkMembers delete fail for wxGroupId = " + str + ", username = " + str4, null);
                        i18 = 0;
                    }
                }
            }
            objArr = null;
        }
        if (i18 == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomListMsg", "update multiTalkMember failure!", objArr);
        } else {
            aa(str);
        }
    }

    public final void aa(String str) {
        Iterator it = ((ArrayList) this.f141106e).iterator();
        while (it.hasNext()) {
            this.f141105d.post(new c2(this, (x) it.next(), str));
        }
    }

    public void da(String str) {
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomListMsg", "cleanBanner failure ! wxGroupId is null or empty!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "cleanBanner  wxGroupId = %s", str);
        e(str);
        e3.ya().e(str);
        aa(str);
    }

    public boolean e(String str) {
        if (this.f141107f != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "removewxGroupIdInMap:" + str, null);
            this.f141107f.remove(str);
        } else {
            Ka();
        }
        return e3.ma().e(str);
    }

    public boolean fa(String str) {
        wv0.j jVarX0 = e3.ma().x0(str);
        if (jVarX0 == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "enterMultiTalk, roomid:" + jVarX0.field_roomId + " ilinkroomid:" + jVarX0.field_ilinkRoomId + " wxgroupid:" + str + " wifigateway:" + v2protocal.y(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "enterMultiTalk:groupid:%s", jVarX0.field_groupId);
        i4 i4Var = i4.INSTANCE;
        i4Var.L((long) x8.q1((Integer) rg0.j1.u().f345454a.a(1)), nt0.w1.s());
        e3.sa().O(str, 2);
        String str2 = jVarX0.field_groupId;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve:  enter newMultiTalkJoinRoom. %s, %s", str2, str);
        i4Var.H(new com.tencent.mm.plugin.multitalk.ilinkservice.d2(i4Var, str, str2));
        return true;
    }

    public void ga(String str) {
        LinkedList linkedList = this.f141108g;
        if (linkedList != null) {
            if (linkedList.contains(str)) {
                return;
            }
            this.f141108g.add(str);
        } else {
            LinkedList linkedList2 = new LinkedList();
            this.f141108g = linkedList2;
            if (linkedList2.contains(str)) {
                return;
            }
            this.f141108g.add(str);
        }
    }

    public List ma(String str) {
        LinkedList linkedListO0 = e3.ya().O0(str);
        LinkedList linkedList = new LinkedList();
        Iterator it = linkedListO0.iterator();
        while (it.hasNext()) {
            linkedList.add(((h83.c) it.next()).field_userName);
        }
        return linkedList;
    }

    public LinkedList sa() {
        if (this.f141109h == null) {
            this.f141109h = new LinkedList();
        }
        return this.f141109h;
    }

    public boolean ya(String str) {
        String str2;
        wv0.j jVarX0 = e3.ma().x0(str);
        if (jVarX0 == null || (str2 = jVarX0.field_wxGroupId) == null || !str2.equals(str)) {
            return false;
        }
        if (System.currentTimeMillis() - jVarX0.field_createTime <= 21600000) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomListMsg", "wxGroupId:" + str + ",is out of time 6 hours..", null);
        da(str);
        return false;
    }
}
