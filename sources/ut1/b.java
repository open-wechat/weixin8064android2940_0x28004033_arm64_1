package ut1;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes10.dex */
public final class b extends k {

    /* renamed from: b */
    public static final b f375567b = new b();

    public b() {
        super(null);
    }

    @Override // ut1.k
    public boolean a(Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(rect, "rect");
        int i19 = rect.bottom;
        return i19 - i18 < i17 && i19 + i18 > i17 && rect.left < i16 && rect.right > i16;
    }

    @Override // ut1.k
    public void b(View view, Rect rect, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(rect, "rect");
        rect.bottom = ji5.p.f(rect.bottom + i17, rect.top + i18, view.getHeight() - view.getPaddingBottom());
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
            rect.left -= i17;
            rect.top -= i17;
            rect.right += i17;
            rect.bottom += i17;
        }
    }
}
