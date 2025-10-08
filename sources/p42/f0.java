package p42;

/* loaded from: classes9.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public t f324252a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f324253b;

    /* renamed from: c, reason: collision with root package name */
    public final int f324254c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f324255d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f324256e;

    public f0(t renderNodeType, boolean z16, int i16, boolean z17) {
        kotlin.jvm.internal.o.g(renderNodeType, "renderNodeType");
        this.f324252a = renderNodeType;
        this.f324253b = z16;
        this.f324254c = i16;
        this.f324255d = z17;
    }

    public static f0 a(f0 f0Var, boolean z16, int i16, boolean z17, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            z16 = f0Var.f324253b;
        }
        if ((i17 & 2) != 0) {
            i16 = f0Var.f324254c;
        }
        if ((i17 & 4) != 0) {
            z17 = f0Var.f324255d;
        }
        return new f0(f0Var.f324252a, z16, i16, z17);
    }

    public String toString() {
        return "renderNodeType=" + this.f324252a + ",isClientThumbnail=" + this.f324253b + ",maxWidth=" + this.f324254c + ",dropOverSizeRedDot=" + this.f324255d + ",isCalculate=" + this.f324256e;
    }
}
