package n43;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class l implements k {

    /* renamed from: a, reason: collision with root package name */
    public final View f308687a;

    public l(View view) {
        o.g(view, "view");
        this.f308687a = view;
    }

    @Override // n43.k
    public boolean a(MotionEvent event) {
        o.g(event, "event");
        int rawX = (int) event.getRawX();
        int rawY = (int) event.getRawY();
        Rect rect = new Rect();
        View view = this.f308687a;
        view.getGlobalVisibleRect(rect);
        return view.getVisibility() == 0 && view.isEnabled() && rect.contains(rawX, rawY);
    }
}
