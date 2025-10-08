package rc2;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344243d;

    public l(f0 f0Var) {
        this.f344243d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView$blankView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f0.S(this.f344243d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView$blankView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
