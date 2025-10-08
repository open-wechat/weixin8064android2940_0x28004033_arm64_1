package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.p5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.fn6;
import wq4.nn6;
import wq4.x40;

/* loaded from: classes13.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x40 f141032d;

    /* renamed from: e */
    public final /* synthetic */ w0 f141033e;

    public v0(w0 w0Var, x40 x40Var) {
        this.f141033e = w0Var;
        this.f141032d = x40Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w0 w0Var = this.f141033e;
        Map map = w0Var.f141045a.f140821e2;
        x40 x40Var = this.f141032d;
        fn6 fn6Var = (fn6) ((ConcurrentHashMap) map).get(Long.valueOf(x40Var.f413985d));
        i4 i4Var = w0Var.f141045a;
        if (fn6Var == null) {
            Map map2 = i4Var.f140821e2;
            if (map2 == null || ((ConcurrentHashMap) map2).size() <= 0) {
                return;
            }
            ((ConcurrentHashMap) i4Var.f140821e2).clear();
            return;
        }
        i4Var.O();
        i4Var.f140836p1 = fn6Var.f399221d;
        i4Var.f140838q1 = fn6Var.f399223f;
        i4Var.f140848v1 = fn6Var.f399227m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "recv invite, roomid:%d callerid:%s, roomtype:%d, groupip:%s, sdkgroupid:%s", Long.valueOf(x40Var.f413985d), x40Var.f413988g, Integer.valueOf(x40Var.f413986e), i4Var.f140836p1, i4Var.f140838q1);
        Map map3 = i4Var.f140821e2;
        if (map3 != null && ((ConcurrentHashMap) map3).size() > 0) {
            ((ConcurrentHashMap) i4Var.f140821e2).clear();
        }
        i4Var.getClass();
        boolean zFa = p5.fa();
        gp.b.r();
        gp.b.r();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "danial: isOnSystemCalling:%b, %b", Boolean.FALSE, Boolean.valueOf(zFa));
        i4Var.getClass();
        Bundle bundle = (Bundle) com.tencent.mm.ipcinvoker.d0.f("com.tencent.mm", null, g4.class);
        boolean z16 = bundle != null ? bundle.getBoolean("is_in_voip") : false;
        boolean z17 = z16 || wv0.i.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: isOnOtherCalling:%b,%b,%b", Boolean.valueOf(z17), Boolean.valueOf(z16), Boolean.valueOf(wv0.i.a()));
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "other call is on, hangup!!!", null);
            i4Var.getClass();
            i4Var.H(new c1(i4Var, 3));
            return;
        }
        com.tencent.mm.plugin.multitalk.model.e3.sa().O(i4Var.f140836p1, 2);
        i4Var.f140822f.e();
        c0 c0Var = i4Var.f140822f;
        c0Var.f140717b = x40Var.f413985d;
        c0Var.f140723h = i4Var.f140838q1;
        c0Var.f140719d = i4Var.f140836p1;
        LinkedList linkedList = i4Var.f140848v1;
        c0Var.getClass();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            nn6 nn6Var = (nn6) it.next();
            c0Var.f(nn6Var.f405853d, nn6Var.f405854e, 1);
        }
        q0 q0Var = new q0(this);
        i4Var.K = q0Var;
        i4Var.L = new s0(this);
        i4Var.R = new u0(this);
        i4Var.f140820e.b(12, q0Var);
        i4Var.f140820e.b(13, i4Var.L);
        i4Var.f140820e.b(17, i4Var.R);
        ArrayList arrayList = new ArrayList();
        w wVar = new w();
        Iterator it5 = i4Var.f140848v1.iterator();
        while (it5.hasNext()) {
            nn6 nn6Var2 = (nn6) it5.next();
            w wVar2 = new w();
            String str = nn6Var2.f405854e;
            wVar2.f141040b = str;
            String str2 = nn6Var2.f405853d;
            wVar2.f141041c = str2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "a member: %s, sdkusername:%s", str2, str);
            if (x40Var.f413988g.equals(nn6Var2.f405854e)) {
                wVar2.f141043e = 1;
                String str3 = nn6Var2.f405853d;
                i4Var.f140846u1 = str3;
                i4Var.f140822f.f140721f = str3;
            } else {
                wVar2.f141043e = 2;
            }
            wVar2.f141042d = i4Var.f140846u1;
            if (nn6Var2.f405853d.equals(i4Var.f140855y0)) {
                wVar = wVar2;
            }
            arrayList.add(wVar2);
        }
        String str4 = i4Var.f140846u1;
        if (str4 != null) {
            wVar.f141042d = str4;
        }
        i4Var.f140822f.f140720e = arrayList;
        g0.f140784c.Ack();
    }
}
