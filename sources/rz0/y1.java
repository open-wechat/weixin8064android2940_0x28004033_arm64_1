package rz0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.t6;
import com.tencent.mm.storage.u6;
import java.util.ArrayList;
import java.util.List;
import r53.i3;

/* loaded from: classes7.dex */
public abstract class y1 {
    public static w0 a(String str, String str2) {
        String str3 = "SELECT *,rowid FROM OldAccountFriend  WHERE encryptUsername = " + xu4.a0.q(str2) + " AND oldUsername = " + xu4.a0.q(str);
        m2.j("MicroMsg.RecoverFriendLogic", "get old acct friend, sql %s", str3);
        Cursor cursorRawQuery = ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).aa().rawQuery(str3, new String[0]);
        if (cursorRawQuery == null) {
            return null;
        }
        try {
            if (!cursorRawQuery.moveToFirst()) {
                return null;
            }
            w0 w0Var = new w0();
            w0Var.convertFrom(cursorRawQuery);
            return w0Var;
        } finally {
            cursorRawQuery.close();
        }
    }

    public static List b(String str, int i16) {
        String str2;
        if (i16 > 0) {
            str2 = "SELECT *,rowid FROM OldAccountFriend  WHERE showHead = " + i16 + " AND oldUsername = " + xu4.a0.q(str) + " ORDER BY pinyinName";
        } else {
            str2 = "SELECT *,rowid FROM OldAccountFriend  WHERE oldUsername = " + xu4.a0.q(str) + " ORDER BY showHead,pinyinName";
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).aa().rawQuery(str2, new String[0]);
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                try {
                    w0 w0Var = new w0();
                    w0Var.convertFrom(cursorRawQuery);
                    t6 t6VarS0 = ((u6) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ya()).S0(w0Var.field_encryptUsername);
                    if (t6VarS0 == null || !w0Var.field_encryptUsername.equals(t6VarS0.field_talker)) {
                        arrayList.add(new x1(w0Var));
                    } else {
                        arrayList.add(new x1(w0Var, t6VarS0));
                    }
                } finally {
                    cursorRawQuery.close();
                }
            }
        }
        m2.j("MicroMsg.RecoverFriendLogic", "get recover friend, sql %s, get %d data", str2, Integer.valueOf(arrayList.size()));
        return arrayList;
    }

    public static void c(String str, int i16) {
        if (x8.K0(str)) {
            return;
        }
        String str2 = "SELECT *,rowid FROM OldAccountFriend  WHERE encryptUsername = " + xu4.a0.q(str);
        m2.j("MicroMsg.RecoverFriendLogic", "update old acct friend add state, sql %s", str2);
        Cursor cursorRawQuery = ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).aa().rawQuery(str2, new String[0]);
        if (cursorRawQuery != null) {
            try {
                if (cursorRawQuery.moveToFirst()) {
                    w0 w0Var = new w0();
                    w0Var.convertFrom(cursorRawQuery);
                    w0Var.field_addState = i16;
                    ((t1) ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).aa()).replace(w0Var);
                }
            } finally {
                cursorRawQuery.close();
            }
        }
    }
}
