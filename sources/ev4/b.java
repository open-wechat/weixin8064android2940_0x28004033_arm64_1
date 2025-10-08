package ev4;

import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;

/* loaded from: classes12.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f224288a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final a f224289b = new a();

    /* renamed from: c, reason: collision with root package name */
    public static final a f224290c = new a();

    /* renamed from: d, reason: collision with root package name */
    public static final a f224291d = new a();

    /* renamed from: e, reason: collision with root package name */
    public static final float[] f224292e = new float[9];

    public static synchronized Paint a(Looper looper, Paint paint) {
        Paint paint2;
        a aVar = f224288a;
        paint2 = (Paint) aVar.a(looper);
        if (paint2 == null) {
            paint2 = new Paint();
        } else {
            paint2.reset();
        }
        if (paint != null) {
            paint2.set(paint);
        }
        aVar.c(looper, paint2);
        return paint2;
    }

    public static synchronized Path b(Looper looper, Path path) {
        Path path2;
        a aVar = f224291d;
        path2 = (Path) aVar.a(looper);
        if (path2 == null) {
            path2 = new Path();
        } else {
            path2.reset();
        }
        if (path != null) {
            path2.set(path);
        }
        aVar.c(looper, path2);
        return path2;
    }
}
