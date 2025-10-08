package rb;

import android.view.View;
import p55.l;

/* loaded from: classes3.dex */
public final class c implements l {
    @Override // p55.l
    public void a(View view, int i16) {
        if (view == null) {
            return;
        }
        float fAbs = Math.abs(i16) / view.getHeight();
        if (i16 > 0) {
            view.setPivotY(0.0f);
        } else {
            view.setPivotY(view.getHeight());
        }
        view.setScaleY(1 + fAbs);
    }

    @Override // p55.l
    public int b(View view) {
        return -(view != null ? view.getHeight() : 0);
    }

    @Override // p55.l
    public int c(View view) {
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    @Override // p55.l
    public int d(View view) {
        if (view == null) {
            return 0;
        }
        float scaleY = (view.getScaleY() - 1) * view.getHeight();
        return view.getPivotY() > 0.0f ? -((int) scaleY) : (int) scaleY;
    }
}
