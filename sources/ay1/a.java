package ay1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import h65.j;
import java.util.Iterator;
import java.util.LinkedList;
import mx1.e;
import nt0.b2;
import wq4.fs4;
import wq4.ku3;

/* loaded from: classes14.dex */
public abstract class a {
    public static int a(String str) {
        if (str == null) {
            return -1;
        }
        int i16 = d3.a4(str) ? 4 : (b2.S(str) || d3.t4(str)) ? 5 : str.startsWith("gh_") ? 2 : d3.E4(str) ? 1 : 0;
        m2.j("HABBYGE-MALI.HellChattingType", "getChatType: %s, %d", str, Integer.valueOf(i16));
        return i16;
    }

    public static h65.b b() {
        String strC = lx1.b.c("Chat_User");
        int iA = a(strC);
        m2.j("HABBYGE-MALI.HellChattingType", "getParamsOfChattingUI, chatType: %d", Integer.valueOf(iA));
        return j.c(strC, Integer.valueOf(iA));
    }

    public static h65.b c() {
        fs4 fs4VarA = e.a();
        String str = null;
        if (fs4VarA != null) {
            LinkedList linkedList = fs4VarA.f399354d;
            if (!linkedList.isEmpty()) {
                Iterator it = linkedList.iterator();
                ku3 ku3Var = null;
                while (it.hasNext()) {
                    ku3 ku3Var2 = (ku3) it.next();
                    if (ku3Var2 != null && "Chat_User".equals(ku3Var2.f403456d)) {
                        ku3Var = ku3Var2;
                    }
                }
                if (ku3Var != null) {
                    str = ku3Var.f403457e;
                }
            }
        }
        int iA = a(str);
        m2.j("HABBYGE-MALI.HellChattingType", "getParamsOfChattingUIFragment, chatType: %d", Integer.valueOf(iA));
        return j.c(str, Integer.valueOf(iA));
    }
}
