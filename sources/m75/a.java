package m75;

import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f303025c;

    /* renamed from: d, reason: collision with root package name */
    public static final a f303026d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f303027e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f303028f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f303029g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f303030h;

    /* renamed from: i, reason: collision with root package name */
    public static final a[] f303031i;

    /* renamed from: a, reason: collision with root package name */
    public final int f303032a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f303033b;

    static {
        a aVar = new a(0, false);
        f303025c = aVar;
        a aVar2 = new a(1, true);
        a aVar3 = new a(2, false);
        f303026d = aVar3;
        a aVar4 = new a(3, true);
        a aVar5 = new a(4, false);
        f303027e = aVar5;
        a aVar6 = new a(5, true);
        a aVar7 = new a(6, false);
        f303028f = aVar7;
        a aVar8 = new a(7, true);
        a aVar9 = new a(8, false);
        f303029g = aVar9;
        a aVar10 = new a(9, true);
        f303030h = aVar10;
        f303031i = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, new a(10, false), new a(10, true)};
    }

    public a(int i16, boolean z16) {
        this.f303032a = i16;
        this.f303033b = z16;
    }

    public final boolean a(a status) {
        o.g(status, "status");
        int i16 = this.f303032a;
        int i17 = status.f303032a;
        return i16 < i17 || ((!this.f303033b || f303030h == this) && i16 == i17);
    }
}
