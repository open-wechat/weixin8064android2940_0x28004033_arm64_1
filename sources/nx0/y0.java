package nx0;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.p3;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.g9;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class y0 implements Runnable {

    /* renamed from: d */
    public static final y0 f315090d = new y0();

    @Override // java.lang.Runnable
    public final void run() {
        Cursor cursorS = ((u1) ((i3) j1.s(i3.class))).ga().s(6, null, "opencustomerservicemsg", -1);
        if (cursorS == null) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        if (cursorS.moveToFirst()) {
            do {
                p3 p3Var = new p3();
                p3Var.convertFrom(cursorS);
                String strL1 = p3Var.l1();
                if (!(strL1 == null || strL1.length() == 0)) {
                    linkedList.add(p3Var.l1());
                }
                if (!cursorS.moveToNext()) {
                    break;
                }
            } while (!cursorS.isAfterLast());
        }
        cursorS.close();
        m2.j("MicroMsg.OpenIMKefuConversationLogic", "deleteAllOpenImKefuConversation conversation list size: %s", Integer.valueOf(linkedList.size()));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            g9.h((String) it.next(), new x0());
        }
        ((u1) ((i3) j1.s(i3.class))).ga().m(linkedList);
    }
}
