package pl;

import android.graphics.Bitmap;
import com.tencent.mm.booter.notification.NotificationItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import s3.l1;

/* loaded from: classes9.dex */
public class g implements Iterable {

    /* renamed from: d, reason: collision with root package name */
    public int f328106d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final d f328107e;

    /* renamed from: f, reason: collision with root package name */
    public final b f328108f;

    public g(e eVar) {
        d dVar = new d();
        this.f328107e = dVar;
        b bVar = new b();
        this.f328108f = bVar;
        dVar.a();
        bVar.g();
    }

    public void d(l1 l1Var, int i16) {
        if (l1Var == null) {
            m2.e("MicroMsg.Notification.Queue", "manager is null???", null);
        } else {
            l1Var.f351633b.cancel(null, i16);
            k(i16);
        }
    }

    public int e() {
        d dVar = this.f328107e;
        if (dVar.f328104a == null) {
            dVar.a();
        }
        Iterator<NotificationItem> it = dVar.f328104a.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            i16 += it.next().f60560p;
        }
        return i16;
    }

    public int g(String str) {
        if (x8.K0(str)) {
            return -1;
        }
        Iterator it = this.f328108f.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f328099f.equals(str)) {
                return aVar.f328097d;
            }
        }
        return -1;
    }

    public int h(String str, boolean z16) {
        System.currentTimeMillis();
        Iterator it = this.f328108f.iterator();
        String str2 = "";
        while (it.hasNext()) {
            str2 = str2 + ((a) it.next()).f328097d + ",";
        }
        int i16 = z16 ? 4097 : 4102;
        while (true) {
            if (!str2.contains(i16 + "")) {
                break;
            }
            i16++;
        }
        int iHashCode = (i16 < 4102 || !z16) ? i16 : 4097;
        if (!x8.K0(str) && z16) {
            iHashCode = str.hashCode();
        }
        System.currentTimeMillis();
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        d dVar = this.f328107e;
        if (dVar.f328104a == null) {
            dVar.a();
        }
        return dVar.f328104a.iterator();
    }

    public NotificationItem j(NotificationItem notificationItem) {
        NotificationItem notificationItem2 = null;
        if (notificationItem == null) {
            m2.e("MicroMsg.Notification.Queue", "notification item null when put", null);
            return null;
        }
        int i16 = notificationItem.f60551d;
        if (i16 == -1) {
            m2.e("MicroMsg.Notification.Queue", "notification id = -1(NotificationItem.INVALID_ID) when put", null);
            return null;
        }
        int i17 = this.f328106d;
        if (i17 > 0) {
            if (i17 == i16) {
                k(i17);
            }
            this.f328106d = -1;
        }
        k(notificationItem.f60551d);
        d dVar = this.f328107e;
        if (dVar.f328104a == null) {
            dVar.a();
        }
        if (dVar.f328104a.size() >= 5) {
            int i18 = 0;
            while (true) {
                d dVar2 = this.f328107e;
                if (dVar2.f328104a == null) {
                    dVar2.a();
                }
                if (i18 >= dVar2.f328104a.size()) {
                    break;
                }
                d dVar3 = this.f328107e;
                if (dVar3.f328104a == null) {
                    dVar3.a();
                }
                NotificationItem notificationItem3 = dVar3.f328104a.get(i18);
                if (notificationItem3.f60558n) {
                    b bVar = this.f328108f;
                    bVar.getClass();
                    if (bVar.d(notificationItem3.f60551d)) {
                        notificationItem3.toString();
                    }
                    d dVar4 = this.f328107e;
                    synchronized (dVar4) {
                        if (dVar4.f328104a == null) {
                            dVar4.a();
                        }
                        if (dVar4.f328104a.remove(notificationItem3)) {
                            dVar4.b();
                        }
                    }
                    notificationItem2 = notificationItem3;
                } else {
                    i18++;
                }
            }
        }
        d dVar5 = this.f328107e;
        synchronized (dVar5) {
            if (dVar5.f328104a == null) {
                dVar5.a();
            }
            if (dVar5.f328104a.add(notificationItem)) {
                dVar5.b();
            }
        }
        b bVar2 = this.f328108f;
        synchronized (bVar2) {
            if (bVar2.f328103d == null) {
                bVar2.g();
            }
            bVar2.d(notificationItem.f60551d);
            if (!notificationItem.f60558n || x8.K0(notificationItem.f60555h)) {
                bVar2.f328103d.add(new a(notificationItem.f60551d, notificationItem.f60558n));
                notificationItem.toString();
            } else {
                Iterator it = bVar2.f328103d.iterator();
                boolean z16 = true;
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    if (aVar.f328099f.equals(notificationItem.f60555h)) {
                        int i19 = notificationItem.f60551d;
                        long j16 = notificationItem.f60556i;
                        String str = notificationItem.f60555h;
                        int i26 = notificationItem.f60557m;
                        boolean z17 = notificationItem.f60558n;
                        int i27 = notificationItem.f60559o;
                        aVar.f328097d = i19;
                        aVar.f328098e = j16;
                        aVar.f328099f = str;
                        aVar.f328100g = i26;
                        aVar.f328101h = z17;
                        aVar.f328102i = i27;
                        z16 = false;
                    }
                }
                if (z16) {
                    bVar2.f328103d.add(new a(notificationItem.f60551d, notificationItem.f60556i, notificationItem.f60555h, notificationItem.f60557m, notificationItem.f60558n, notificationItem.f60559o));
                    notificationItem.toString();
                }
            }
            bVar2.h();
        }
        String string = notificationItem.toString();
        d dVar6 = this.f328107e;
        if (dVar6.f328104a == null) {
            dVar6.a();
        }
        m2.j("MicroMsg.Notification.Queue", "put item: %s, queuesize: %d", string, Integer.valueOf(dVar6.f328104a.size()));
        return notificationItem2;
    }

    public void k(int i16) {
        NotificationItem next;
        this.f328108f.d(i16);
        d dVar = this.f328107e;
        synchronized (dVar) {
            if (dVar.f328104a == null) {
                dVar.a();
            }
            Iterator<NotificationItem> it = dVar.f328104a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (next.f60551d == i16) {
                        break;
                    }
                }
            }
            if (next != null && dVar.f328104a.remove(next)) {
                dVar.b();
            }
        }
        if (next != null) {
            synchronized (next) {
                Bitmap bitmap = next.f60552e;
                if (bitmap != null && !bitmap.isRecycled()) {
                    m2.j("MicroMsg.NotificationItem", "recycle bitmap:%s", next.f60552e.toString());
                    next.f60552e.recycle();
                }
                next.f60553f = null;
                next.f60552e = null;
                next.f60554g = null;
            }
        }
    }
}
