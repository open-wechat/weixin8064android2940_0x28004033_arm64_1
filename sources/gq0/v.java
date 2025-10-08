package gq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetTitleView;
import java.util.ArrayList;
import zp0.n0;
import zp0.v0;

/* loaded from: classes6.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SetTitleView f255349d;

    public v(SetTitleView setTitleView) {
        this.f255349d = setTitleView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetTitleView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cq0.e eVar = this.f255349d.f65255d;
        if (eVar != null) {
            v0 v0Var = ((n0) eVar).f446611a;
            v0.r4(v0Var, null, null, 3, null);
            v0.j4(v0Var);
            v0.h4(v0Var);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetTitleView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
