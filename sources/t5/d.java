package t5;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f361465a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f361466b;

    /* renamed from: c, reason: collision with root package name */
    public final w0 f361467c;

    /* renamed from: d, reason: collision with root package name */
    public final s f361468d;

    /* renamed from: e, reason: collision with root package name */
    public final o0 f361469e;

    /* renamed from: f, reason: collision with root package name */
    public final int f361470f;

    /* renamed from: g, reason: collision with root package name */
    public final int f361471g;

    /* renamed from: h, reason: collision with root package name */
    public final int f361472h;

    public d(c cVar) {
        Executor executor = cVar.f361463a;
        if (executor == null) {
            this.f361465a = a(false);
        } else {
            this.f361465a = executor;
        }
        Executor executor2 = cVar.f361464b;
        if (executor2 == null) {
            this.f361466b = a(true);
        } else {
            this.f361466b = executor2;
        }
        String str = w0.f361528a;
        this.f361467c = new v0();
        this.f361468d = new r();
        this.f361469e = new u5.a();
        this.f361470f = 4;
        this.f361471g = Integer.MAX_VALUE;
        this.f361472h = 20;
    }

    public final Executor a(boolean z16) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new b(this, z16));
    }
}
