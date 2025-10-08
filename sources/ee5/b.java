package ee5;

import android.os.Looper;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes11.dex */
public final class b {

    /* renamed from: c */
    public static final ThreadLocal f220766c = new ThreadLocal();

    /* renamed from: d */
    public static b f220767d = null;

    /* renamed from: e */
    public static final ConcurrentHashMap f220768e = new ConcurrentHashMap();

    /* renamed from: f */
    public static final AtomicLong f220769f = new AtomicLong(0);

    /* renamed from: a */
    public final String f220770a;

    /* renamed from: b */
    public final t f220771b = new t(new d(new a(this)));

    public b(String str) {
        this.f220770a = str;
        f220768e.put(str, this);
    }

    public static b a(String str) {
        return new b(str + "@" + f220769f.getAndIncrement());
    }

    public static b b() {
        if (f220767d == null) {
            String strC = c(Looper.getMainLooper());
            b bVar = (b) f220768e.get(strC);
            if (bVar == null) {
                bVar = new b(strC);
            }
            f220767d = bVar;
        }
        return f220767d;
    }

    public static String c(Looper looper) {
        if (looper == null) {
            return null;
        }
        Thread thread = looper.getThread();
        return thread.getName() + "@" + thread.getId();
    }

    public static b d() {
        return Looper.getMainLooper() == Looper.myLooper() ? b() : (b) f220766c.get();
    }

    public static String e() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return b().f220770a;
        }
        b bVar = (b) f220766c.get();
        if (bVar == null) {
            return null;
        }
        return bVar.f220770a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f220770a.equals(this.f220770a);
        }
        return false;
    }

    public int hashCode() {
        return this.f220770a.hashCode();
    }

    public String toString() {
        return "[" + this.f220770a + "]";
    }
}
