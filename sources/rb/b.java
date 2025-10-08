package rb;

import android.view.View;
import p55.l;

/* loaded from: classes3.dex */
public final class b implements l {
    @Override // p55.l
    public void a(View view, int i16) {
        if (view == null) {
            return;
        }
        view.setTranslationY(i16);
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
        if (view != null) {
            return (int) view.getTranslationY();
        }
        return 0;
    }
}
