package xp4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class e2 implements View.OnClickListener {
    public e2(j2 j2Var) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/applet/ContactListRow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/applet/ContactListRow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
