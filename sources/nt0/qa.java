package nt0;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class qa {

    /* renamed from: a, reason: collision with root package name */
    public final ht4.i0 f314433a;

    public qa(ht4.i0 i0Var, com.tencent.mm.storage.o7 o7Var) {
        this.f314433a = i0Var;
    }

    public Cursor a(String str, List list, String str2) {
        String str3;
        String str4 = (str2 == null || str2.length() <= 0) ? " " : " and rconversation.username = rcontact.username ";
        StringBuilder sb6 = new StringBuilder("select 1,unReadCount, status, isSend, conversationTime, rconversation.username, content, rconversation.msgType, rconversation.flag, rcontact.nickname from rconversation,rcontact  where rconversation.username = rcontact.username");
        sb6.append(str4);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str5 = "";
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        String string = sb6.toString();
        if (list == null || list.size() <= 0) {
            str3 = "";
        } else {
            Iterator it = list.iterator();
            str3 = "";
            while (it.hasNext()) {
                str3 = str3 + " and rconversation.username != '" + ((String) it.next()) + "'";
            }
        }
        String string2 = string + str3;
        ht4.i0 i0Var = this.f314433a;
        if (str2 != null && str2.length() > 0) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string2);
            ArrayList arrayList = new ArrayList();
            ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
            Cursor cursorA = i0Var.a("select username from rcontact where (username like '%" + str2 + "%' or nickname like '%" + str2 + "%' or alias like '%" + str2 + "%' or pyInitial like '%" + str2 + "%' or quanPin like '%" + str2 + "%' or conRemark like '%" + str2 + "%' )and username not like '%@%' and type & 32=0 ", null, 2);
            while (cursorA.moveToNext()) {
                String string3 = cursorA.getString(cursorA.getColumnIndex(gl.d4.COL_USERNAME));
                if (!string3.endsWith("@chatroom")) {
                    arrayList.add(string3);
                }
            }
            cursorA.close();
            if (arrayList.size() != 0) {
                StringBuffer stringBuffer = new StringBuffer(" ( rconversation.username in ( select chatroomname from chatroom where ");
                stringBuffer.append("memberlist like '%" + str2 + "%'");
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    stringBuffer.append(" or memberlist like '%" + ((String) it5.next()) + "%'");
                }
                stringBuffer.append("))");
                str5 = "" + stringBuffer.toString() + " or ";
            }
            sb7.append(" and ( rconversation.username like '%" + str2 + "%' or " + str5 + "rconversation.content like '%" + str2 + "%' or rcontact.nickname like '%" + str2 + "%' or rcontact.alias like '%" + str2 + "%' or rcontact.pyInitial like '%" + str2 + "%' or rcontact.quanPin like '%" + str2 + "%' or rcontact.conRemark like '%" + str2 + "%'  ) ");
            string2 = sb7.toString();
        }
        return i0Var.j(((string2 + " order by ") + "rconversation.username like '%@chatroom' asc, ") + "flag desc, conversationTime desc", null);
    }
}
