package c55;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.ui.ok;

/* loaded from: classes3.dex */
public final class a extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final int f19705a;

    public a(int i16) {
        this.f19705a = i16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        int i16 = Build.VERSION.SDK_INT;
        int i17 = this.f19705a;
        if (i16 > 31) {
            RectF rectF = new RectF(0.0f, 0.0f, view != null ? view.getMeasuredWidth() : 0.0f, view != null ? view.getMeasuredHeight() : 0.0f);
            if (outline != null) {
                outline.setPath(ok.c(rectF, i17, i17, i17, i17, 0.6f));
                return;
            }
            return;
        }
        Rect rect = new Rect(0, 0, view != null ? view.getMeasuredWidth() : 0, view != null ? view.getMeasuredHeight() : 0);
        if (outline != null) {
            outline.setRoundRect(rect, i17);
        }
    }
}
