package rb;

import android.view.View;
import p55.l;

/* loaded from: classes12.dex */
public final class a implements l {
    @Override // p55.l
    public void a(View view, int i16) {
        if (view == null) {
            return;
        }
        view.setTranslationX(i16);
    }

    @Override // p55.l
    public int b(View view) {
        return -(view != null ? view.getWidth() : 0);
    }

    @Override // p55.l
    public int c(View view) {
        if (view != null) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // p55.l
    public int d(View view) {
        if (view != null) {
            return (int) view.getTranslationX();
        }
        return 0;
    }
}
