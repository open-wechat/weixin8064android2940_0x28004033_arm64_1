package y45;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.ui.ok;

/* loaded from: classes3.dex */
public final class r1 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final int f429918a;

    public r1(int i16) {
        this.f429918a = i16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        RectF rectF = new RectF(0.0f, 0.0f, view != null ? view.getMeasuredWidth() : 0.0f, view != null ? view.getMeasuredHeight() : 0.0f);
        int i16 = Build.VERSION.SDK_INT;
        int i17 = this.f429918a;
        if (i16 > 31) {
            if (outline != null) {
                outline.setPath(ok.c(rectF, i17, i17, i17, i17, 0.6f));
            }
        } else if (outline != null) {
            Rect rect = new Rect();
            rectF.roundOut(rect);
            outline.setRoundRect(rect, i17);
        }
    }
}
