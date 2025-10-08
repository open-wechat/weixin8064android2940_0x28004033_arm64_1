package gf0;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes13.dex */
public class c implements Cloneable {

    /* renamed from: i, reason: collision with root package name */
    public static final float f237886i;

    /* renamed from: m, reason: collision with root package name */
    public static final float f237887m;

    /* renamed from: n, reason: collision with root package name */
    public static final Path f237888n;

    /* renamed from: o, reason: collision with root package name */
    public static final Path f237889o;

    /* renamed from: p, reason: collision with root package name */
    public static final Paint f237890p;

    /* renamed from: q, reason: collision with root package name */
    public static final Paint f237891q;

    /* renamed from: r, reason: collision with root package name */
    public static final Paint f237892r;

    /* renamed from: s, reason: collision with root package name */
    public static final Paint f237893s;

    /* renamed from: t, reason: collision with root package name */
    public static final Paint f237894t;

    /* renamed from: u, reason: collision with root package name */
    public static final Rect f237895u;

    /* renamed from: d, reason: collision with root package name */
    public Rect f237896d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f237897e;

    /* renamed from: f, reason: collision with root package name */
    public final Matrix f237898f;

    /* renamed from: g, reason: collision with root package name */
    public int f237899g;

    /* renamed from: h, reason: collision with root package name */
    public int f237900h;

    static {
        int dimension = (int) a3.f181964e.getDimension(R.dimen.f36960pn);
        int dimension2 = (int) a3.f181964e.getDimension(R.dimen.f36959pm);
        float dimension3 = a3.f181964e.getDimension(R.dimen.f37073sp);
        f237886i = dimension3;
        f237887m = a3.f181964e.getDimension(R.dimen.f37072so);
        f237888n = new Path();
        f237889o = new Path();
        Paint paint = new Paint();
        f237890p = paint;
        Paint paint2 = new Paint();
        f237891q = paint2;
        Paint paint3 = new Paint();
        f237892r = paint3;
        Paint paint4 = new Paint();
        f237893s = paint4;
        Paint paint5 = new Paint();
        f237894t = paint5;
        f237895u = new Rect();
        paint3.setColor(-16777216);
        paint.setColor(-1);
        paint.setStrokeWidth(dimension);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint4.set(paint);
        paint4.setStrokeWidth(dimension2);
        paint5.set(paint);
        paint5.setStrokeWidth(dimension3);
        paint2.set(paint);
        paint2.setStrokeWidth(dimension * 7);
        paint2.setColor(549174203);
    }

    public c(Rect rect) {
        new Rect();
        this.f237897e = new Rect();
        this.f237898f = new Matrix();
        this.f237899g = 1;
        this.f237900h = 1;
        this.f237896d = rect;
    }

    public Object clone() {
        return super.clone();
    }

    public c() {
        new Rect();
        this.f237897e = new Rect();
        this.f237898f = new Matrix();
        this.f237899g = 1;
        this.f237900h = 1;
    }
}
