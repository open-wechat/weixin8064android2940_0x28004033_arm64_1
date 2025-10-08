package lp3;

import android.database.Cursor;
import com.tencent.mm.autogen.events.GetSnsTagListEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.g9;
import com.tencent.mm.storage.h9;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.w1;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f299136d;

    public o0(x0 x0Var) {
        this.f299136d = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x0 x0Var = this.f299136d;
        x0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList linkedList = new LinkedList();
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        ArrayList arrayList = new ArrayList();
        arrayList.add("tmessage");
        arrayList.add("officialaccounts");
        arrayList.add("filehelper");
        arrayList.add("helper_entry");
        arrayList.add(w1.s());
        g9 g9VarE0 = ((h9) ((u1) ((i3) j1.s(i3.class))).Na()).e0("@t.qq.com");
        if (g9VarE0 != null) {
            arrayList.add(g9VarE0.f183412b);
        }
        arrayList.add("blogapp");
        Cursor cursorA = o3VarFa.A("@all.contact.without.chatroom", null, arrayList, null, false, false);
        if (cursorA != null) {
            cursorA.moveToFirst();
            while (!cursorA.isAfterLast()) {
                d3 d3Var = new d3();
                d3Var.convertFrom(cursorA);
                linkedList.add(d3Var.h1());
                cursorA.moveToNext();
            }
            cursorA.close();
        }
        m2.j("MicroMsg.UnfamiliarContactEngine", "[getQuery] cost:%sms list size:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(linkedList.size()));
        if (x0Var.f299175b) {
            w0 w0Var = new w0(x0Var, x0Var.f299185l, x0Var.f299177d);
            x0Var.f299184k = w0Var;
            w0Var.f299170g = System.currentTimeMillis();
            j1.d().a(292, w0Var);
            GetSnsTagListEvent getSnsTagListEvent = new GetSnsTagListEvent();
            getSnsTagListEvent.f51760g.f213834a = 3;
            getSnsTagListEvent.e();
        }
        if (x0Var.f299174a) {
            HashSet hashSet = new HashSet();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                hashSet.add((String) it.next());
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - 15552000000L;
            m2.j("MicroMsg.UnfamiliarContactEngine", "[getHalfYearNotChatInfo] timestamp:%s size:%s", Long.valueOf(jCurrentTimeMillis2), Integer.valueOf(hashSet.size()));
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            fs2.t tVar = new fs2.t();
            tVar.f233110b = 9;
            tVar.f233111c = String.valueOf(jCurrentTimeMillis2);
            tVar.f233121m = new s0(x0Var, hashSet, jCurrentTimeMillis2, jCurrentTimeMillis3);
            tVar.f233122n = x0Var.f299178e;
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
        }
        if (x0Var.f299176c) {
            x0Var.a(linkedList, 0);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        r0 r0Var = new r0(x0Var);
        x0Var.f299187n = r0Var;
        ((rd5.t0) u0Var).g(r0Var);
    }
}
