package gq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.CaptionView;
import java.util.ArrayList;
import zp0.n0;

/* loaded from: classes6.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptionView f255304d;

    public d(CaptionView captionView) {
        this.f255304d = captionView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cq0.a aVar = this.f255304d.f65249r;
        if (aVar != null) {
            ((n0) aVar).b(false);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
