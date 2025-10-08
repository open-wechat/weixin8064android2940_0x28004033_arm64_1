package hw;

import android.database.Cursor;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import iw.i;
import java.util.Map;
import nt0.s1;
import nt0.w1;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class a extends w implements i {
    public int aa(String str) {
        if (x8.K0(str)) {
            return 0;
        }
        return s1.o(str);
    }

    public boolean da(String str) {
        e2 e2Var;
        Map map = s1.f314448a;
        f2 f2VarA = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
        f2VarA.getClass();
        String str2 = null;
        nh5.a.g(null, str.length() > 0);
        StringBuilder sb6 = new StringBuilder("select roomowner from chatroom where chatroomname='");
        x8.n(str);
        sb6.append(str);
        sb6.append("'");
        Cursor cursorA = f2VarA.f183386d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            m2.e("MicroMsg.ChatroomStorage", "getChatroomOwner fail, cursor is null", null);
        } else {
            if (cursorA.moveToFirst()) {
                e2Var = new e2();
                e2Var.convertFrom(cursorA);
            } else {
                e2Var = null;
            }
            cursorA.close();
            if (e2Var != null) {
                str2 = e2Var.field_roomowner;
            }
        }
        String strS = w1.s();
        return (x8.K0(str2) || x8.K0(strS) || !str2.equals(strS)) ? false : true;
    }
}
