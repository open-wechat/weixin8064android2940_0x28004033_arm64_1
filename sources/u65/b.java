package u65;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final a f370390a;

    /* renamed from: b, reason: collision with root package name */
    public final a f370391b;

    /* renamed from: c, reason: collision with root package name */
    public final a f370392c;

    /* renamed from: d, reason: collision with root package name */
    public final a f370393d;

    public b(a topLeft, a topRight, a bottomLeft, a bottomRight) {
        o.g(topLeft, "topLeft");
        o.g(topRight, "topRight");
        o.g(bottomLeft, "bottomLeft");
        o.g(bottomRight, "bottomRight");
        this.f370390a = topLeft;
        this.f370391b = topRight;
        this.f370392c = bottomLeft;
        this.f370393d = bottomRight;
    }

    public String toString() {
        this.f370390a.getClass();
        this.f370391b.getClass();
        this.f370392c.getClass();
        this.f370393d.getClass();
        return "CornerRadius{topLeft: -1.0, topRight: -1.0, bottomLeft: -1.0, bottomRight: -1.0}";
    }
}
