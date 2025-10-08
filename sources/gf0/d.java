package gf0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class d implements Cloneable {

    /* renamed from: o, reason: collision with root package name */
    public static final Paint f237901o;

    /* renamed from: p, reason: collision with root package name */
    public static final Paint f237902p;

    /* renamed from: d, reason: collision with root package name */
    public final Path f237903d;

    /* renamed from: e, reason: collision with root package name */
    public final int f237904e;

    /* renamed from: f, reason: collision with root package name */
    public final float f237905f;

    /* renamed from: g, reason: collision with root package name */
    public final float f237906g = w55.g.b(5.0f);

    /* renamed from: h, reason: collision with root package name */
    public final float f237907h = w55.g.b(9.0f);

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f237908i = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public boolean f237909m = false;

    /* renamed from: n, reason: collision with root package name */
    public long f237910n;

    static {
        Paint paint = new Paint();
        f237901o = paint;
        Paint paint2 = new Paint();
        f237902p = paint2;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(-1);
    }

    public d(Path path, float f16, int i16) {
        this.f237905f = 1.0f;
        this.f237903d = path;
        this.f237905f = f16;
        this.f237904e = i16;
    }

    public void a(Canvas canvas) {
        Paint paint = f237901o;
        paint.setColor(this.f237904e);
        float f16 = this.f237906g;
        float f17 = this.f237905f;
        paint.setStrokeWidth(f16 * f17);
        Paint paint2 = f237902p;
        paint2.setStrokeWidth(this.f237907h * f17);
        boolean z16 = this.f237909m;
        Path path = this.f237903d;
        if (z16) {
            paint.setAlpha(150);
            canvas.drawPath(path, paint2);
        } else {
            paint.setAlpha(255);
        }
        if (path.isEmpty()) {
            return;
        }
        canvas.drawPath(path, paint);
    }
}
