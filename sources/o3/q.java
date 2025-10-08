package o3;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes15.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f316226a = new HashSet(2);

    /* renamed from: b, reason: collision with root package name */
    public int f316227b = 0;

    public void a(q qVar) {
        this.f316226a.add(qVar);
    }

    public void b() {
        this.f316227b = 1;
        Iterator it = this.f316226a.iterator();
        while (it.hasNext()) {
            ((q) it.next()).e();
        }
    }

    public void c() {
        this.f316227b = 0;
        Iterator it = this.f316226a.iterator();
        while (it.hasNext()) {
            ((q) it.next()).c();
        }
    }

    public boolean d() {
        return this.f316227b == 1;
    }

    public void e() {
    }
}
