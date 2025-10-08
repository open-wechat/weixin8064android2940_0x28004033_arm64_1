package pl;

import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class b implements Serializable, Iterable {

    /* renamed from: d */
    public LinkedList f328103d;

    public synchronized boolean d(int i16) {
        if (i16 == -1) {
            return false;
        }
        if (this.f328103d == null) {
            g();
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = this.f328103d.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f328097d != i16) {
                linkedList.add(aVar);
            } else {
                z16 = true;
            }
        }
        if (!z16) {
            return false;
        }
        this.f328103d = linkedList;
        h();
        return true;
    }

    public void e() {
        r4 r4Var = (r4) u2.j();
        r4Var.getClass();
        r4Var.putString("com.tencent.preference.notification.key.queue", "").apply();
        LinkedList linkedList = this.f328103d;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(linkedList == null ? 0 : linkedList.size());
        objArr[1] = toString();
        m2.j("MicroMsg.NotificationAppMsgQueue", "reset size:%d, %s", objArr);
    }

    /* JADX WARN: Finally extract failed */
    public synchronized void g() {
        LinkedList linkedList;
        LinkedList linkedList2;
        try {
            try {
                linkedList2 = (LinkedList) h.a(((r4) u2.j()).getString("com.tencent.preference.notification.key.queue", ""));
                this.f328103d = linkedList2;
            } catch (Exception e16) {
                m2.n("MicroMsg.NotificationAppMsgQueue", e16, "", new Object[0]);
                if (this.f328103d == null) {
                    linkedList = new LinkedList();
                }
            }
            if (linkedList2 == null) {
                linkedList = new LinkedList();
                this.f328103d = linkedList;
            }
            m2.j("MicroMsg.NotificationAppMsgQueue", "restore size:%d, %s", Integer.valueOf(this.f328103d.size()), toString());
        } catch (Throwable th6) {
            if (this.f328103d == null) {
                this.f328103d = new LinkedList();
            }
            throw th6;
        }
    }

    public synchronized void h() {
        LinkedList linkedList = this.f328103d;
        if (linkedList == null) {
            return;
        }
        linkedList.size();
        if (this.f328103d.isEmpty()) {
            e();
            return;
        }
        try {
            LinkedList linkedList2 = new LinkedList(this.f328103d);
            r4 r4Var = (r4) u2.j();
            r4Var.getClass();
            r4Var.putString("com.tencent.preference.notification.key.queue", h.b(linkedList2)).apply();
        } catch (IOException e16) {
            m2.n("MicroMsg.NotificationAppMsgQueue", e16, "", new Object[0]);
        }
        m2.j("MicroMsg.NotificationAppMsgQueue", "save size:%d, %s", Integer.valueOf(this.f328103d.size()), toString());
    }

    @Override // java.lang.Iterable
    public synchronized Iterator iterator() {
        if (this.f328103d == null) {
            g();
        }
        return this.f328103d.iterator();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("");
        LinkedList linkedList = this.f328103d;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sb6.append(((a) it.next()).toString());
                sb6.append(";  ");
            }
        }
        return sb6.toString();
    }
}
