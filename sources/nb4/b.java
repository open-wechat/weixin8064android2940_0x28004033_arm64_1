package nb4;

import com.tencent.mm.plugin.vlog.model.p0;

/* loaded from: classes13.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f309648a;

    /* renamed from: b, reason: collision with root package name */
    public final int f309649b;

    /* renamed from: c, reason: collision with root package name */
    public final int f309650c;

    /* renamed from: d, reason: collision with root package name */
    public final p0 f309651d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f309652e;

    /* renamed from: f, reason: collision with root package name */
    public int f309653f;

    /* renamed from: g, reason: collision with root package name */
    public int f309654g;

    /* renamed from: h, reason: collision with root package name */
    public int f309655h;

    /* renamed from: i, reason: collision with root package name */
    public int f309656i;

    /* renamed from: j, reason: collision with root package name */
    public int f309657j;

    /* renamed from: k, reason: collision with root package name */
    public int f309658k;

    /* renamed from: l, reason: collision with root package name */
    public int f309659l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f309660m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f309661n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f309662o;

    public b(int i16, int i17, int i18, p0 material, boolean z16) {
        kotlin.jvm.internal.o.g(material, "material");
        this.f309648a = i16;
        this.f309649b = i17;
        this.f309650c = i18;
        this.f309651d = material;
        this.f309652e = z16;
        this.f309655h = -1;
        this.f309656i = -1;
        this.f309657j = -1;
        this.f309658k = -1;
    }

    public abstract void a(boolean z16);

    public abstract void b(long j16, boolean z16);

    public abstract void c();

    public abstract void d(long j16);

    public abstract void e();

    public abstract void f();

    public /* synthetic */ b(int i16, int i17, int i18, p0 p0Var, boolean z16, int i19, kotlin.jvm.internal.i iVar) {
        this(i16, i17, i18, p0Var, (i19 & 16) != 0 ? true : z16);
    }
}
