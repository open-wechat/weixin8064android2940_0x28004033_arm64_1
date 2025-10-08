package y3;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;

/* loaded from: classes10.dex */
public class i extends j {
    @Override // y3.j
    public void a(int i16, int i17, int i18, Rect rect, Rect rect2) {
        Gravity.apply(i16, i17, i18, rect, rect2, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        d();
        outline.setRoundRect(this.f428842h, this.f428841g);
    }
}
