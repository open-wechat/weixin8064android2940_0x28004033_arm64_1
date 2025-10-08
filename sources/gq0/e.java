package gq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.CaptionView;
import ho0.o0;
import java.util.ArrayList;
import js0.m7;
import js0.s4;
import zp0.n0;
import zp0.v0;

/* loaded from: classes6.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptionView f255305d;

    public e(CaptionView captionView) {
        this.f255305d = captionView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cq0.a aVar = this.f255305d.f65249r;
        if (aVar != null) {
            v0 v0Var = ((n0) aVar).f446611a;
            m7 m7Var = (m7) v0Var.E3().O3();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new s4(m7Var, null), 3, null);
            ((o0) ((oh5.n) v0Var.M).getValue()).c();
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
