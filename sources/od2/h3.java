package od2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i3 f318220d;

    public h3(i3 i3Var) {
        this.f318220d = i3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveFansInfoAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f318220d.getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveFansInfoAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
