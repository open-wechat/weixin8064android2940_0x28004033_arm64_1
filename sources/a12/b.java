package a12;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.FavCleanUI;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes13.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f437d;

    public b(d dVar) {
        this.f437d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavCleanFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c cVar = this.f437d.f443f;
        if (cVar == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavCleanFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.plugin.fav.ui.z0 z0Var = (com.tencent.mm.plugin.fav.ui.z0) cVar;
        FavCleanUI favCleanUI = z0Var.f95958a;
        e1.t(favCleanUI.getContext(), favCleanUI.getString(R.string.c9j), "", new com.tencent.mm.plugin.fav.ui.y0(z0Var), null);
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavCleanFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
