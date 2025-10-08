package l22;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class f implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f295311d;

    public f(String value) {
        o.g(value, "value");
        this.f295311d = value;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f295311d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
