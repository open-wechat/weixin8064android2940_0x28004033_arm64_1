package od2;

import android.view.View;
import java.util.ArrayList;
import qb2.ee;

/* loaded from: classes3.dex */
public final class x8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y8 f318699d;

    /* renamed from: e */
    public final /* synthetic */ ee f318700e;

    public x8(y8 y8Var, ee eeVar) {
        this.f318699d = y8Var;
        this.f318700e = eeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveVisitorSingSongListAdapter$onBindSingSongHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f318699d.f318742i;
        if (lVar != null) {
            lVar.invoke(this.f318700e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveVisitorSingSongListAdapter$onBindSingSongHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
