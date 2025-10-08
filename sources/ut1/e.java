package ut1;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes10.dex */
public final class e extends k {

    /* renamed from: b */
    public static final e f375582b = new e();

    public e() {
        super(null);
    }

    @Override // ut1.k
    public boolean a(Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(rect, "rect");
        int i19 = rect.left;
        return i19 - i18 < i16 && i19 + i18 > i16 && rect.top < i17 && rect.bottom > i17;
    }

    @Override // ut1.k
    public void b(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        rect.left = ji5.p.f(rect.left + i16, view.getPaddingLeft(), rect.right - i18);
    }

    @Override // ut1.k
    public void c(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        int width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        int iWidth = rect.width() - (i16 * 2);
        boolean z16 = false;
        if (i18 <= iWidth && iWidth <= width) {
            z16 = true;
        }
        if (z16) {
            int i19 = rect.left + i16;
            rect.left = i19;
            rect.top += i16;
            rect.right = i19 - i16;
            rect.bottom -= i16;
        }
    }
}
