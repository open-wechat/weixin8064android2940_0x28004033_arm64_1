package l92;

import kotlin.jvm.internal.i;

/* loaded from: classes3.dex */
public final class h extends b75.b {

    /* renamed from: e, reason: collision with root package name */
    public int f296835e;

    /* renamed from: f, reason: collision with root package name */
    public final int f296836f;

    /* renamed from: g, reason: collision with root package name */
    public final int f296837g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f296838h;

    /* renamed from: i, reason: collision with root package name */
    public int f296839i;

    /* renamed from: j, reason: collision with root package name */
    public final int f296840j;

    /* renamed from: k, reason: collision with root package name */
    public final long f296841k;

    public /* synthetic */ h(float f16, float f17, float f18, float f19, int i16, int i17, int i18, boolean z16, int i19, int i26, long j16, int i27, i iVar) {
        this(f16, f17, f18, f19, (i27 & 16) != 0 ? 0 : i16, (i27 & 32) != 0 ? 0 : i17, (i27 & 64) != 0 ? 0 : i18, (i27 & 128) != 0 ? false : z16, (i27 & 256) != 0 ? 0 : i19, (i27 & 512) != 0 ? 0 : i26, (i27 & 1024) != 0 ? 0L : j16);
    }

    public final h a() {
        return new h(this.f13002a, this.f13003b, this.f13004c, this.f13005d, this.f296835e, this.f296836f, this.f296837g, this.f296838h, this.f296839i, this.f296840j, this.f296841k);
    }

    @Override // b75.b
    public String toString() {
        return "x:" + this.f13002a + ", y:" + this.f13003b + ", w:" + this.f13004c + ", h:" + this.f13005d + " zOrder: " + this.f296836f + ", force: " + this.f296837g + " location: " + this.f296835e + " isGrabLayout: " + this.f296838h + " us: " + this.f296839i + " st: " + this.f296840j + " mt: " + this.f296841k;
    }

    public h(float f16, float f17, float f18, float f19, int i16, int i17, int i18, boolean z16, int i19, int i26, long j16) {
        super(f16, f17, f18, f19);
        this.f296835e = i16;
        this.f296836f = i17;
        this.f296837g = i18;
        this.f296838h = z16;
        this.f296839i = i19;
        this.f296840j = i26;
        this.f296841k = j16;
    }
}
