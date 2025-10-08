package te2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class q2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r2 f364045d;

    /* renamed from: e */
    public final /* synthetic */ b f364046e;

    /* renamed from: f */
    public final /* synthetic */ int f364047f;

    public q2(r2 r2Var, b bVar, int i16) {
        this.f364045d = r2Var;
        this.f364046e = bVar;
        this.f364047f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryPrizeSourceAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f364045d.f364054e;
        if (pVar != null) {
            pVar.invoke(this.f364046e, Integer.valueOf(this.f364047f));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryPrizeSourceAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
