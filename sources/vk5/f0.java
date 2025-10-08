package vk5;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class f0 implements l {

    /* renamed from: a, reason: collision with root package name */
    public final l f384119a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f384120b;

    public f0(l sequence, di5.l predicate) {
        kotlin.jvm.internal.o.g(sequence, "sequence");
        kotlin.jvm.internal.o.g(predicate, "predicate");
        this.f384119a = sequence;
        this.f384120b = predicate;
    }

    @Override // vk5.l
    public Iterator iterator() {
        return new e0(this);
    }
}
