package w02;

import android.view.View;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import vz1.d2;
import vz1.o1;

/* loaded from: classes7.dex */
public class e implements View.OnClickListener {
    public e(c cVar) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/listitem/FavBaseListItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof d2) {
            o1.u0((d2) view.getTag(), true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavBaseListItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
