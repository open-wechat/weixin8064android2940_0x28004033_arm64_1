package oz2;

import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class x2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelSelectUI f323474d;

    public x2(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323474d = contactLabelSelectUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelSelectUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f323474d.C.w();
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
