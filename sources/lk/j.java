package lk;

import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class j {

    /* renamed from: d, reason: collision with root package name */
    public static j f298523d;

    /* renamed from: a, reason: collision with root package name */
    public volatile LinkedList f298524a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public volatile HashMap f298525b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public volatile Object f298526c = new Object();

    public static j a() {
        if (f298523d == null) {
            synchronized (j.class) {
                if (f298523d == null) {
                    f298523d = new j();
                }
            }
        }
        return f298523d;
    }

    public kk.d b(String str) {
        kk.d dVar;
        synchronized (this.f298526c) {
            if (!this.f298524a.contains(str)) {
                this.f298524a.add(str);
            }
            dVar = (kk.d) this.f298525b.get(str);
            if (dVar == null) {
                dVar = new kk.d(str);
                this.f298525b.put(str, dVar);
            }
        }
        return dVar;
    }

    public int c(String str) {
        synchronized (this.f298526c) {
            if (!this.f298524a.contains(str)) {
                return 0;
            }
            kk.d dVar = (kk.d) this.f298525b.get(str);
            if (dVar == null) {
                return 0;
            }
            return dVar.k();
        }
    }

    public boolean d(String str) {
        synchronized (this.f298526c) {
            if (!this.f298524a.contains(str)) {
                return false;
            }
            kk.d dVar = (kk.d) this.f298525b.get(str);
            return dVar != null && dVar.k() > 0 && dVar.f290806b;
        }
    }
}
