package od2;

import android.view.View;
import java.util.ArrayList;
import qb2.ee;

/* loaded from: classes3.dex */
public final class i1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j1 f318250d;

    /* renamed from: e */
    public final /* synthetic */ h1 f318251e;

    /* renamed from: f */
    public final /* synthetic */ int f318252f;

    /* renamed from: g */
    public final /* synthetic */ ee f318253g;

    public i1(j1 j1Var, h1 h1Var, int i16, ee eeVar) {
        this.f318250d = j1Var;
        this.f318251e = h1Var;
        this.f318252f = i16;
        this.f318253g = eeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongEditAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j1 j1Var = this.f318250d;
        j1Var.getClass();
        ee eeVar = this.f318253g;
        boolean z16 = !eeVar.f334314d;
        eeVar.f334314d = z16;
        h1 h1Var = this.f318251e;
        h1Var.f318213d.setChecked(z16);
        di5.q qVar = j1Var.f318286h;
        if (qVar != null) {
            View itemView = h1Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            qVar.invoke(itemView, Integer.valueOf(this.f318252f), eeVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongEditAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
