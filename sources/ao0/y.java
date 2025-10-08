package ao0;

import android.view.View;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f8231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f8232e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MovieTitleSegment f8233f;

    public y(di5.a aVar, z zVar, MovieTitleSegment movieTitleSegment) {
        this.f8231d = aVar;
        this.f8232e = zVar;
        this.f8233f = movieTitleSegment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/MovieTitleTipManager$tryAddMovieMovieTitleTip$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f8231d.invoke();
        this.f8232e.a(true, this.f8233f);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/MovieTitleTipManager$tryAddMovieMovieTitleTip$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
