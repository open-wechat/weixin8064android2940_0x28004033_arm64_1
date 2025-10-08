package u21;

import android.text.TextUtils;
import com.google.android.gms.stats.CodePackage;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class i0 {

    /* renamed from: h */
    public static final /* synthetic */ int f369134h = 0;

    /* renamed from: e */
    public x f369139e;

    /* renamed from: a */
    public final co5.c f369135a = new co5.c();

    /* renamed from: b */
    public final Lock f369136b = new ReentrantReadWriteLock(true).writeLock();

    /* renamed from: c */
    public boolean f369137c = false;

    /* renamed from: d */
    public int f369138d = -1;

    /* renamed from: g */
    public final Set f369141g = new HashSet();

    /* renamed from: f */
    public final Pattern f369140f = Pattern.compile("uuid:([a-fA-F\\d]{8}(-[a-fA-F\\d]{4}){3}-[a-fA-F\\d]{12})");

    public i0(a0 a0Var) {
    }

    public boolean a() {
        r21.b.b("i0", "mRouter is shutting down...");
        if (!this.f369137c) {
            return false;
        }
        ((HashSet) this.f369141g).clear();
        x xVar = this.f369139e;
        synchronized (xVar) {
            xVar.f369179g = false;
            MulticastSocket multicastSocket = xVar.f369177e;
            if (multicastSocket != null && !multicastSocket.isClosed()) {
                xVar.f369177e.close();
            }
            MulticastSocket multicastSocket2 = xVar.f369178f;
            if (multicastSocket2 != null && !multicastSocket2.isClosed()) {
                try {
                    r21.b.b("x", "Leaving multicast group");
                    Iterator it = xVar.f369175c.iterator();
                    while (it.hasNext()) {
                        xVar.f369178f.leaveGroup(xVar.f369176d, (NetworkInterface) it.next());
                    }
                } catch (Exception e16) {
                    r21.b.b("x", "Could not leave multicast group: " + e16);
                }
                xVar.f369178f.close();
            }
        }
        this.f369135a.d();
        this.f369137c = false;
        return true;
    }

    public boolean b() {
        r21.b.b("i0", "mRouter is starting ...");
        if (k0.f369149d == null) {
            synchronized (d.class) {
                if (k0.f369149d == null) {
                    k0.f369149d = new k0(true);
                }
            }
        }
        this.f369138d = k0.f369149d.f369152c;
        try {
            if (this.f369137c) {
                return false;
            }
            x xVar = new x(new y("239.255.255.250", 1900), z.c(), this, this.f369138d);
            this.f369139e = xVar;
            xVar.c();
            this.f369137c = true;
            return true;
        } catch (Exception e16) {
            r21.b.c("i0", e16, "");
            return false;
        }
    }

    public final String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = this.f369140f.matcher(str);
        String strGroup = matcher.find() ? matcher.group(1) : null;
        if (strGroup != null) {
            return strGroup;
        }
        r21.b.a("i0", "fallbackGetUuid: " + str);
        if (str.startsWith("uuid:")) {
            str = str.substring(5);
        }
        return str;
    }

    public final void d(Lock lock) throws x21.a {
        try {
            if (lock.tryLock(6000, TimeUnit.MILLISECONDS)) {
            } else {
                throw new x21.a("Router wasn't available exclusively after waiting 6000ms, lock failed: ".concat(lock.getClass().getSimpleName()));
            }
        } catch (InterruptedException e16) {
            throw new x21.a("Interruption while waiting for exclusive access: ".concat(lock.getClass().getSimpleName()), e16);
        }
    }

    public void e(w21.b bVar) {
        Lock lock = this.f369136b;
        try {
            try {
                d(lock);
            } catch (Exception e16) {
                r21.b.c("i0", e16, "");
            }
            if (this.f369137c) {
                if (h(bVar)) {
                    this.f369135a.a(new e(bVar).a().h(new f0(this, bVar), new g0(this)));
                } else {
                    r21.b.b("i0", "parser fail");
                }
            }
        } finally {
            lock.unlock();
        }
    }

    public void f(boolean z16) {
        s21.i iVar = new s21.i(z16);
        if (!this.f369137c) {
            r21.b.a("i0", "DLNA Router is not enable");
            return;
        }
        g gVar = new g(iVar);
        d dVar = gVar.f369125c;
        dVar.getClass();
        this.f369135a.a(((rn5.l) ((y21.b) gVar.f428784a).call(rn5.l.b(new b(dVar, gVar.f369124b)))).h(new d0(this), new e0(this)));
    }

    public void g(s21.f fVar, v21.a aVar) {
        if (!this.f369137c) {
            r21.b.a("i0", "DLNA Router is not enable");
            return;
        }
        f fVar2 = new f(fVar);
        d dVar = fVar2.f369121c;
        dVar.getClass();
        this.f369135a.a(((rn5.l) ((y21.b) fVar2.f428784a).call(rn5.l.b(new c(dVar, fVar2.f369120b)))).h(new b0(this, fVar, aVar), new c0(this, aVar)));
    }

    public final boolean h(w21.b bVar) {
        String strA = bVar.a("NT");
        String strA2 = bVar.a("ST");
        String strA3 = bVar.a("NTS");
        String strA4 = bVar.a("USN");
        String strA5 = bVar.a(CodePackage.LOCATION);
        if (!"upnp:rootdevice".equals(strA) && !"upnp:rootdevice".equals(strA2)) {
            return false;
        }
        HashSet hashSet = (HashSet) this.f369141g;
        if (hashSet.size() > 0 && hashSet.contains(strA5)) {
            return false;
        }
        String strC = c(strA4);
        if (TextUtils.isEmpty(strC)) {
            return false;
        }
        t21.b bVarB = t21.b.b();
        if (!"ssdp:alive".equals(strA3)) {
            if ("ssdp:byebye".equals(strA3)) {
                if (((HashMap) bVarB.f360301b).containsKey(strC)) {
                    bVarB.d(strC);
                }
                return false;
            }
            if (!TextUtils.isEmpty(strA5)) {
                return !((HashMap) bVarB.f360301b).containsKey(strC);
            }
            r21.b.a("i0", "mDevice location is empty");
            return false;
        }
        t21.h hVar = (t21.h) ((HashMap) bVarB.f360301b).get(strC);
        if (hVar == null) {
            if (TextUtils.isEmpty(strA5)) {
                return false;
            }
            hashSet.add(strA5);
            return true;
        }
        if (hVar.f360317a.f360303a.equals(strA5)) {
            return false;
        }
        bVarB.d(strC);
        hashSet.add(strA5);
        return true;
    }
}
