package a12;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.fav.ui.widget.FavTagEntrance;
import java.util.ArrayList;
import vz1.o1;

/* loaded from: classes3.dex */
public class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavTagEntrance f492d;

    public r(FavTagEntrance favTagEntrance) {
        this.f492d = favTagEntrance;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavTagEntrance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("key_fav_scene", 1);
        FavTagEntrance favTagEntrance = this.f492d;
        intent.putExtra("key_fav_item_id", favTagEntrance.f95872e);
        o1.C0(favTagEntrance.getContext(), ".ui.FavTagEditUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavTagEntrance$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
