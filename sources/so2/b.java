package so2;

import c75.c;
import kotlin.jvm.internal.o;
import wq4.yp3;

/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: d, reason: collision with root package name */
    public final yp3 f357722d;

    public b(yp3 interactionItem) {
        o.g(interactionItem, "interactionItem");
        this.f357722d = interactionItem;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return b.class.hashCode();
    }
}
