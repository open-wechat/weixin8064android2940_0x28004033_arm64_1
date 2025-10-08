package ip0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f271801d;

    public e(g gVar) {
        this.f271801d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/subpanels/color/ColorAdjPanel$setupViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a onApplyToAllButtonClicked = this.f271801d.getOnApplyToAllButtonClicked();
        if (onApplyToAllButtonClicked != null) {
            onApplyToAllButtonClicked.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/subpanels/color/ColorAdjPanel$setupViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
