package fp4;

import nt0.u6;

/* loaded from: classes7.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f232677a;

    /* renamed from: b, reason: collision with root package name */
    public final long f232678b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f232679c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f232680d;

    /* renamed from: e, reason: collision with root package name */
    public final u6 f232681e;

    public v(String str, long j16, boolean z16, boolean z17, u6 u6Var, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 4) != 0 ? false : z16;
        z17 = (i16 & 8) != 0 ? false : z17;
        u6Var = (i16 & 16) != 0 ? null : u6Var;
        this.f232677a = str;
        this.f232678b = j16;
        this.f232679c = z16;
        this.f232680d = z17;
        this.f232681e = u6Var;
    }

    public final String a() {
        return this.f232678b + '_' + this.f232677a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f232678b == vVar.f232678b && kotlin.jvm.internal.o.b(this.f232677a, vVar.f232677a);
    }
}
