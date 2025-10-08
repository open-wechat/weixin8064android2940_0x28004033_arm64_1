package l22;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.ix4;

/* loaded from: classes2.dex */
public final class b implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final ix4 f295298d;

    /* renamed from: e, reason: collision with root package name */
    public final int f295299e;

    public b(ix4 data, int i16, int i17, i iVar) {
        i16 = (i17 & 2) != 0 ? 0 : i16;
        o.g(data, "data");
        this.f295298d = data;
        this.f295299e = i16;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f295298d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return this.f295299e;
    }
}
