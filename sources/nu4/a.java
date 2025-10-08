package nu4;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final String f314773d;

    /* renamed from: e, reason: collision with root package name */
    public Object f314774e;

    /* renamed from: g, reason: collision with root package name */
    public final Object f314776g = new Object();

    /* renamed from: f, reason: collision with root package name */
    public HashSet f314775f = new HashSet();

    public a(String str, Object obj) {
        this.f314773d = str;
        this.f314774e = obj;
    }

    public final void b(b bVar) {
        boolean zAdd;
        synchronized (this.f314776g) {
            zAdd = this.f314775f.add(bVar);
        }
        if (zAdd) {
            c(bVar);
        }
    }

    public void c(b bVar) {
    }

    public void d(b bVar) {
    }

    public final void e(b bVar) {
        boolean zRemove;
        synchronized (this.f314776g) {
            zRemove = this.f314775f.remove(bVar);
        }
        if (zRemove) {
            d(bVar);
        }
    }

    void f(Object obj) {
        Object obj2 = this.f314774e;
        if (obj == obj2 || (obj != null && obj.equals(obj2))) {
            return;
        }
        this.f314774e = obj;
        synchronized (this.f314776g) {
            Iterator it = this.f314775f.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(this, obj);
            }
        }
    }

    public String toString() {
        return "Status: " + this.f314773d;
    }
}
