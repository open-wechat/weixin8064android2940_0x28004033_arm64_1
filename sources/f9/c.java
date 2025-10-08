package f9;

import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class c implements y8.d {

    /* renamed from: d, reason: collision with root package name */
    public final List f227399d;

    public c(List list) {
        this.f227399d = Collections.unmodifiableList(list);
    }

    @Override // y8.d
    public long a(int i16) {
        j9.a.a(i16 == 0);
        return 0L;
    }

    @Override // y8.d
    public int h() {
        return 1;
    }

    @Override // y8.d
    public int i(long j16) {
        return j16 < 0 ? 0 : -1;
    }

    @Override // y8.d
    public List j(long j16) {
        return j16 >= 0 ? this.f227399d : Collections.emptyList();
    }
}
