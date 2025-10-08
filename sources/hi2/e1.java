package hi2;

import java.util.List;
import s65.q3;

/* loaded from: classes2.dex */
public abstract class e1 {

    /* renamed from: a */
    public final List f261793a;

    /* renamed from: b */
    public final boolean f261794b;

    /* renamed from: c */
    public final oh5.g f261795c;

    public e1(List feeds, boolean z16) {
        kotlin.jvm.internal.o.g(feeds, "feeds");
        this.f261793a = feeds;
        this.f261794b = z16;
        this.f261795c = oh5.h.a(new d1(this));
    }

    public abstract q3 a();

    public abstract void b(List list);

    public int c() {
        return 2;
    }
}
