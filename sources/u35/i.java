package u35;

import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class i extends a {

    /* renamed from: u, reason: collision with root package name */
    public final List f369722u;

    public i(List usernames) {
        o.g(usernames, "usernames");
        this.f369722u = usernames;
        this.f369713e = 2;
    }

    @Override // u35.a
    public int c() {
        return 4;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return a.f369708q;
    }

    @Override // u35.e
    public int l(Object obj) {
        i other = (i) obj;
        o.g(other, "other");
        return 0;
    }
}
