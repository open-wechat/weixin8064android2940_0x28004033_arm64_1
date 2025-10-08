package u75;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.gp;

/* loaded from: classes9.dex */
public final class p6 implements ol1.x {
    @Override // ol1.x
    public void Ig(LinkedList linkedList, boolean z16) {
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                gp gpVar = (gp) it.next();
                if (gpVar.f400131e == 1) {
                    wq4.o3 o3Var = new wq4.o3();
                    o3Var.parseFrom(gpVar.f400132f.f181696a);
                    if (o3Var.f406211d.f395286g == 10002 && ((s95.o) bv4.n0.c(s95.o.class)).E8()) {
                        String strG = yy0.j1.g(o3Var.f406211d.f395287h);
                        if (strG == null) {
                            return;
                        }
                        Map mapC = da.c(strG, "sysmsg", null);
                        String str = (String) mapC.get(".sysmsg.$type");
                        if (str == null) {
                            return;
                        }
                        StringBuilder sb6 = new StringBuilder("[onReceive] voipmsg by byp content ");
                        sb6.append(strG);
                        sb6.append(',');
                        sb6.append(o3Var.f406211d.f395291o);
                        com.tencent.mm.sdk.platformtools.m2.j("VoipBypSyncHandler", sb6.toString(), null);
                        if (gp.b.H()) {
                            String str2 = (String) mapC.get(".sysmsg.voipmt.invite");
                            if (str2 == null) {
                                str2 = "";
                            }
                            boolean z17 = x8.f182599a;
                            byte[] bytes = str2.getBytes(wk5.c.f393260a);
                            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                            ((t50.t) ((t50.q) bv4.n0.c(t50.q.class))).aa(Base64.decode(bytes, 0));
                        } else {
                            s95.o oVar = (s95.o) bv4.n0.c(s95.o.class);
                            wq4.b4 b4Var = o3Var.f406211d;
                            long j16 = b4Var.f395291o;
                            String str3 = b4Var.f395284e.f406577d;
                            kotlin.jvm.internal.o.f(str3, "toString(...)");
                            oVar.x5(str, strG, j16, str3, de4.b.CONF_NOTIFY_FROM_BYPASS);
                        }
                    }
                }
            }
        }
    }
}
