package x73;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: f, reason: collision with root package name */
    public static int f421258f;

    /* renamed from: a, reason: collision with root package name */
    public final String f421259a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f421260b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f421261c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f421262d;

    /* renamed from: e, reason: collision with root package name */
    public um0.h f421263e;

    public f(int i16, int i17, kotlin.jvm.internal.i iVar) {
        if ((i17 & 1) != 0) {
            i16 = f421258f;
            f421258f = i16 + 1;
        }
        this.f421259a = "MicroMsg.MTR.GLHandlerThread-" + i16;
        this.f421261c = oh5.h.a(new e(i16));
        this.f421262d = oh5.h.a(new d(this));
    }
}
