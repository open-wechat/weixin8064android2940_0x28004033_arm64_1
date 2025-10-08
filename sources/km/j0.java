package km;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.util.Pair;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyGroupTodoEvent;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.i1;
import dl.ql;
import h21.b5;
import h21.m3;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.kc;
import nt0.s1;
import nt0.w1;
import r53.i3;
import rg0.j1;
import v55.s0;
import wq4.gh5;

/* loaded from: classes7.dex */
public abstract class j0 {
    public static Pair a(i8 i8Var, rn0.q qVar) {
        String str;
        if (i8Var == null) {
            m2.e("MicroMsg.roomTodo.RoomTodoHelp", "msginfo is null", null);
            return new Pair(Boolean.FALSE, "");
        }
        if (qVar == null) {
            m2.e("MicroMsg.roomTodo.RoomTodoHelp", "content is null", null);
            return new Pair(Boolean.FALSE, "");
        }
        long createTime = i8Var.getCreateTime();
        rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
        if (x8.K0(aVar.f347180t)) {
            str = "related_msgid_" + i8Var.P0();
        } else {
            str = aVar.f347180t;
        }
        rm.c cVarG0 = ((nm.j) n0.c(nm.j.class)).fa().G0(i8Var.V0(), str);
        if (cVarG0 != null) {
            m2.e("MicroMsg.roomTodo.RoomTodoHelp", "addTodoAppBrandImpl %s(%s) exist", str, Integer.valueOf(cVarG0.field_state));
            if (cVarG0.field_state != 2) {
                return new Pair(Boolean.TRUE, cVarG0.field_todoid);
            }
            m2.j("MicroMsg.roomTodo.RoomTodoHelp", "addTodoAppBrandImpl delete %s", Boolean.valueOf(((nm.j) n0.c(nm.j.class)).fa().x0(cVarG0)));
        }
        rm.c cVar = new rm.c();
        cVar.field_todoid = str;
        cVar.field_roomname = i8Var.V0();
        cVar.field_username = qVar.f347430g2;
        cVar.field_path = qVar.f347426f2;
        cVar.field_createtime = createTime;
        cVar.field_updatetime = createTime;
        cVar.field_custominfo = "";
        String str2 = qVar.f347423f;
        if (x8.K0(str2)) {
            b5 b5VarDa = ((m3) ((z4) n0.c(z4.class))).da(qVar.f347430g2);
            if (b5VarDa != null && !x8.K0(b5VarDa.field_nickname)) {
                str2 = b5VarDa.field_nickname;
            }
        }
        cVar.field_title = str2;
        cVar.field_creator = s0.c(i8Var);
        cVar.field_manager = w1.s();
        cVar.field_nreply = 0;
        cVar.field_related_msgids = i8Var.P0() + "";
        cVar.field_shareKey = qVar.f347450l2;
        cVar.field_shareName = i8Var.V0();
        boolean zInsert = ((nm.j) n0.c(nm.j.class)).fa().insert(cVar);
        m2.j("MicroMsg.roomTodo.RoomTodoHelp", "addTodoBySendSuccess todoId:%s result:%s", cVar.field_todoid, Boolean.valueOf(zInsert));
        if (zInsert) {
            i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(i8Var.V0(), i8Var.P0());
            i8VarH2.q3(cVar.field_todoid);
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarH2.getMsgId(), i8VarH2, true);
            NotifyGroupTodoEvent notifyGroupTodoEvent = new NotifyGroupTodoEvent();
            ql qlVar = notifyGroupTodoEvent.f51891g;
            qlVar.f213924a = 0;
            qlVar.f213926c = cVar.field_todoid;
            qlVar.f213925b = i8Var.V0();
            notifyGroupTodoEvent.b(Looper.getMainLooper());
        }
        return new Pair(Boolean.valueOf(zInsert), cVar.field_todoid);
    }

    public static gh5 b(rm.c cVar) {
        gh5 gh5Var = new gh5();
        gh5Var.f399917d = cVar.field_todoid;
        gh5Var.f399918e = cVar.field_username;
        gh5Var.f399919f = cVar.field_path;
        gh5Var.f399920g = (int) (cVar.field_createtime / 1000);
        gh5Var.f399922i = cVar.field_title;
        gh5Var.f399923m = cVar.field_creator;
        gh5Var.f399924n = cVar.D0();
        gh5Var.f399925o = cVar.field_manager;
        gh5Var.f399921h = com.tencent.mm.protobuf.g.c(cVar.field_custominfo);
        gh5Var.f399926p = cVar.field_shareKey;
        gh5Var.f399927q = cVar.field_shareName;
        return gh5Var;
    }

    public static String c(i8 i8Var) {
        if (i8Var == null) {
            return "";
        }
        if (i8Var.B2()) {
            return "roomannouncement@app.origin";
        }
        rn0.q qVarU = rn0.q.u(i8Var.j());
        if (qVarU == null) {
            m2.e("MicroMsg.roomTodo.RoomTodoHelp", "getAppUsernameFromMsginfo content is null", null);
            return "";
        }
        if (((rn0.a) qVarU.x(rn0.a.class)) != null) {
            return qVarU.f347430g2;
        }
        m2.e("MicroMsg.roomTodo.RoomTodoHelp", "getAppUsernameFromMsginfo appContentAppBrandPiece is null", null);
        return "";
    }

    public static void d(Context context, String str, boolean z16) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.roomTodo.RoomTodoHelp", "gotoRoomCard roomname is null", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("RoomInfo_Id", str);
        intent.putExtra("room_notice", s1.d(str));
        intent.putExtra("room_notice_xml", s1.g(str));
        intent.putExtra("room_notice_publish_time", s1.f(str));
        intent.putExtra("room_notice_editor", s1.e(str));
        intent.putExtra("from_scene", z16 ? 4 : 3);
        e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 != null) {
            intent.putExtra("Is_RoomOwner", e2VarG0.field_roomowner.equals(w1.s()));
            intent.putExtra("Is_RoomManager", e2VarG0.O0(w1.s()));
        }
        intent.putExtra("room_member_count", e2VarG0.field_memberCount);
        if (z16) {
            intent.setFlags(268435456);
        }
        ((com.tencent.mm.plugin.announcement.w) ((b11.e) n0.c(b11.e.class))).ga(context, intent);
    }

    public static boolean e(rm.c cVar) {
        return (cVar == null || cVar.field_state == 2) ? false : true;
    }

    public static String f(gh5 gh5Var) {
        if (gh5Var == null) {
            return "";
        }
        return "RoomToolsTodo{TodoId='" + gh5Var.f399917d + "', Username='" + gh5Var.f399918e + "', Path='" + gh5Var.f399919f + "', Time=" + gh5Var.f399920g + ", CustomInfo=" + gh5Var.f399921h + ", Title='" + x8.G1(gh5Var.f399922i) + "', Creator='" + gh5Var.f399923m + "', RelatedMsgId=" + gh5Var.f399924n + ", Manager='" + gh5Var.f399925o + "'}";
    }

    public static Pair g(long j16, String str) {
        boolean zUpdate;
        i8 i8VarCh = sn0.g0.ch(str, j16);
        if (x8.K0(i8VarCh.a2())) {
            return new Pair(Boolean.FALSE, "");
        }
        rm.c cVarG0 = ((nm.j) n0.c(nm.j.class)).fa().G0(i8VarCh.V0(), i8VarCh.a2());
        if (cVarG0 == null) {
            return new Pair(Boolean.FALSE, i8VarCh.a2());
        }
        long jP0 = i8VarCh.P0();
        ArrayList arrayList = (ArrayList) cVarG0.S;
        if (arrayList.contains(Long.valueOf(jP0))) {
            arrayList.remove(Long.valueOf(jP0));
            StringBuilder sb6 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb6.append(((Long) it.next()).longValue());
                sb6.append(",");
            }
            if (sb6.length() - 1 >= 0) {
                sb6.deleteCharAt(sb6.length() - 1);
            }
            cVarG0.field_related_msgids = sb6.toString();
        }
        if (arrayList.size() == 0) {
            zUpdate = ((nm.j) n0.c(nm.j.class)).fa().x0(cVarG0);
            NotifyGroupTodoEvent notifyGroupTodoEvent = new NotifyGroupTodoEvent();
            ql qlVar = notifyGroupTodoEvent.f51891g;
            qlVar.f213924a = 1;
            qlVar.f213925b = cVarG0.field_roomname;
            qlVar.f213926c = cVarG0.field_todoid;
            if (zUpdate) {
                notifyGroupTodoEvent.b(Looper.getMainLooper());
            }
            m2.j("MicroMsg.roomTodo.RoomTodoHelp", "recallTodoByRevokeMsg delete result:%s", Boolean.valueOf(zUpdate));
        } else {
            rm.e eVarFa = ((nm.j) n0.c(nm.j.class)).fa();
            eVarFa.getClass();
            zUpdate = eVarFa.update(cVarG0.systemRowid, cVarG0);
            m2.j("MicroMsg.roomTodo.RoomTodoHelp", "recallTodoByRevokeMsg updateGroupTodo result:%s", Boolean.valueOf(zUpdate));
        }
        if (zUpdate) {
            i8VarCh.q3("");
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarCh.getMsgId(), i8VarCh, true);
        }
        return new Pair(Boolean.TRUE, i8VarCh.a2());
    }

    public static void h(Context context, String str, String str2, String str3, boolean z16, int i16, int i17, int i18, i0 i0Var) {
        i1 i1Var = new i1(context, 1, true);
        if (z16) {
            i1Var.q(context.getString(R.string.aym), 17, is4.a.b(context, 14));
        } else {
            i1Var.q(context.getString(R.string.ayl), 17, is4.a.b(context, 14));
        }
        i1Var.Q1 = true;
        i1Var.f198461i = new f0(z16, context);
        i1Var.f198469q = new g0(i0Var, z16, i16, str, i17, i18, str2, str3);
        i1Var.f198453d = new h0(i16, str, i17, z16, i18, str2, str3);
        i1Var.u();
    }

    public static boolean i(rm.c cVar) {
        cVar.field_state = 2;
        cVar.field_updatetime = kc.c();
        rm.e eVarFa = ((nm.j) n0.c(nm.j.class)).fa();
        eVarFa.getClass();
        return eVarFa.update(cVar.systemRowid, cVar);
    }

    public static boolean j(rm.c cVar) {
        cVar.field_state = 1;
        cVar.field_updatetime = kc.c();
        rm.e eVarFa = ((nm.j) n0.c(nm.j.class)).fa();
        eVarFa.getClass();
        return eVarFa.update(cVar.systemRowid, cVar);
    }
}
