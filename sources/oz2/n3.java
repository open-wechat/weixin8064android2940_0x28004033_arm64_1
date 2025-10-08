package oz2;

import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class n3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelSelectUI f323378d;

    public n3(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323378d = contactLabelSelectUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelSelectUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ContactLabelSelectUI.Y;
        this.f323378d.Q6(null);
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/ContactLabelSelectUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
