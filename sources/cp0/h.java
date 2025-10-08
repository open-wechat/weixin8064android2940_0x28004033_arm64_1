package cp0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f204822d;

    public h(j jVar) {
        this.f204822d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/ClipPanel$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.a onEditOperationClickListener = this.f204822d.getOnEditOperationClickListener();
        if (onEditOperationClickListener != null) {
            onEditOperationClickListener.a(qo0.a.f338319r);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/ClipPanel$initViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
