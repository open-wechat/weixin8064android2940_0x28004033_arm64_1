package com.tencent.mm.booter.notification;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import nt0.b2;
import nt0.e2;

/* loaded from: classes7.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f60598a = new i0();

    public m0(k0 k0Var) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0212, code lost:
    
        if (r21.I2() != false) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(java.lang.String r20, com.tencent.mm.storage.i8 r21, int r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.booter.notification.m0.a(java.lang.String, com.tencent.mm.storage.i8, int, boolean):boolean");
    }

    public void b(int i16, Map map) {
        if (this.f60598a.f60592a == null) {
            m2.s("MicroMsg.Notification.Handle", "mAppMsgHandle is null", null);
            return;
        }
        m2.j("MicroMsg.Notification.AppMsg.Handle", "refreshTotalUnread, %d, %s", Integer.valueOf(i16), map);
        if (i16 == -1) {
            i16 = ho.l.b();
        }
        e0.h(i16);
        ArrayList arrayList = new ArrayList();
        if (map == null) {
            ArrayList arrayList2 = new ArrayList();
            HashMap map2 = (HashMap) e2.e(b2.f314099e);
            Iterator it = map2.keySet().iterator();
            int i17 = -1;
            while (it.hasNext()) {
                i17--;
                arrayList2.add(((d3) map2.get((String) it.next())).h1());
                if (i17 == 0) {
                    break;
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                String str = (String) it5.next();
                d0 d0Var = new d0(null);
                d0Var.f60569d = str;
                d0Var.f60570e = e2.d(str, null);
                arrayList.add(d0Var);
            }
        } else {
            for (Map.Entry entry : map.entrySet()) {
                d0 d0Var2 = new d0(null);
                d0Var2.f60569d = (String) entry.getKey();
                d0Var2.f60570e = ((Integer) entry.getValue()).intValue();
                arrayList.add(d0Var2);
            }
        }
        e0.i(arrayList);
    }
}
