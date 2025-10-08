package tx2;

import wq4.cm3;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    public static volatile a f368002b;

    /* renamed from: a, reason: collision with root package name */
    public cm3 f368003a = null;

    public static a b() {
        a aVar;
        if (f368002b != null) {
            return f368002b;
        }
        synchronized (a.class) {
            if (f368002b == null) {
                f368002b = new a();
            }
            aVar = f368002b;
        }
        return aVar;
    }

    public cm3 a() {
        if (this.f368003a == null) {
            this.f368003a = new cm3();
        }
        return this.f368003a;
    }
}
