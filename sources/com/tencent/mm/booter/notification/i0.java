package com.tencent.mm.booter.notification;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import s3.l1;

/* loaded from: classes9.dex */
public class i0 extends a {

    /* renamed from: a */
    public e0 f60592a;

    /* renamed from: b */
    public final Context f60593b;

    public i0() {
        Context context = a3.f181960a;
        this.f60593b = context;
        this.f60592a = new e0();
    }

    public void b() {
        LinkedList linkedList;
        l1 l1Var = new l1(a3.f181960a);
        LinkedList linkedList2 = new LinkedList();
        pl.g gVar = pl.f.f328105a;
        gVar.getClass();
        LinkedList<Integer> linkedList3 = new LinkedList();
        for (int i16 = 4097; i16 < 4102; i16++) {
            linkedList3.add(Integer.valueOf(i16));
        }
        LinkedList linkedList4 = new LinkedList();
        LinkedList<NotificationItem> linkedList5 = new LinkedList();
        pl.d dVar = gVar.f328107e;
        if (dVar.f328104a == null) {
            dVar.a();
        }
        linkedList5.addAll(dVar.f328104a);
        for (NotificationItem notificationItem : linkedList5) {
            if (notificationItem.f60558n) {
                linkedList4.add(Integer.valueOf(notificationItem.f60551d));
            }
        }
        linkedList5.clear();
        LinkedList<pl.a> linkedList6 = new LinkedList();
        pl.b bVar = gVar.f328108f;
        synchronized (bVar) {
            if (bVar.f328103d == null) {
                bVar.g();
            }
            linkedList = bVar.f328103d;
        }
        linkedList6.addAll(linkedList);
        for (pl.a aVar : linkedList6) {
            if (aVar.f328101h) {
                linkedList4.add(Integer.valueOf(aVar.f328097d));
            }
        }
        linkedList6.clear();
        linkedList3.addAll(linkedList4);
        StringBuilder sb6 = new StringBuilder();
        for (Integer num : linkedList3) {
            sb6.append(num + ";");
            if (!linkedList2.contains(num)) {
                pl.f.f328105a.d(l1Var, num.intValue());
                linkedList2.add(num);
            }
        }
        m2.j("MicroMsg.Notification.Handle", "needRemoveNotificationId:%s", sb6);
    }
}
