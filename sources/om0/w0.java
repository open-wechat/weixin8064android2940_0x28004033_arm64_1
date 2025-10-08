package om0;

/* loaded from: classes13.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f320820a;

    /* renamed from: b, reason: collision with root package name */
    public int f320821b;

    /* renamed from: c, reason: collision with root package name */
    public final b1 f320822c;

    /* renamed from: d, reason: collision with root package name */
    public final km0.a f320823d;

    /* renamed from: e, reason: collision with root package name */
    public int f320824e;

    /* renamed from: f, reason: collision with root package name */
    public final String f320825f;

    /* renamed from: g, reason: collision with root package name */
    public final int f320826g;

    /* renamed from: h, reason: collision with root package name */
    public final String f320827h;

    /* renamed from: i, reason: collision with root package name */
    public final int f320828i;

    /* renamed from: j, reason: collision with root package name */
    public final int f320829j;

    /* renamed from: k, reason: collision with root package name */
    public di5.l f320830k;

    /* renamed from: l, reason: collision with root package name */
    public final di5.p f320831l;

    /* renamed from: m, reason: collision with root package name */
    public final di5.q f320832m;

    /* renamed from: n, reason: collision with root package name */
    public final di5.l f320833n;

    /* renamed from: o, reason: collision with root package name */
    public final di5.a f320834o;

    public w0(b1 mixMuxerController, km0.a aVar, String outputFilePath, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(mixMuxerController, "mixMuxerController");
        kotlin.jvm.internal.o.g(outputFilePath, "outputFilePath");
        this.f320820a = "MicroMsg.RemuxerCallback";
        this.f320825f = "";
        this.f320827h = "";
        this.f320831l = new v0(this);
        this.f320832m = new s0(this);
        this.f320833n = new u0(this);
        this.f320834o = new t0(this);
        this.f320827h = outputFilePath + '_' + System.currentTimeMillis() + ".mp4";
        this.f320822c = mixMuxerController;
        this.f320823d = aVar;
        this.f320825f = outputFilePath;
        this.f320828i = i17;
        this.f320829j = i18;
        this.f320826g = i16;
    }
}
