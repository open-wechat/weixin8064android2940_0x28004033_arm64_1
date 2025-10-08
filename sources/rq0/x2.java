package rq0;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.widgets.MovieComposingPlayerCoverView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class x2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348473d;

    public x2(c5 c5Var) {
        this.f348473d = c5Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        b7 b7Var = (b7) obj;
        Objects.toString(b7Var);
        c5 c5Var = this.f348473d;
        Resources resourcesA = js4.m.a(c5Var.getContext());
        if ((b7Var == null ? -1 : w2.f348446a[b7Var.ordinal()]) != 1) {
            ImageView imageView = c5Var.L;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("playButton");
                throw null;
            }
            imageView.setContentDescription(resourcesA.getString(R.string.mbu));
            ImageView imageView2 = c5Var.L;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("playButton");
                throw null;
            }
            ThreadLocal threadLocal = w3.q.f388726a;
            imageView2.setImageDrawable(w3.l.a(resourcesA, R.drawable.cn8, null));
            return;
        }
        ImageView imageView3 = c5Var.L;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("playButton");
            throw null;
        }
        imageView3.setContentDescription(resourcesA.getString(R.string.mbt));
        ImageView imageView4 = c5Var.L;
        if (imageView4 == null) {
            kotlin.jvm.internal.o.o("playButton");
            throw null;
        }
        ThreadLocal threadLocal2 = w3.q.f388726a;
        imageView4.setImageDrawable(w3.l.a(resourcesA, R.drawable.cll, null));
        if (c5Var.m4().f65262f.f64646d) {
            MovieTitleSegment movieTitleSegmentE4 = c5Var.L3().e4();
            MovieComposingPlayerCoverView rootView = c5Var.n4();
            y4 y4Var = new y4(c5Var);
            z4 z4Var = new z4(c5Var);
            a5 a5Var = new a5(c5Var);
            ao0.z zVar = c5Var.P;
            zVar.getClass();
            kotlin.jvm.internal.o.g(rootView, "rootView");
            if (movieTitleSegmentE4 != null) {
                String strP0 = movieTitleSegmentE4.P0();
                kotlin.jvm.internal.o.f(strP0, "getTitle(...)");
                if (!(strP0.length() == 0)) {
                    return;
                }
            }
            if (zVar.f8234a == null) {
                View viewFindViewById = rootView.findViewById(R.id.q8r);
                if (viewFindViewById == null) {
                    zVar.f8234a = null;
                    return;
                }
                zVar.f8234a = new lo0.j(viewFindViewById);
                y4Var.invoke();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/MovieTitleTipManager", "tryAddMovieMovieTitleTip", "(Lcom/tencent/maas/moviecomposing/segments/MovieTitleSegment;Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/mj_publisher/finder/movie_composing/MovieTitleTipManager", "tryAddMovieMovieTitleTip", "(Lcom/tencent/maas/moviecomposing/segments/MovieTitleSegment;Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setOnClickListener(new ao0.x(z4Var));
                rootView.findViewById(R.id.q7t).setOnClickListener(new ao0.y(a5Var, zVar, movieTitleSegmentE4));
            }
        }
    }
}
