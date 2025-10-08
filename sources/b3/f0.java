package b3;

/* loaded from: classes12.dex */
public final class f0 implements g0 {

    /* renamed from: d, reason: collision with root package name */
    public final Object f11463d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f11464e;

    public f0(Object value, boolean z16) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f11463d = value;
        this.f11464e = z16;
    }

    @Override // b3.g0
    public boolean a() {
        return this.f11464e;
    }

    @Override // j1.d5
    public Object getValue() {
        return this.f11463d;
    }

    public /* synthetic */ f0(Object obj, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(obj, (i16 & 2) != 0 ? true : z16);
    }
}
