package u35;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class l extends a {

    /* renamed from: u, reason: collision with root package name */
    public final int f369726u;

    /* renamed from: v, reason: collision with root package name */
    public final int f369727v;

    /* renamed from: w, reason: collision with root package name */
    public final String f369728w;

    /* renamed from: x, reason: collision with root package name */
    public final long f369729x;

    public l(int i16, int i17, String str, long j16) {
        this.f369726u = i16;
        this.f369727v = i17;
        this.f369728w = str;
        this.f369729x = j16;
    }

    @Override // u35.a
    public int c() {
        return 1;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return a.f369711t;
    }

    @Override // u35.e
    public int l(Object obj) {
        l other = (l) obj;
        o.g(other, "other");
        return 0;
    }
}
