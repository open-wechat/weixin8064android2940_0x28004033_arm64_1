package oz2;

import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m3 implements View.OnClickListener {
    public m3(ContactLabelSelectUI contactLabelSelectUI) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelSelectUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
