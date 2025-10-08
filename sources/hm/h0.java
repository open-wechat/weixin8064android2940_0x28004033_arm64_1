package hm;

import android.database.Cursor;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.autogen.events.NotifyGroupTodoEvent;
import com.tencent.mm.autogen.mmdata.rpt.RoomTodoShareStruct;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import dl.ql;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.b2;
import r53.i3;
import r53.r3;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class h0 extends bv4.w implements r3 {
    public void aa(String str, long j16) {
        boolean zI;
        Cursor cursorL;
        boolean zI2;
        i8 i8VarCh = sn0.g0.ch(str, j16);
        if (i8VarCh != null && i8VarCh.getMsgId() == j16) {
            if (x8.K0(i8VarCh.a2())) {
                return;
            }
            String strA2 = i8VarCh.a2();
            rm.c cVarG0 = ((nm.j) n0.c(nm.j.class)).fa().G0(str, strA2);
            if (cVarG0 != null) {
                zI2 = km.j0.i(cVarG0);
                Iterator it = ((ArrayList) cVarG0.S).iterator();
                while (it.hasNext()) {
                    i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(str, ((Long) it.next()).longValue());
                    i8VarH2.q3("");
                    ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarH2.getMsgId(), i8VarH2, true);
                }
                NotifyGroupTodoEvent notifyGroupTodoEvent = new NotifyGroupTodoEvent();
                ql qlVar = notifyGroupTodoEvent.f51891g;
                qlVar.f213924a = 1;
                qlVar.f213926c = strA2;
                qlVar.f213925b = str;
                notifyGroupTodoEvent.b(Looper.getMainLooper());
            } else {
                zI2 = false;
            }
            Object[] objArr = new Object[2];
            objArr[0] = cVarG0 != null ? cVarG0.field_todoid : "null";
            objArr[1] = Boolean.valueOf(zI2);
            m2.j("MicroMsg.roomTodo.RoomTodoService", "deleteChatroomInfoTodo delete(%s) result:%s", objArr);
            return;
        }
        rm.e eVarFa = ((nm.j) n0.c(nm.j.class)).fa();
        eVarFa.getClass();
        if (!x8.K0(str) && (cursorL = eVarFa.f346924d.l("GroupTodo", rm.c.T.f264827c, "roomname=? and username=? and state!=?", new String[]{str, "roomannouncement@app.origin", "2"}, null, null, null)) != null) {
            try {
                ArrayList arrayList = new ArrayList();
                while (cursorL.moveToNext()) {
                    rm.c cVar = new rm.c();
                    cVar.convertFrom(cursorL);
                    arrayList.add(cVar);
                }
                cVar = arrayList.size() != 0 ? (rm.c) arrayList.get(0) : null;
            } finally {
                cursorL.close();
            }
        }
        if (cVar != null) {
            zI = km.j0.i(cVar);
            NotifyGroupTodoEvent notifyGroupTodoEvent2 = new NotifyGroupTodoEvent();
            ql qlVar2 = notifyGroupTodoEvent2.f51891g;
            qlVar2.f213924a = 1;
            qlVar2.f213926c = cVar.field_todoid;
            qlVar2.f213925b = str;
            notifyGroupTodoEvent2.b(Looper.getMainLooper());
        } else {
            zI = false;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = cVar != null ? cVar.field_todoid : "null";
        objArr2[1] = str;
        objArr2[2] = Boolean.valueOf(zI);
        m2.j("MicroMsg.roomTodo.RoomTodoService", "deleteChatroomAtAllTodo delete(%s) roomname:%s result:%s", objArr2);
    }

    public void da(String str, int i16, int i17, int i18) {
        i8 i8VarCh;
        j1.i();
        long j16 = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true).F1;
        if (j16 == 0 || (i8VarCh = sn0.g0.ch(str, j16)) == null || x8.K0(i8VarCh.a2())) {
            return;
        }
        km.k0.b(str, i16, i17, i18, i8VarCh.a2(), "roomannouncement@app.origin");
    }

    public void fa(String str, String str2, String str3, int i16, int i17, int i18) {
        if (d3.A4(str) && b2.T(str)) {
            int i19 = b2.R(str) ? 2 : 1;
            RoomTodoShareStruct roomTodoShareStruct = new RoomTodoShareStruct();
            roomTodoShareStruct.f57187d = roomTodoShareStruct.b("roomid", str, true);
            roomTodoShareStruct.f57188e = i19;
            roomTodoShareStruct.f57189f = roomTodoShareStruct.b("appid", str2, true);
            roomTodoShareStruct.f57190g = roomTodoShareStruct.b("appname", str3, true);
            roomTodoShareStruct.f57191h = i16;
            roomTodoShareStruct.f57192i = i17;
            roomTodoShareStruct.f57193j = i18;
            roomTodoShareStruct.k();
        }
    }
}
