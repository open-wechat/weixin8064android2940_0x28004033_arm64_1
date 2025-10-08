package rg2;

import android.view.View;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveSquareNewEntranceUI f345695d;

    public f(FinderLiveSquareNewEntranceUI finderLiveSquareNewEntranceUI) {
        this.f345695d = finderLiveSquareNewEntranceUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/FinderLiveSquareNewEntranceUI$initActionBar$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f345695d.onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/FinderLiveSquareNewEntranceUI$initActionBar$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
