package e9;

import java.util.Collections;
import java.util.List;
import y8.d;

/* loaded from: classes15.dex */
public final class b implements d {

    /* renamed from: e, reason: collision with root package name */
    public static final b f219823e = new b();

    /* renamed from: d, reason: collision with root package name */
    public final List f219824d;

    public b(y8.a aVar) {
        this.f219824d = Collections.singletonList(aVar);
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
        return j16 >= 0 ? this.f219824d : Collections.emptyList();
    }

    public b() {
        this.f219824d = Collections.emptyList();
    }
}
