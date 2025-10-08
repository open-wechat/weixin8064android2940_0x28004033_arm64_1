package su0;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import nt0.w6;
import nt0.x7;
import nt0.y7;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final /* synthetic */ class g$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        d3 d3VarN;
        m2.j("MicroMsg.GetContactService", "Start post recovery.", null);
        Iterator it = ((ArrayList) ((u1) ((i3) j1.s(i3.class))).ga().q(Collections.emptyList())).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.endsWith("@chatroom") && ((d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true)) == null || (x8.K0(d3VarN.S0()) && x8.K0(d3VarN.F0())))) {
                final Object obj = new Object();
                y7 y7Var = new y7() { // from class: su0.g$$c
                    @Override // nt0.y7
                    public final void a(String str2, boolean z16) {
                        Object obj2 = obj;
                        synchronized (obj2) {
                            obj2.notifyAll();
                        }
                    }
                };
                m2.s("MicroMsg.GetContactService", "Chatroom nickname missing, go pull: ".concat(str), null);
                ((w6) x7.a()).a(str, "", y7Var);
                synchronized (obj) {
                    try {
                        obj.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
        j1.u().d().z(92, 0);
    }
}
