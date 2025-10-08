package oz2;

import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class v2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelSelectUI f323453d;

    public v2(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323453d = contactLabelSelectUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelSelectUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tz2.v vVar = this.f323453d.C;
        if (vVar != null) {
            vVar.w();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
