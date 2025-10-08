package sa;

import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes11.dex */
public final class o {

    /* renamed from: e, reason: collision with root package name */
    public static o f354172e;

    /* renamed from: a, reason: collision with root package name */
    public final t0.n f354173a = new t0.n();

    /* renamed from: b, reason: collision with root package name */
    public Boolean f354174b = null;

    /* renamed from: c, reason: collision with root package name */
    public final Queue f354175c = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    public final Queue f354176d = new ArrayDeque();

    public static synchronized o a() {
        if (f354172e == null) {
            f354172e = new o();
        }
        return f354172e;
    }
}
