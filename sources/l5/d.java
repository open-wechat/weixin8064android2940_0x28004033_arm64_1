package l5;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes12.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final RectF f295776a = new RectF();

    /* renamed from: b, reason: collision with root package name */
    public final Paint f295777b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f295778c;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f295779d;

    /* renamed from: e, reason: collision with root package name */
    public float f295780e;

    /* renamed from: f, reason: collision with root package name */
    public float f295781f;

    /* renamed from: g, reason: collision with root package name */
    public float f295782g;

    /* renamed from: h, reason: collision with root package name */
    public float f295783h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f295784i;

    /* renamed from: j, reason: collision with root package name */
    public int f295785j;

    /* renamed from: k, reason: collision with root package name */
    public float f295786k;

    /* renamed from: l, reason: collision with root package name */
    public float f295787l;

    /* renamed from: m, reason: collision with root package name */
    public float f295788m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f295789n;

    /* renamed from: o, reason: collision with root package name */
    public Path f295790o;

    /* renamed from: p, reason: collision with root package name */
    public float f295791p;

    /* renamed from: q, reason: collision with root package name */
    public float f295792q;

    /* renamed from: r, reason: collision with root package name */
    public int f295793r;

    /* renamed from: s, reason: collision with root package name */
    public int f295794s;

    /* renamed from: t, reason: collision with root package name */
    public int f295795t;

    /* renamed from: u, reason: collision with root package name */
    public int f295796u;

    public d() {
        Paint paint = new Paint();
        this.f295777b = paint;
        Paint paint2 = new Paint();
        this.f295778c = paint2;
        Paint paint3 = new Paint();
        this.f295779d = paint3;
        this.f295780e = 0.0f;
        this.f295781f = 0.0f;
        this.f295782g = 0.0f;
        this.f295783h = 5.0f;
        this.f295791p = 1.0f;
        this.f295795t = 255;
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint3.setColor(0);
    }

    public void a(int i16) {
        this.f295785j = i16;
        this.f295796u = this.f295784i[i16];
    }
}
