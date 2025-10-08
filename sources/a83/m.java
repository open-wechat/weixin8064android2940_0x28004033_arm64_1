package a83;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class m extends th5.a {

    /* renamed from: e, reason: collision with root package name */
    public static final l f1590e = new l(null);

    /* renamed from: f, reason: collision with root package name */
    public static final m f1591f = new m(g.f1587a);

    /* renamed from: g, reason: collision with root package name */
    public static final m f1592g = new m(j.f1589a);

    /* renamed from: d, reason: collision with root package name */
    public final k f1593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(k strategy) {
        super(f1590e);
        o.g(strategy, "strategy");
        this.f1593d = strategy;
    }

    public String toString() {
        return "PreferDispatchStrategyElement()";
    }
}
