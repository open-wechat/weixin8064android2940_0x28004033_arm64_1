package ep0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f222637d;

    public y(g0 g0Var) {
        this.f222637d = g0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/crop/CropMaterialPanelUIC$onPanelAttached$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f222637d.r4();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/crop/CropMaterialPanelUIC$onPanelAttached$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
