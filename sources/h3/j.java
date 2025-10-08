package h3;

import a2.r;
import a2.y;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class j implements l {

    /* renamed from: b, reason: collision with root package name */
    public static final j f258622b = new j();

    @Override // h3.l
    public long a() {
        int i16 = y.f778k;
        return y.f777j;
    }

    @Override // h3.l
    public l b(l lVar) {
        return i.a(this, lVar);
    }

    @Override // h3.l
    public l c(di5.a other) {
        o.g(other, "other");
        return !o.b(this, f258622b) ? this : (l) other.invoke();
    }

    @Override // h3.l
    public r d() {
        return null;
    }
}
