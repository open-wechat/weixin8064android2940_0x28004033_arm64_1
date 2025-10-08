package y62;

import android.view.View;
import java.util.ArrayList;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class sq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f431728d;

    public sq(er erVar) {
        this.f431728d = erVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        wf1 wf1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$showFestivalSnsHalf$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        er erVar = this.f431728d;
        com.tencent.mm.plugin.finder.view.w2 w2Var = erVar.R;
        if (w2Var != null) {
            w2Var.h();
        }
        er.Q3(erVar, 2);
        c75.c cVar = erVar.f430562r;
        String string = null;
        qb2.h hVar = cVar instanceof qb2.h ? (qb2.h) cVar : null;
        if (hVar != null && (wf1Var = hVar.f334419h) != null) {
            string = wf1Var.getString(0);
        }
        erVar.g4(erVar.X3(string, 7));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$showFestivalSnsHalf$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
