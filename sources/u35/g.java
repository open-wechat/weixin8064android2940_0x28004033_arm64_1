package u35;

import gl.y7;
import kotlin.jvm.internal.o;
import v35.q;

/* loaded from: classes7.dex */
public final class g extends a {

    /* renamed from: u, reason: collision with root package name */
    public final y7 f369719u;

    /* renamed from: v, reason: collision with root package name */
    public final q f369720v;

    public g(y7 data, q extra) {
        o.g(data, "data");
        o.g(extra, "extra");
        this.f369719u = data;
        this.f369720v = extra;
        this.f369713e = 2;
    }

    @Override // u35.a
    public int c() {
        return 3;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return a.f369709r;
    }

    @Override // u35.e
    public int l(Object obj) {
        g other = (g) obj;
        o.g(other, "other");
        return 0;
    }
}
