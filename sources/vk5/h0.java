package vk5;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class h0 implements l {

    /* renamed from: a */
    public final l f384131a;

    /* renamed from: b */
    public final di5.p f384132b;

    public h0(l sequence, di5.p transformer) {
        kotlin.jvm.internal.o.g(sequence, "sequence");
        kotlin.jvm.internal.o.g(transformer, "transformer");
        this.f384131a = sequence;
        this.f384132b = transformer;
    }

    @Override // vk5.l
    public Iterator iterator() {
        return new g0(this);
    }
}
