package u35;

import gl.m4;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class d extends a {

    /* renamed from: u, reason: collision with root package name */
    public final m4 f369717u;

    public d(m4 data) {
        o.g(data, "data");
        this.f369717u = data;
    }

    @Override // u35.a
    public int c() {
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f369717u.field_liveId;
    }

    @Override // c75.c
    public int h() {
        return a.f369706o;
    }

    @Override // u35.e
    public int l(Object obj) {
        d other = (d) obj;
        o.g(other, "other");
        return (int) (this.f369717u.field_timeStamp - other.f369717u.field_timeStamp);
    }
}
