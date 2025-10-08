package l2;

import java.util.List;

/* loaded from: classes12.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final long f295237a;

    /* renamed from: b, reason: collision with root package name */
    public final long f295238b;

    /* renamed from: c, reason: collision with root package name */
    public final long f295239c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f295240d;

    /* renamed from: e, reason: collision with root package name */
    public final long f295241e;

    /* renamed from: f, reason: collision with root package name */
    public final long f295242f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f295243g;

    /* renamed from: h, reason: collision with root package name */
    public final int f295244h;

    /* renamed from: i, reason: collision with root package name */
    public final long f295245i;

    /* renamed from: j, reason: collision with root package name */
    public final List f295246j;

    /* renamed from: k, reason: collision with root package name */
    public d f295247k;

    public s(long j16, long j17, long j18, boolean z16, long j19, long j26, boolean z17, boolean z18, int i16, long j27, kotlin.jvm.internal.i iVar) {
        this.f295237a = j16;
        this.f295238b = j17;
        this.f295239c = j18;
        this.f295240d = z16;
        this.f295241e = j19;
        this.f295242f = j26;
        this.f295243g = z17;
        this.f295244h = i16;
        this.f295245i = j27;
        this.f295247k = new d(z18, z18);
    }

    public final void a() {
        d dVar = this.f295247k;
        dVar.f295165b = true;
        dVar.f295164a = true;
    }

    public final boolean b() {
        d dVar = this.f295247k;
        return dVar.f295165b || dVar.f295164a;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("PointerInputChange(id=");
        sb6.append((Object) r.b(this.f295237a));
        sb6.append(", uptimeMillis=");
        sb6.append(this.f295238b);
        sb6.append(", position=");
        sb6.append((Object) z1.e.h(this.f295239c));
        sb6.append(", pressed=");
        sb6.append(this.f295240d);
        sb6.append(", previousUptimeMillis=");
        sb6.append(this.f295241e);
        sb6.append(", previousPosition=");
        sb6.append((Object) z1.e.h(this.f295242f));
        sb6.append(", previousPressed=");
        sb6.append(this.f295243g);
        sb6.append(", isConsumed=");
        sb6.append(b());
        sb6.append(", type=");
        int i16 = this.f295244h;
        sb6.append((Object) (i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb6.append(", historical=");
        Object obj = this.f295246j;
        if (obj == null) {
            obj = ph5.p0.f327427d;
        }
        sb6.append(obj);
        sb6.append(",scrollDelta=");
        sb6.append((Object) z1.e.h(this.f295245i));
        sb6.append(')');
        return sb6.toString();
    }

    public s(long j16, long j17, long j18, boolean z16, long j19, long j26, boolean z17, boolean z18, int i16, List list, long j27, kotlin.jvm.internal.i iVar) {
        this(j16, j17, j18, z16, j19, j26, z17, z18, i16, j27, null);
        this.f295246j = list;
    }
}
