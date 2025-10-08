package a12;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.fav.ui.widget.FavCapacityPanel;
import java.util.ArrayList;
import vz1.o1;

/* loaded from: classes10.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavCapacityPanel f435d;

    public a(FavCapacityPanel favCapacityPanel) {
        this.f435d = favCapacityPanel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavCapacityPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        FavCapacityPanel favCapacityPanel = this.f435d;
        if (favCapacityPanel.f95861g == 0) {
            intent.putExtra("key_enter_fav_cleanui_from", 1);
        } else {
            intent.putExtra("key_enter_fav_cleanui_from", 2);
        }
        o1.C0(favCapacityPanel.getContext(), ".ui.FavCleanUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavCapacityPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
