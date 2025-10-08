package ht4;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class t0 {

    /* renamed from: d, reason: collision with root package name */
    public static final q3 f264838d = new q3(Looper.getMainLooper());

    /* renamed from: a, reason: collision with root package name */
    public int f264839a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Hashtable f264840b = new Hashtable();

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f264841c = new HashSet();

    public synchronized void a(Object obj, Looper looper) {
        if (!this.f264840b.containsKey(obj)) {
            if (looper != null) {
                this.f264840b.put(obj, new s0(looper));
            } else {
                this.f264840b.put(obj, new Object());
            }
        }
    }

    public synchronized void b(Object obj, ee5.b bVar) {
        if (!this.f264840b.containsKey(obj)) {
            if (bVar != null) {
                this.f264840b.put(obj, new s0(bVar));
            } else {
                this.f264840b.put(obj, new Object());
            }
        }
    }

    public void c() {
        if (this.f264839a > 0) {
            return;
        }
        e();
    }

    public boolean d(Object obj) {
        boolean zAdd;
        synchronized (this.f264841c) {
            zAdd = this.f264841c.add(obj);
        }
        return zAdd;
    }

    public final void e() {
        ArrayList arrayList;
        ArrayList arrayList2;
        synchronized (this) {
            arrayList = new ArrayList(this.f264840b.keySet());
        }
        if (arrayList.size() == 0 && !g()) {
            this.f264841c.clear();
            return;
        }
        synchronized (this.f264841c) {
            arrayList2 = new ArrayList(this.f264841c);
            this.f264841c.clear();
        }
        f(arrayList2);
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Object obj = this.f264840b.get(next);
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                if (next2 != null && obj != null) {
                    if (obj instanceof s0) {
                        s0 s0Var = (s0) obj;
                        r0 r0Var = new r0(this, next, next2);
                        ee5.b bVar = s0Var.f264837b;
                        if (bVar != null) {
                            q3 q3Var = (q3) map.get(bVar);
                            if (q3Var == null) {
                                q3Var = new q3(s0Var.f264837b);
                                map.put(s0Var.f264837b, q3Var);
                            }
                            q3Var.post(r0Var);
                        } else {
                            Looper looper = s0Var.f264836a;
                            if (looper != null) {
                                q3 q3Var2 = (q3) map.get(looper);
                                if (q3Var2 == null) {
                                    q3Var2 = new q3(s0Var.f264836a);
                                    map.put(s0Var.f264836a, q3Var2);
                                }
                                q3Var2.post(r0Var);
                            } else {
                                f264838d.post(r0Var);
                            }
                        }
                    } else {
                        h(next, next2);
                    }
                }
            }
        }
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            i(it6.next());
        }
    }

    public void f(List list) {
    }

    public boolean g() {
        return this instanceof bu0.r;
    }

    public abstract void h(Object obj, Object obj2);

    public void i(Object obj) {
    }

    public synchronized void j(Object obj) {
        this.f264840b.remove(obj);
    }
}
