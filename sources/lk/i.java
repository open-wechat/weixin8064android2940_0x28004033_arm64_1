package lk;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public class i {

    /* renamed from: c, reason: collision with root package name */
    public static i f298520c;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f298521a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final Object f298522b = new Object();

    public static i a() {
        if (f298520c == null) {
            synchronized (i.class) {
                if (f298520c == null) {
                    f298520c = new i();
                }
            }
        }
        return f298520c;
    }

    public kk.e b() {
        synchronized (this.f298522b) {
            if (this.f298521a.size() <= 0) {
                return new kk.e();
            }
            return (kk.e) this.f298521a.remove(r1.size() - 1);
        }
    }
}
