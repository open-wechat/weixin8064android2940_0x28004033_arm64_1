package ut1;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes10.dex */
public final class g extends k {

    /* renamed from: b */
    public static final g f375588b = new g();

    public g() {
        super(null);
    }

    @Override // ut1.k
    public boolean a(Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(rect, "rect");
        int i19 = rect.right;
        return i19 - i18 < i16 && i19 + i18 > i16 && rect.top < i17 && rect.bottom > i17;
    }

    @Override // ut1.k
    public void b(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        rect.right = ji5.p.f(rect.right + i16, rect.left + i18, view.getWidth() - view.getPaddingRight());
    }

    @Override // ut1.k
    public void c(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        int width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        int iWidth = rect.width() + (i17 * 2);
        boolean z16 = false;
        if (i18 <= iWidth && iWidth <= width) {
            z16 = true;
        }
        if (z16) {
            rect.left -= i16;
            rect.top -= i16;
            rect.right += i16;
            rect.bottom += i16;
        }
    }
}
