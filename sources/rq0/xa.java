package rq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class xa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f348502d;

    public xa(gb gbVar) {
        this.f348502d = gbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC$initTimelineToolbarListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b7 b7Var = (b7) this.f348502d.G3().A.getValue();
        int i16 = b7Var == null ? -1 : wa.f348463a[b7Var.ordinal()];
        if (i16 == 1) {
            gb gbVar = this.f348502d;
            d05.e.launchUI$default(gbVar, null, null, new ua(gbVar, null), 3, null);
        } else if (i16 == 2 || i16 == 3) {
            gb gbVar2 = this.f348502d;
            d05.e.launchUI$default(gbVar2, null, null, new va(gbVar2, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/uic/TimelineToolbarUIC$initTimelineToolbarListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
