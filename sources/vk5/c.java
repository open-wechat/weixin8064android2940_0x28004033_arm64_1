package vk5;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class c implements l, d {

    /* renamed from: a, reason: collision with root package name */
    public final l f384106a;

    /* renamed from: b, reason: collision with root package name */
    public final int f384107b;

    public c(l sequence, int i16) {
        kotlin.jvm.internal.o.g(sequence, "sequence");
        this.f384106a = sequence;
        this.f384107b = i16;
        if (i16 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i16 + '.').toString());
    }

    @Override // vk5.d
    public l a(int i16) {
        int i17 = this.f384107b + i16;
        return i17 < 0 ? new c(this, i16) : new c(this.f384106a, i17);
    }

    @Override // vk5.l
    public Iterator iterator() {
        return new b(this);
    }
}
