package od2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v2 f318679d;

    /* renamed from: e */
    public final /* synthetic */ y2 f318680e;

    public x2(v2 v2Var, y2 y2Var) {
        this.f318679d = v2Var;
        this.f318680e = y2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        di5.l lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveDefinitionAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("item click:");
        v2 v2Var = this.f318679d;
        sb6.append(v2Var);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDefinitionAdapter", sb6.toString(), null);
        if (!v2Var.f318634d && (lVar = this.f318680e.f318713e) != null) {
            lVar.invoke(v2Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveDefinitionAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
