package to1;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class m extends th5.a {

    /* renamed from: e, reason: collision with root package name */
    public static final l f366161e = new l(null);

    /* renamed from: f, reason: collision with root package name */
    public static final m f366162f = new m(g.f366158a);

    /* renamed from: d, reason: collision with root package name */
    public final k f366163d;

    static {
        new m(j.f366160a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(k strategy) {
        super(f366161e);
        o.g(strategy, "strategy");
        this.f366163d = strategy;
    }

    public String toString() {
        return "PreferDispatchStrategyElement()";
    }
}
