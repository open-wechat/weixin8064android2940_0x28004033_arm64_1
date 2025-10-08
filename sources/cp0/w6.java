package cp0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class w6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a7 f205095d;

    public w6(a7 a7Var) {
        this.f205095d = a7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/SpeedEditingPanel$setupViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a onApplyToAllButtonClicked = this.f205095d.getOnApplyToAllButtonClicked();
        if (onApplyToAllButtonClicked != null) {
            onApplyToAllButtonClicked.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/SpeedEditingPanel$setupViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
