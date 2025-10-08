package qk5;

import java.util.Iterator;

/* loaded from: classes14.dex */
public final class c0 extends d {

    /* renamed from: d, reason: collision with root package name */
    public final Object f337786d;

    /* renamed from: e, reason: collision with root package name */
    public final int f337787e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Object value, int i16) {
        super(null);
        kotlin.jvm.internal.o.g(value, "value");
        this.f337786d = value;
        this.f337787e = i16;
    }

    @Override // qk5.d
    public int d() {
        return 1;
    }

    @Override // qk5.d
    public void e(int i16, Object value) {
        kotlin.jvm.internal.o.g(value, "value");
        throw new IllegalStateException();
    }

    @Override // qk5.d
    public Object get(int i16) {
        if (i16 == this.f337787e) {
            return this.f337786d;
        }
        return null;
    }

    @Override // qk5.d, java.lang.Iterable
    public Iterator iterator() {
        return new b0(this);
    }
}
