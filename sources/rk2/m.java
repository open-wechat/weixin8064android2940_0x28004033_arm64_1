package rk2;

import android.view.View;
import com.tencent.mm.plugin.finder.search.ui.FinderSearchBaseUI;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSearchBaseUI f346764d;

    public m(FinderSearchBaseUI finderSearchBaseUI) {
        this.f346764d = finderSearchBaseUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI$initSearchView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f346764d.onClickBackBtn(view);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI$initSearchView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
