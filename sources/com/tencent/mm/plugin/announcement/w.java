package com.tencent.mm.plugin.announcement;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import gl.x1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import nt0.w1;
import rg0.j1;
import vz1.d2;
import vz1.o1;
import wq4.tl0;
import wq4.zk0;

@cv4.b
/* loaded from: classes7.dex */
public class w extends bv4.w implements b11.e {
    public static void aa(long j16) {
        r rVar = r.f70369e;
        ht4.i0 i0VarL2 = rVar.L2();
        lt4.d0 d0VarI = x1.f253458i.i();
        d0VarI.f300465d = x1.f253459m.i(Long.valueOf(j16));
        d0VarI.f300464c = "MicroMsg.SDK.BaseChatroomNoticeAttachIndex";
        ArrayList arrayList = (ArrayList) d0VarI.a().k(i0VarL2, x1.class);
        m2.j("MicroMsg.PluginAnnouncement", "del msg. msgId%d, index size:%d", Long.valueOf(j16), Integer.valueOf(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            x1 x1Var = (x1) it.next();
            new it4.b(x1Var, null, null, "MicroMsg.SDK.BaseChatroomNoticeAttachIndex").a(rVar.L2());
            String str = x1Var.field_dataId;
            lt4.d0 d0VarI2 = x1.f253458i.i();
            d0VarI2.f300465d = x1.f253460n.j(str);
            d0VarI2.f300464c = "MicroMsg.SDK.BaseChatroomNoticeAttachIndex";
            if (((ArrayList) d0VarI2.a().k(i0VarL2, x1.class)).size() < 1) {
                w6.h(x1Var.field_dataPath);
                w6.h(x1Var.field_thumbPath);
                m2.j("MicroMsg.PluginAnnouncement", "del attach:%s, dataPath:%s, thumbPath:%s", x1Var.field_dataId, x1Var.field_dataPath, x1Var.field_thumbPath);
            }
        }
    }

    public String[] da(i8 i8Var, String str) {
        LinkedList linkedList;
        d2 d2VarA = o1.A(str.replaceAll("group_notice_item", "favitem"), 18);
        ArrayList arrayList = new ArrayList();
        tl0 tl0Var = d2VarA.field_favProto;
        if (tl0Var != null && (linkedList = tl0Var.f410838f) != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                zk0 zk0Var = (zk0) it.next();
                if (!x8.K0(zk0Var.f416085h)) {
                    arrayList.add(pp1.b.e(zk0Var));
                }
                if (!x8.K0(zk0Var.f416107s)) {
                    arrayList.add(pp1.b.c(zk0Var));
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public void fa(Context context, String str, String str2, boolean z16) {
        e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str);
        boolean zEquals = x8.K0(e2VarG0.field_roomowner) ? false : e2VarG0.field_roomowner.equals(w1.s());
        boolean zO0 = e2VarG0.O0(w1.s());
        Intent intent = new Intent();
        intent.putExtra("RoomInfo_Id", str);
        Map mapC = da.c(str2, "msg", null);
        intent.putExtra("room_notice", (String) mapC.get(".msg.appmsg.textannouncement"));
        intent.putExtra("room_notice_xml", (String) mapC.get(".msg.appmsg.announcement"));
        Map mapC2 = da.c((String) mapC.get(".msg.appmsg.announcement"), "group_notice_item", null);
        if (mapC2 != null) {
            intent.putExtra("room_notice_publish_time", x8.U((String) mapC2.get(".group_notice_item.edittime"), 0L));
        }
        intent.putExtra("room_notice_editor", (String) mapC.get(".msg.fromusername"));
        intent.putExtra("from_scene", 5);
        intent.putExtra("Is_RoomOwner", zEquals);
        intent.putExtra("Is_RoomManager", zO0);
        intent.putExtra("room_member_count", e2VarG0.field_memberCount);
        intent.putExtra("room_notice_reedit", z16);
        ga(context, intent);
    }

    public void ga(Context context, Intent intent) {
        intent.setClass(context, ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_chatroom_announcement_richtext_switch, 1) == 1 ? ChatroomNoticeUI.class : RoomCardUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/announcement/PluginAnnouncement", "startActivity", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/announcement/PluginAnnouncement", "startActivity", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
