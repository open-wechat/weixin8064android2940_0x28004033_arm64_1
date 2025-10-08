package n43;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class i implements k {

    /* renamed from: a, reason: collision with root package name */
    public final View f308683a;

    /* renamed from: b, reason: collision with root package name */
    public final j f308684b;

    public i(View view, j hitExt) {
        o.g(view, "view");
        o.g(hitExt, "hitExt");
        this.f308683a = view;
        this.f308684b = hitExt;
    }

    @Override // n43.k
    public boolean a(MotionEvent event) {
        o.g(event, "event");
        int rawX = (int) event.getRawX();
        int rawY = (int) event.getRawY();
        Rect rect = new Rect();
        View view = this.f308683a;
        view.getGlobalVisibleRect(rect);
        int i16 = rect.left;
        j jVar = this.f308684b;
        jVar.getClass();
        int i17 = rect.top;
        int i18 = jVar.f308685a;
        int i19 = rect.right + 0;
        int i26 = rect.bottom;
        int i27 = jVar.f308686b;
        boolean z16 = view.getVisibility() == 0 && view.isEnabled() && new Rect(i16 - 0, i17 - i18, i19, i26 + i27).contains(rawX, rawY);
        if (z16) {
            Rect rect2 = new Rect();
            view.getHitRect(rect2);
            rect2.top -= i18;
            rect2.bottom += i27;
            rect2.left -= 0;
            rect2.right += 0;
            Object parent = view.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                view2.setTouchDelegate(new TouchDelegate(rect2, view));
            }
        }
        return z16;
    }
}
