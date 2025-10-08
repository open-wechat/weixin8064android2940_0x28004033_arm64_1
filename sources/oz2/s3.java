package oz2;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.label.ui.ContactLabelUI;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class s3 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelUI f323436d;

    public s3(ContactLabelUI contactLabelUI) {
        this.f323436d = contactLabelUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        MMLabelPanel mMLabelPanel;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelUI$11", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ContactLabelUI contactLabelUI = this.f323436d;
        r2 r2Var = contactLabelUI.f134823v;
        if (r2Var == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/label/ui/ContactLabelUI$11", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        String item = r2Var.getItem(i16);
        if (!x8.K0(item) && (mMLabelPanel = contactLabelUI.f134815n) != null) {
            mMLabelPanel.g();
            contactLabelUI.f134815n.d(item, true);
            contactLabelUI.f134820s.s(item, true);
            contactLabelUI.G.add(item);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/ContactLabelUI$11", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
