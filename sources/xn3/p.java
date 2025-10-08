package xn3;

import android.graphics.Point;

/* loaded from: classes13.dex */
public final class p extends a {

    /* renamed from: f, reason: collision with root package name */
    public final c0 f425571f;

    /* renamed from: g, reason: collision with root package name */
    public final int f425572g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f425573h;

    /* renamed from: i, reason: collision with root package name */
    public final int f425574i;

    /* renamed from: j, reason: collision with root package name */
    public final int f425575j;

    /* renamed from: k, reason: collision with root package name */
    public final int f425576k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f425577l;

    /* renamed from: m, reason: collision with root package name */
    public int f425578m;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f425579n;

    /* renamed from: o, reason: collision with root package name */
    public Point f425580o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(c0 scanProductRequestInfo, int i16, byte[] uploadImageData, int i17, int i18, int i19) {
        super(i16, scanProductRequestInfo);
        kotlin.jvm.internal.o.g(scanProductRequestInfo, "scanProductRequestInfo");
        kotlin.jvm.internal.o.g(uploadImageData, "uploadImageData");
        this.f425571f = scanProductRequestInfo;
        this.f425572g = i16;
        this.f425573h = uploadImageData;
        this.f425574i = i17;
        this.f425575j = i18;
        this.f425576k = i19;
        this.f425577l = true;
        this.f425580o = new Point(0, 0);
    }

    @Override // xn3.a
    public int a() {
        return this.f425572g;
    }
}
