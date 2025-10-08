package my1;

import com.tencent.mm.autogen.events.SessionPageConfigChangeEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.vt;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.y15;
import wq4.zs;

/* loaded from: classes4.dex */
public final class a {
    public a(i iVar) {
    }

    public final zs a() {
        byte[] bArrA = gx1.c.a("hell_cgi_cc_dat");
        if (bArrA != null) {
            if (!(bArrA.length == 0)) {
                zs zsVar = new zs();
                try {
                    zsVar.parseFrom(bArrA);
                    return zsVar;
                } catch (Exception e16) {
                    m2.n("HABBYGE-MALI.HellCloudData", e16, "HellCloudData, read: " + e16.getMessage(), new Object[0]);
                }
            }
        }
        return null;
    }

    public final void b(zs zsVar) {
        try {
            byte[] byteArray = zsVar.toByteArray();
            o.f(byteArray, "toByteArray(...)");
            gx1.c.d("hell_cgi_cc_dat", byteArray);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellCloudData", e16, "HellCloudData, write: " + e16.getMessage(), new Object[0]);
        }
    }

    public final void c(String str, int i16, boolean z16, String str2, List list) throws NumberFormatException {
        if (str == null || str2 == null || list == null || list.isEmpty()) {
            return;
        }
        zs zsVarA = a();
        if (zsVarA != null) {
            LinkedList linkedList = zsVarA.f416356d;
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    y15 y15Var = new y15();
                    y15Var.f414837d = str;
                    y15Var.f414838e.addAll(list);
                    linkedList.add(y15Var);
                    b(zsVarA);
                    break;
                }
                y15 y15Var2 = (y15) it.next();
                if (o.b(str, y15Var2.f414837d)) {
                    LinkedList linkedList2 = y15Var2.f414838e;
                    linkedList2.clear();
                    linkedList2.addAll(list);
                    b(zsVarA);
                    break;
                }
            }
        } else {
            zs zsVar = new zs();
            y15 y15Var3 = new y15();
            y15Var3.f414837d = str;
            y15Var3.f414838e.addAll(list);
            zsVar.f416356d.add(y15Var3);
            b(zsVar);
        }
        if (i16 != 3) {
            return;
        }
        d(str, str2, list, false, z16);
    }

    public final void d(String str, String str2, List list, boolean z16, boolean z17) throws NumberFormatException {
        m2.j("HABBYGE-MALI.HellCloudData", "notifySessionPageConfigChange: " + str + ", " + z17 + ", " + z16, null);
        SessionPageConfigChangeEvent sessionPageConfigChangeEvent = new SessionPageConfigChangeEvent();
        long j16 = Long.parseLong(str);
        vt vtVar = sessionPageConfigChangeEvent.f52103g;
        vtVar.f214402a = j16;
        vtVar.f214403b = str2;
        vtVar.f214405d = Boolean.valueOf(z16);
        vtVar.f214406e = Boolean.valueOf(z17);
        vtVar.f214404c = list;
        vtVar.f214407f = 2;
        sessionPageConfigChangeEvent.e();
    }
}
