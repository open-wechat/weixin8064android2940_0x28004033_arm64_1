package ko1;

import java.util.List;

/* loaded from: classes7.dex */
public final class d5 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final List f291943b;

    public d5(List items) {
        kotlin.jvm.internal.o.g(items, "items");
        this.f291943b = items;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        return ((b5) this.f291943b.get(i16)).f291851b ? 2 : 1;
    }
}
