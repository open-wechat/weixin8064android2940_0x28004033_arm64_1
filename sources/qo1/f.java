package qo1;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: f, reason: collision with root package name */
    public static int f338356f;

    /* renamed from: a, reason: collision with root package name */
    public final String f338357a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f338358b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f338359c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f338360d;

    /* renamed from: e, reason: collision with root package name */
    public um0.h f338361e;

    public f(int i16, int i17, kotlin.jvm.internal.i iVar) {
        if ((i17 & 1) != 0) {
            i16 = f338356f;
            f338356f = i16 + 1;
        }
        this.f338357a = "MicroMsg.MTR.GLHandlerThread-" + i16;
        this.f338359c = oh5.h.a(new e(i16));
        this.f338360d = oh5.h.a(new d(this));
    }
}
