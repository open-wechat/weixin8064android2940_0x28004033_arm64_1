package co5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import rn5.s;

/* loaded from: classes14.dex */
public final class c implements s {

    /* renamed from: d */
    public Set f25596d;

    /* renamed from: e */
    public volatile boolean f25597e;

    public static void f(Collection collection) {
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                ((s) it.next()).c();
            } catch (Throwable th6) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th6);
            }
        }
        sn5.f.a(arrayList);
    }

    public void a(s sVar) {
        if (sVar.b()) {
            return;
        }
        if (!this.f25597e) {
            synchronized (this) {
                if (!this.f25597e) {
                    if (this.f25596d == null) {
                        this.f25596d = new HashSet(4);
                    }
                    this.f25596d.add(sVar);
                    return;
                }
            }
        }
        sVar.c();
    }

    @Override // rn5.s
    public boolean b() {
        return this.f25597e;
    }

    @Override // rn5.s
    public void c() {
        if (this.f25597e) {
            return;
        }
        synchronized (this) {
            if (this.f25597e) {
                return;
            }
            this.f25597e = true;
            Set set = this.f25596d;
            this.f25596d = null;
            f(set);
        }
    }

    public void d() {
        Set set;
        if (this.f25597e) {
            return;
        }
        synchronized (this) {
            if (!this.f25597e && (set = this.f25596d) != null) {
                this.f25596d = null;
                f(set);
            }
        }
    }

    public void e(s sVar) {
        Set set;
        if (this.f25597e) {
            return;
        }
        synchronized (this) {
            if (!this.f25597e && (set = this.f25596d) != null) {
                boolean zRemove = set.remove(sVar);
                if (zRemove) {
                    sVar.c();
                }
            }
        }
    }
}
