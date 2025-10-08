package qz2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f341213d;

    public l(o oVar) {
        this.f341213d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/label/MyLabelPanel$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f341213d;
        Intent intent = new Intent(oVar.getActivity(), (Class<?>) ContactLabelManagerUI.class);
        intent.putExtra("last_page_source_type", 1);
        intent.putExtra("key_label_click_source", 1);
        intent.putExtra("label_edit_mode", true);
        oVar.getActivity().startActivityForResult(intent, 100);
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/label/MyLabelPanel$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
