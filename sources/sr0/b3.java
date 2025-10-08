package sr0;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class b3 {

    /* renamed from: a, reason: collision with root package name */
    public final RectF f358032a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f358033b;

    /* renamed from: c, reason: collision with root package name */
    public final Path f358034c;

    /* renamed from: d, reason: collision with root package name */
    public float f358035d;

    /* renamed from: e, reason: collision with root package name */
    public float f358036e;

    public b3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f358032a = new RectF();
        Paint paint = new Paint(1);
        Object obj = u3.j.f369215a;
        paint.setColor(u3.f.a(context, R.color.ac9));
        paint.setStyle(Paint.Style.FILL);
        this.f358033b = paint;
        this.f358034c = new Path();
    }
}
