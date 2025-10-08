package ck1;

import android.view.View;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class s implements View.OnClickListener {
    public s(BrandServiceIndexUI brandServiceIndexUI) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/BrandServiceIndexUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/BrandServiceIndexUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
