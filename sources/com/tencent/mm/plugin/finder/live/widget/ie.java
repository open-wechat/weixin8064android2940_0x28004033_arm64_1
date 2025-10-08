package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ie implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ re f112087d;

    public ie(re reVar) {
        this.f112087d = reVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel$initContentView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        re reVar = this.f112087d;
        reVar.getClass();
        boolean zL = rg0.j1.u().l();
        Context context = reVar.f111732d;
        if (zL) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.d((MMActivity) context, 20010, 1, 28, null);
        } else {
            tw4.u7.l(context);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel$initContentView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
