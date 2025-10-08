package d2;

import a2.y;
import a2.z;
import c2.h;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import z1.k;

/* loaded from: classes12.dex */
public final class b extends c {

    /* renamed from: i, reason: collision with root package name */
    public final long f207567i;

    /* renamed from: n, reason: collision with root package name */
    public z f207569n;

    /* renamed from: m, reason: collision with root package name */
    public float f207568m = 1.0f;

    /* renamed from: o, reason: collision with root package name */
    public final long f207570o = k.f441026c;

    public b(long j16, i iVar) {
        this.f207567i = j16;
    }

    @Override // d2.c
    public boolean b(float f16) {
        this.f207568m = f16;
        return true;
    }

    @Override // d2.c
    public boolean e(z zVar) {
        this.f207569n = zVar;
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return y.c(this.f207567i, ((b) obj).f207567i);
        }
        return false;
    }

    @Override // d2.c
    public long h() {
        return this.f207570o;
    }

    public int hashCode() {
        int i16 = y.f778k;
        return Long.hashCode(this.f207567i);
    }

    @Override // d2.c
    public void i(c2.i iVar) {
        o.g(iVar, "<this>");
        h.g(iVar, this.f207567i, 0L, 0L, this.f207568m, null, this.f207569n, 0, 86, null);
    }

    public String toString() {
        return "ColorPainter(color=" + ((Object) y.i(this.f207567i)) + ')';
    }
}
