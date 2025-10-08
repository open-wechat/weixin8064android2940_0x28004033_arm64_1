package nb4;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f309676a;

    /* renamed from: b, reason: collision with root package name */
    public final int f309677b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f309678c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f309679d;

    /* renamed from: e, reason: collision with root package name */
    public final r f309680e;

    /* renamed from: f, reason: collision with root package name */
    public rm0.b f309681f;

    /* renamed from: g, reason: collision with root package name */
    public t f309682g;

    /* renamed from: h, reason: collision with root package name */
    public di5.p f309683h;

    /* renamed from: i, reason: collision with root package name */
    public di5.l f309684i;

    /* renamed from: j, reason: collision with root package name */
    public di5.l f309685j;

    /* renamed from: k, reason: collision with root package name */
    public final float f309686k;

    /* renamed from: l, reason: collision with root package name */
    public final float f309687l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f309688m;

    /* renamed from: n, reason: collision with root package name */
    public long f309689n;

    /* renamed from: o, reason: collision with root package name */
    public int f309690o;

    /* renamed from: p, reason: collision with root package name */
    public final int f309691p;

    /* renamed from: q, reason: collision with root package name */
    public final int f309692q;

    /* renamed from: r, reason: collision with root package name */
    public Rect f309693r;

    public i(int i16, int i17, boolean z16, boolean z17) {
        this.f309676a = i16;
        this.f309677b = i17;
        this.f309678c = z16;
        this.f309679d = z17;
        this.f309680e = new r(z17);
        this.f309686k = 1.0f;
        this.f309687l = 1.0f;
        this.f309689n = -1L;
    }

    public static void a(i iVar, Bitmap bitmap, boolean z16, di5.a aVar, int i16, Object obj) {
        t tVar;
        Bitmap bitmap2 = (i16 & 1) != 0 ? null : bitmap;
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        di5.a aVar2 = (i16 & 4) != 0 ? null : aVar;
        if (iVar.f309688m && (tVar = iVar.f309682g) != null) {
            tVar.b(new c(iVar, tVar, bitmap2, z17, aVar2));
        }
    }

    public final void b(Rect rect) {
        if (rect != null) {
            m2.j("MicroMsg.VLogDirector", "setCropRect:" + rect + ", width:" + this.f309676a + ", height:" + this.f309677b + ", textureWidth:" + this.f309691p + ", textureHeight:" + this.f309692q, null);
            Rect rect2 = new Rect(rect);
            this.f309693r = rect2;
            rm0.b bVar = this.f309681f;
            if (bVar != null) {
                bVar.f346947q = rect2;
            }
        }
    }

    public final void c(int i16, int i17) {
        r rVar = this.f309680e;
        rVar.getClass();
        rVar.f309724g = 1000 / i16;
        rVar.f309725h = 1000 / i17;
        m2.j("MicroMsg.VLogScriptReader", "videoPtsStep :" + rVar.f309724g + " imagePtsStep:" + rVar.f309725h, null);
    }

    public final void d(t vLogSurface) {
        kotlin.jvm.internal.o.g(vLogSurface, "vLogSurface");
        m2.j("MicroMsg.VLogDirector", hashCode() + " setSurface", null);
        this.f309682g = vLogSurface;
        vLogSurface.b(new h(this, vLogSurface));
    }

    public i(int i16, int i17, int i18, int i19, float f16, float f17, boolean z16, boolean z17) {
        this(i16, i17, z16, z17);
        this.f309686k = f16;
        this.f309687l = f17;
        this.f309691p = i18;
        this.f309692q = i19;
        m2.j("MicroMsg.VLogDirector", "create VLogDirector, scale:[" + f16 + ", " + f17 + "], texture:[" + i18 + ", " + i19 + ']', null);
    }
}
