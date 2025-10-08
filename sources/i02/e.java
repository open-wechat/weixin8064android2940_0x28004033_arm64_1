package i02;

import com.tencent.wcdb.core.Database;
import gl.cd;
import ht4.i0;
import oh5.g;
import oh5.h;
import oh5.n;
import xu4.z;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f265980a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final g f265981b = h.a(b.f265977d);

    /* renamed from: c, reason: collision with root package name */
    public static final g f265982c = h.a(c.f265978d);

    /* renamed from: d, reason: collision with root package name */
    public static final g f265983d = h.a(a.f265976d);

    /* renamed from: e, reason: collision with root package name */
    public static final g f265984e = h.a(d.f265979d);

    public static final boolean d() {
        return ((Boolean) ((n) f265981b).getValue()).booleanValue();
    }

    public i0 a() {
        if (((Boolean) ((n) f265981b).getValue()).booleanValue()) {
            return c();
        }
        g gVar = f265983d;
        if (((cd) ((n) gVar).getValue()).z()) {
            return (cd) ((n) gVar).getValue();
        }
        return null;
    }

    public final Database b() {
        return (Database) ((n) f265982c).getValue();
    }

    public final z c() {
        return (z) ((n) f265984e).getValue();
    }
}
