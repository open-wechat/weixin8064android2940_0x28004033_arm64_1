package c42;

import c75.c;
import kotlin.jvm.internal.o;
import wq4.rb2;

/* loaded from: classes2.dex */
public final class b implements c {

    /* renamed from: d, reason: collision with root package name */
    public final rb2 f19515d;

    public b(rb2 data) {
        o.g(data, "data");
        this.f19515d = data;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f19515d.getLong(0);
    }

    @Override // c75.c
    public int h() {
        return b.class.hashCode();
    }
}
