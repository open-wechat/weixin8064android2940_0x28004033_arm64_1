package wc2;

import android.view.View;
import java.util.ArrayList;
import md2.t4;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f390459d;

    public d(g gVar) {
        this.f390459d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveCloseRestrictConsumePanel$initContentView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        uc2.s sVar = uc2.s.f372115a;
        t4 t4Var = t4.f304212p;
        g gVar = this.f390459d;
        sVar.a(t4Var, gVar.f390485v);
        gVar.f390474h.a0(new uc2.a(2, gVar.f390483t, gVar.f390484u, new e(gVar)));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveCloseRestrictConsumePanel$initContentView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
