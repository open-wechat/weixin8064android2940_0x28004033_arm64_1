package oz2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import com.tencent.mm.plugin.label.ui.ContactLabelUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class y3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelUI f323486d;

    public y3(ContactLabelUI contactLabelUI) {
        this.f323486d = contactLabelUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ContactLabelUI contactLabelUI = this.f323486d;
        Intent intent = new Intent(contactLabelUI, (Class<?>) ContactLabelManagerUI.class);
        intent.putExtra("last_page_source_type", 1);
        intent.putExtra("key_label_click_source", 1);
        intent.putExtra("label_edit_mode", true);
        contactLabelUI.startActivityForResult(intent, 100);
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/ContactLabelUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
