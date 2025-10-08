package com.tencent.mm.storage;

import android.database.Cursor;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class f2 extends ht4.l0 implements nt0.n7 {

    /* renamed from: e */
    public static final String[] f183384e = {ht4.l0.getCreateSQLs(e2.V1, "chatroom")};

    /* renamed from: f */
    public static final String[] f183385f = {"CREATE INDEX IF NOT EXISTS serverChatRoomUserIndex ON chatroom ( chatroomname )"};

    /* renamed from: d */
    public final ht4.i0 f183386d;

    public f2(ht4.i0 i0Var) {
        super(i0Var, e2.V1, "chatroom", f183385f);
        this.f183386d = i0Var;
    }

    public e2 G0(String str) {
        e2 e2Var = new e2();
        e2Var.field_chatroomname = str;
        if (super.get(e2Var, "chatroomname")) {
            return e2Var;
        }
        return null;
    }

    public String O0(String str) {
        e2 e2Var;
        nh5.a.g(null, str.length() > 0);
        StringBuilder sb6 = new StringBuilder("select displayname from chatroom where chatroomname='");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("'");
        Cursor cursorA = this.f183386d.a(sb6.toString(), null, 2);
        if (cursorA.moveToFirst()) {
            e2Var = new e2();
            e2Var.convertFrom(cursorA);
        } else {
            e2Var = null;
        }
        cursorA.close();
        if (e2Var == null) {
            return null;
        }
        return e2Var.field_displayname;
    }

    public String R0(String str) {
        e2 e2Var;
        nh5.a.g(null, str.length() > 0);
        StringBuilder sb6 = new StringBuilder("select memberlist from chatroom where chatroomname='");
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("'");
        Cursor cursorA = this.f183386d.a(sb6.toString(), null, 2);
        if (cursorA.moveToFirst()) {
            e2Var = new e2();
            e2Var.convertFrom(cursorA);
        } else {
            e2Var = null;
        }
        cursorA.close();
        if (e2Var == null) {
            return null;
        }
        return e2Var.field_memberlist;
    }

    public int S0(String str) {
        ht4.i0 i0Var = this.f183386d;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            StringBuilder sb6 = new StringBuilder("select memberCount from chatroom where chatroomname='");
            com.tencent.mm.sdk.platformtools.x8.n(str);
            sb6.append(str);
            sb6.append("'");
            e2 e2Var = null;
            Cursor cursorA = i0Var.a(sb6.toString(), null, 2);
            if (cursorA.moveToFirst()) {
                e2Var = new e2();
                e2Var.convertFrom(cursorA);
            }
            cursorA.close();
            if (e2Var == null) {
                return 0;
            }
            if (e2Var.field_memberCount < 0) {
                String strR0 = R0(str);
                int length = (strR0 != null ? strR0.split(";") : new String[0]).length;
                e2Var.field_memberCount = length;
                StringBuilder sb7 = new StringBuilder("update chatroom set memberCount = ");
                sb7.append(length);
                sb7.append(" where chatroomname = '");
                com.tencent.mm.sdk.platformtools.x8.n(str);
                sb7.append(str);
                sb7.append("'");
                i0Var.i("chatroom", sb7.toString());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomStorage", "[getMemberCount] init field_memberCount! username:%s count:%s", str, Integer.valueOf(length));
            }
            return e2Var.field_memberCount;
        } finally {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomStorage", "[getMemberCount] cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    public List d1(String str) {
        String strR0 = R0(str);
        if (strR0 == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        if (!strR0.equals("")) {
            for (String str2 : strR0.split(";")) {
                linkedList.add(str2);
            }
        }
        return linkedList;
    }

    public List e1(int i16) {
        lt4.i0 i0Var = gl.v1.M;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(gl.v1.P);
        lt4.i iVarD = gl.v1.R.j(nt0.w1.s()).d(gl.v1.T.x(Integer.valueOf(i16)));
        lt4.d0 d0VarG = gl.v1.M.g(linkedList);
        d0VarG.f300465d = iVarD;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        List listK = d0VarG.a().k(this.f183386d, gl.v1.class);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listK).iterator();
        while (it.hasNext()) {
            arrayList.add(((gl.v1) it.next()).field_chatroomname);
        }
        return arrayList;
    }

    public e2 g1(String str) {
        e2 e2Var = new e2();
        e2Var.field_chatroomname = str;
        super.get(e2Var, "chatroomname");
        return e2Var;
    }

    @Override // ht4.l0
    /* renamed from: m1 */
    public boolean replace(e2 e2Var, boolean z16) {
        e2 e2Var2 = null;
        if (e2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatroomStorage", "replace error(item == null)", null);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(e2Var.field_chatroomname)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatroomStorage", "replace error,item.field_chatroomname is null", null);
            return false;
        }
        StringBuilder sb6 = new StringBuilder("select rowid,chatroomname from chatroom where chatroomname='");
        String str = e2Var.field_chatroomname;
        com.tencent.mm.sdk.platformtools.x8.n(str);
        sb6.append(str);
        sb6.append("'");
        Cursor cursorA = this.f183386d.a(sb6.toString(), null, 2);
        if (cursorA.moveToFirst()) {
            e2Var2 = new e2();
            e2Var2.convertFrom(cursorA);
        }
        cursorA.close();
        if (e2Var2 == null) {
            return insertNotify(e2Var, z16);
        }
        long j16 = e2Var2.systemRowid;
        e2Var.systemRowid = j16;
        return update(j16, e2Var, z16);
    }

    @Override // ht4.l0
    public boolean replace(ht4.f0 f0Var) {
        e2 e2Var = (e2) f0Var;
        if (replace(e2Var, true)) {
            doNotify(e2Var.field_chatroomname, 4, e2Var);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatroomStorage", "replace error", null);
        return false;
    }

    public boolean x0(String str) {
        nh5.a.g(null, str.length() > 0);
        if (this.f183386d.delete("chatroom", "chatroomname=?", new String[]{str}) == 0) {
            return false;
        }
        doNotify(str, 5, str);
        return true;
    }
}
