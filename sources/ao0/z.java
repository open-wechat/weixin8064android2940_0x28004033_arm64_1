package ao0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;

/* loaded from: classes6.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public lo0.j f8234a;

    public final void a(boolean z16, MovieTitleSegment movieTitleSegment) {
        lo0.j jVar;
        View view;
        ViewGroup viewGroup;
        String strP0;
        View view2;
        if (z16) {
            lo0.j jVar2 = this.f8234a;
            if (jVar2 == null || (view2 = jVar2.f298891a) == null) {
                return;
            }
            ViewParent parent = view2.getParent();
            viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view2);
                return;
            }
            return;
        }
        boolean z17 = false;
        if (movieTitleSegment != null && (strP0 = movieTitleSegment.P0()) != null) {
            if (strP0.length() > 0) {
                z17 = true;
            }
        }
        if (!z17 || (jVar = this.f8234a) == null || (view = jVar.f298891a) == null) {
            return;
        }
        ViewParent parent2 = view.getParent();
        viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }
}
