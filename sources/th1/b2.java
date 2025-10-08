package th1;

import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public final class b2 extends ft4.a {

    /* renamed from: e, reason: collision with root package name */
    public final String f364421e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f364422f;

    /* renamed from: g, reason: collision with root package name */
    public final int f364423g;

    /* renamed from: h, reason: collision with root package name */
    public final long f364424h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f364425i;

    /* renamed from: m, reason: collision with root package name */
    public List f364426m;

    /* renamed from: n, reason: collision with root package name */
    public final HashSet f364427n;

    /* renamed from: o, reason: collision with root package name */
    public long f364428o;

    public b2(String title, boolean z16, int i16, long j16) {
        kotlin.jvm.internal.o.g(title, "title");
        this.f364421e = title;
        this.f364422f = z16;
        this.f364423g = i16;
        this.f364424h = j16;
        this.f364426m = ph5.p0.f327427d;
        this.f364427n = new HashSet();
    }

    @Override // ft4.a
    public Object clone() {
        return super.clone();
    }

    public final boolean d(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        return this.f364427n.contains(username);
    }
}
