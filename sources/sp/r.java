package sp;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import lq.t;
import nt0.g9;
import ph5.d0;
import rg0.j1;
import v55.s0;
import wq4.st4;

/* loaded from: classes10.dex */
public final class r {
    public r(kotlin.jvm.internal.i iVar) {
    }

    public final void a() {
        if (a3.q() && j1.a()) {
            long j16 = s.f357823d;
            boolean z16 = x8.f182599a;
            if (SystemClock.elapsedRealtime() - j16 > 1800000) {
                s.f357823d = SystemClock.elapsedRealtime();
                ((qw.a) ((rw.r) n0.c(rw.r.class))).ya(37, 7, -1, false);
                ((qw.a) ((rw.r) n0.c(rw.r.class))).aa(37);
                m2.j("MicroMsg.EmojiEggUtil", "checkAnimUpdate: " + s.f357824e.f357782c.size() + ", " + s.f357823d, null);
            }
        }
    }

    public final String b(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        String strX1 = msgInfo.X1();
        if (!msgInfo.J2() && !msgInfo.T2()) {
            return strX1;
        }
        rn0.q qVarU = rn0.q.u(strX1);
        return qVarU != null ? qVarU.f347423f : null;
    }

    public final List c(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        LinkedList linkedList = new LinkedList();
        if (msgInfo.S2()) {
            String strJ = msgInfo.j();
            if (d3.E4(msgInfo.V0())) {
                strJ = g9.r(strJ);
            }
            ((ce3.l) ((de3.j) n0.c(de3.j.class))).getClass();
            LinkedList recordList = s0.e(strJ).f409277e;
            kotlin.jvm.internal.o.f(recordList, "recordList");
            ArrayList arrayList = new ArrayList(d0.q(recordList, 10));
            Iterator it = recordList.iterator();
            while (it.hasNext()) {
                arrayList.add(((st4) it.next()).f410155f);
            }
            linkedList.addAll(arrayList);
        }
        return linkedList;
    }

    public final void d() {
        StringBuilder sb6 = new StringBuilder();
        String str = s.f357821b;
        sb6.append(str);
        sb6.append("config.conf");
        int iD = t.d(sb6.toString());
        int iD2 = t.d("assets:///panel/config.conf");
        StringBuilder sb7 = new StringBuilder();
        sb7.append(str);
        String str2 = s.f357822c;
        sb7.append(str2);
        String string = sb7.toString();
        String str3 = "assets:///panel/" + str2;
        bq.a aVar = bq.b.f17317a;
        if (iD <= 0 || iD < iD2 || !w6.k(string)) {
            aVar.a(str3, s.f357824e);
        } else {
            aVar.a(string, s.f357824e);
        }
        m2.j("MicroMsg.EmojiEggUtil", "initAnimConfig: version:" + iD + ", " + iD2 + "; content " + s.f357824e.f357782c.size(), null);
    }
}
