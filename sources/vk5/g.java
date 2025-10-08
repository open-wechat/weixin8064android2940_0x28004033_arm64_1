package vk5;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class g implements l {

    /* renamed from: a, reason: collision with root package name */
    public final l f384121a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f384122b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f384123c;

    public g(l sequence, boolean z16, di5.l predicate) {
        kotlin.jvm.internal.o.g(sequence, "sequence");
        kotlin.jvm.internal.o.g(predicate, "predicate");
        this.f384121a = sequence;
        this.f384122b = z16;
        this.f384123c = predicate;
    }

    @Override // vk5.l
    public Iterator iterator() {
        return new f(this);
    }
}
