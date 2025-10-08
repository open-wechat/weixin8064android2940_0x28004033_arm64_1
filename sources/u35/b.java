package u35;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b extends a {

    /* renamed from: u, reason: collision with root package name */
    public final int f369715u;

    public b(int i16) {
        this.f369715u = i16;
    }

    @Override // u35.a
    public int c() {
        return 6;
    }

    @Override // u35.a
    public boolean d(a aVar) {
        b other = (b) aVar;
        o.g(other, "other");
        return this.f369715u == other.f369715u;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return a.f369705n;
    }

    @Override // u35.e
    public int l(Object obj) {
        b other = (b) obj;
        o.g(other, "other");
        return 0;
    }
}
