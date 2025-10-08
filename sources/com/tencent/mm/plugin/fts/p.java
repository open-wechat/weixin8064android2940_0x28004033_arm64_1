package com.tencent.mm.plugin.fts;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.List;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class p implements es2.v {
    public d3 a(String str) {
        d3 d3VarL = ((u1) ((i3) j1.s(i3.class))).fa().L(str);
        if (d3VarL == null) {
            d3VarL = new d3();
            Cursor cursorD = d("SELECT ROWID, username, alias, conRemark, nickname, verifyFlag, type, lvbuff, contactLabelIds FROM rcontact WHERE username = ? AND deleteFlag=0;", new String[]{str}, 2);
            if (cursorD.moveToNext()) {
                d3VarL.f61774x2 = cursorD.getLong(0);
                d3VarL.c2(cursorD.getString(1));
                d3VarL.u1(cursorD.getString(2));
                d3VarL.y1(cursorD.getString(3));
                d3VarL.U1(cursorD.getString(4));
                d3VarL.e2(cursorD.getInt(5));
                d3VarL.l3(cursorD.getInt(6));
                d3VarL.T1(cursorD.getBlob(7));
                d3VarL.H1(cursorD.getString(8));
                d3VarL.K1(0);
            }
            cursorD.close();
        }
        return d3VarL;
    }

    public long b(String str) {
        Cursor cursorD = d("SELECT conversationTime FROM rconversation WHERE username=?;", new String[]{str}, 2);
        long j16 = (cursorD == null || !cursorD.moveToFirst()) ? 0L : cursorD.getLong(0);
        if (cursorD != null) {
            cursorD.close();
        }
        return j16;
    }

    public List c(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.endsWith("\u0000")) {
            str = str.substring(0, str.length() - 1);
        }
        if (str.length() == 0) {
            return arrayList;
        }
        Cursor cursorD = d(String.format("SELECT labelName FROM ContactLabel WHERE labelID IN (%s);", str), null, 2);
        while (cursorD.moveToNext()) {
            arrayList.add(cursorD.getString(0));
        }
        cursorD.close();
        return arrayList;
    }

    public Cursor d(String str, String[] strArr, int i16) {
        j1.i();
        return j1.u().f345459f.a(str, strArr, i16);
    }
}
