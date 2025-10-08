package hi2;

import java.util.List;
import s65.q3;

/* loaded from: classes2.dex */
public abstract class p extends e1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(List feeds) {
        super(feeds, false);
        kotlin.jvm.internal.o.g(feeds, "feeds");
    }

    @Override // hi2.e1
    public q3 a() {
        return new q3(0);
    }

    @Override // hi2.e1
    public void b(List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        ((d) ((oh5.n) this.f261795c).getValue()).a(dataList, this.f261793a);
    }

    @Override // hi2.e1
    public int c() {
        return 1;
    }
}
