package oz2;

import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class t1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelManagerUI f323440d;

    public t1(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323440d = contactLabelManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelManagerUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tz2.v vVar = this.f323440d.B;
        if (vVar != null) {
            vVar.w();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
