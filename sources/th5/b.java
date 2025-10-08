package th5;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class b implements j {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f364631d;

    /* renamed from: e, reason: collision with root package name */
    public final j f364632e;

    public b(j baseKey, di5.l safeCast) {
        o.g(baseKey, "baseKey");
        o.g(safeCast, "safeCast");
        this.f364631d = safeCast;
        this.f364632e = baseKey instanceof b ? ((b) baseKey).f364632e : baseKey;
    }
}
