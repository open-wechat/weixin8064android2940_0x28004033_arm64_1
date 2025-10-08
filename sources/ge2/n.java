package ge2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f237760d;

    /* renamed from: e */
    public final /* synthetic */ int f237761e;

    public n(o oVar, int i16) {
        this.f237760d = oVar;
        this.f237761e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f237760d;
        int i16 = oVar.f237763e;
        int i17 = this.f237761e;
        if (i16 != i17) {
            oVar.f237763e = i17;
            oVar.notifyDataSetChanged();
        }
        di5.l lVar = oVar.f237762d;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i17));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/adapters/FinderLiveTaskTimeAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
