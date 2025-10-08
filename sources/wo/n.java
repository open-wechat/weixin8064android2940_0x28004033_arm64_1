package wo;

import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public final View f394078a;

    /* renamed from: b, reason: collision with root package name */
    public final RectF f394079b = new RectF();

    /* renamed from: c, reason: collision with root package name */
    public final Paint f394080c = new Paint();

    public n(View view) {
        if (view == null) {
            throw new IllegalArgumentException("itemView may not be null");
        }
        this.f394078a = view;
    }

    public int a() {
        return this.f394078a.getMeasuredHeight();
    }

    public int b() {
        return this.f394078a.getMeasuredWidth();
    }

    public final View c(View view, float f16, float f17) {
        RectF rectF = new RectF();
        Iterator<View> it = view.getTouchables().iterator();
        boolean z16 = false;
        View viewC = null;
        while (it.hasNext()) {
            View next = it.next();
            float x16 = next.getX();
            float y16 = next.getY();
            rectF.set(x16, y16, next.getMeasuredWidth() + x16, next.getMeasuredWidth() + y16);
            if (rectF.contains(f16, f17)) {
                if (next.equals(view)) {
                    z16 = true;
                } else {
                    if (!(next instanceof ViewGroup)) {
                        return next;
                    }
                    viewC = c(view, f16 - x16, f17 - f16);
                }
            }
        }
        return (z16 && viewC == null) ? view : viewC;
    }

    public View d(xo.m mVar) {
        Point point = mVar.f425684b;
        return c(this.f394078a, point.x - mVar.f425686d, point.y - mVar.f425687e);
    }

    public void e(int i16, int i17) {
        this.f394078a.measure(i16, i17);
    }

    public void f() {
    }
}
