package h12;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f257972d;

    public a(View view) {
        this.f257972d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f257972d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            int i16 = layoutParams.width;
            if (i16 > 0) {
                layoutParams.width = (int) (i16 * is4.a.j(view.getContext()));
            }
            int i17 = layoutParams.height;
            if (i17 > 0) {
                layoutParams.height = (int) (i17 * is4.a.j(view.getContext()));
            }
        }
    }
}
