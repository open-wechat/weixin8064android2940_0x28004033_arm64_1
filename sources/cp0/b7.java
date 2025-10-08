package cp0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f7 f204744d;

    public b7(f7 f7Var) {
        this.f204744d = f7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/VideoOriginVolumeAdjPanel$setupViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a onMuteIconClicked = this.f204744d.getOnMuteIconClicked();
        if (onMuteIconClicked != null) {
            onMuteIconClicked.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/VideoOriginVolumeAdjPanel$setupViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
