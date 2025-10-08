package bm5;

/* loaded from: classes14.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f17029a;

    /* renamed from: b, reason: collision with root package name */
    public int f17030b;

    /* renamed from: c, reason: collision with root package name */
    public int f17031c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17032d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f17033e;

    /* renamed from: f, reason: collision with root package name */
    public c0 f17034f;

    /* renamed from: g, reason: collision with root package name */
    public c0 f17035g;

    public c0() {
        this.f17029a = new byte[8192];
        this.f17033e = true;
        this.f17032d = false;
    }

    public final c0 a() {
        c0 c0Var = this.f17034f;
        if (c0Var == this) {
            c0Var = null;
        }
        c0 c0Var2 = this.f17035g;
        kotlin.jvm.internal.o.d(c0Var2);
        c0Var2.f17034f = this.f17034f;
        c0 c0Var3 = this.f17034f;
        kotlin.jvm.internal.o.d(c0Var3);
        c0Var3.f17035g = this.f17035g;
        this.f17034f = null;
        this.f17035g = null;
        return c0Var;
    }

    public final c0 b(c0 segment) {
        kotlin.jvm.internal.o.g(segment, "segment");
        segment.f17035g = this;
        segment.f17034f = this.f17034f;
        c0 c0Var = this.f17034f;
        kotlin.jvm.internal.o.d(c0Var);
        c0Var.f17035g = segment;
        this.f17034f = segment;
        return segment;
    }

    public final c0 c() {
        this.f17032d = true;
        return new c0(this.f17029a, this.f17030b, this.f17031c, true, false);
    }

    public final void d(c0 sink, int i16) {
        kotlin.jvm.internal.o.g(sink, "sink");
        if (!sink.f17033e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i17 = sink.f17031c;
        int i18 = i17 + i16;
        byte[] bArr = sink.f17029a;
        if (i18 > 8192) {
            if (sink.f17032d) {
                throw new IllegalArgumentException();
            }
            int i19 = sink.f17030b;
            if (i18 - i19 > 8192) {
                throw new IllegalArgumentException();
            }
            ph5.v.h(bArr, bArr, 0, i19, i17);
            sink.f17031c -= sink.f17030b;
            sink.f17030b = 0;
        }
        int i26 = sink.f17031c;
        int i27 = this.f17030b;
        ph5.v.h(this.f17029a, bArr, i26, i27, i27 + i16);
        sink.f17031c += i16;
        this.f17030b += i16;
    }

    public c0(byte[] data, int i16, int i17, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f17029a = data;
        this.f17030b = i16;
        this.f17031c = i17;
        this.f17032d = z16;
        this.f17033e = z17;
    }
}
