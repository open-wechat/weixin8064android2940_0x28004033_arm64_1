package vk5;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class j0 implements l {

    /* renamed from: a, reason: collision with root package name */
    public final l f384141a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f384142b;

    public j0(l sequence, di5.l transformer) {
        kotlin.jvm.internal.o.g(sequence, "sequence");
        kotlin.jvm.internal.o.g(transformer, "transformer");
        this.f384141a = sequence;
        this.f384142b = transformer;
    }

    @Override // vk5.l
    public Iterator iterator() {
        return new i0(this);
    }
}
