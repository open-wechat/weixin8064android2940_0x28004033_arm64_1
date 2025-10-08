package y62;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLocationView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rn implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ sn f431640d;

    public rn(sn snVar) {
        this.f431640d = snVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePostStrengthenController$initStrengthenPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveLocationView finderLiveLocationView = (FinderLiveLocationView) this.f431640d.F3(R.id.l0q);
        if (finderLiveLocationView != null) {
            finderLiveLocationView.performClick();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LivePostStrengthenController$initStrengthenPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
