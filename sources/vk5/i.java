package vk5;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class i implements l {

    /* renamed from: a, reason: collision with root package name */
    public final l f384133a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f384134b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f384135c;

    public i(l sequence, di5.l transformer, di5.l iterator) {
        kotlin.jvm.internal.o.g(sequence, "sequence");
        kotlin.jvm.internal.o.g(transformer, "transformer");
        kotlin.jvm.internal.o.g(iterator, "iterator");
        this.f384133a = sequence;
        this.f384134b = transformer;
        this.f384135c = iterator;
    }

    @Override // vk5.l
    public Iterator iterator() {
        return new h(this);
    }
}
