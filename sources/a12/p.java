package a12;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.c5;
import com.tencent.mm.plugin.fav.ui.widget.FavSearchActionView;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavSearchActionView f489d;

    public p(FavSearchActionView favSearchActionView) {
        this.f489d = favSearchActionView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavSearchActionView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FavSearchActionView favSearchActionView = this.f489d;
        if (favSearchActionView.f95870i == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavSearchActionView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        favSearchActionView.f95866e.o();
        favSearchActionView.f95866e.g();
        ((LinkedList) favSearchActionView.f95869h).clear();
        ((LinkedList) favSearchActionView.f95868g).clear();
        ((c5) favSearchActionView.f95870i).a(favSearchActionView.f95867f, favSearchActionView.f95869h, favSearchActionView.f95868g, true);
        favSearchActionView.b();
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavSearchActionView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
