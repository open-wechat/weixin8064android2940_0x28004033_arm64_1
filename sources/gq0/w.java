package gq0;

import android.view.View;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetTitleView;
import java.util.ArrayList;
import zp0.n0;
import zp0.v0;

/* loaded from: classes6.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SetTitleView f255350d;

    public w(SetTitleView setTitleView) {
        this.f255350d = setTitleView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetTitleView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cq0.e eVar = this.f255350d.f65255d;
        if (eVar != null) {
            kotlin.jvm.internal.o.d(view);
            v0 v0Var = ((n0) eVar).f446611a;
            MovieTitleSegment movieTitleSegmentE4 = v0Var.L3().e4();
            if (movieTitleSegmentE4 != null) {
                v0.g4(v0Var, movieTitleSegmentE4);
                v0.h4(v0Var);
            }
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetTitleView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
