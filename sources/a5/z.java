package a5;

import kotlinx.coroutines.flow.l2;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f1099a;

    /* renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j f1100b;

    /* renamed from: c, reason: collision with root package name */
    public final x0 f1101c;

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j f1102d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f1103e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.p f1104f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1105g;

    public z(x0 scope, int i16, kotlinx.coroutines.flow.j source, boolean z16, di5.p onEach, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 0 : i16;
        z16 = (i17 & 8) != 0 ? false : z16;
        z17 = (i17 & 32) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(onEach, "onEach");
        this.f1101c = scope;
        this.f1102d = source;
        this.f1103e = z16;
        this.f1104f = onEach;
        this.f1105g = z17;
        this.f1099a = oh5.h.b(oh5.i.f319903d, new s(this, i16));
        this.f1100b = new l2(new y(this, null));
    }
}
