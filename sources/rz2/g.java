package rz2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.searchLabel.LabelSearchUI;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LabelSearchUI f351166d;

    public g(LabelSearchUI labelSearchUI) {
        this.f351166d = labelSearchUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LabelSearchUI labelSearchUI = this.f351166d;
        if (labelSearchUI.f134902m) {
            labelSearchUI.f134902m = false;
            labelSearchUI.f134903n.setText(labelSearchUI.getResources().getString(R.string.wm));
            labelSearchUI.f134909t.setVisibility(8);
            c cVar = labelSearchUI.f134904o;
            cVar.f351158q = true;
            cVar.f351154m = 0;
            List list = cVar.f351149e;
            if (list != null) {
                ((LinkedList) list).clear();
            }
            cVar.notifyDataSetChanged();
        } else {
            labelSearchUI.f134902m = true;
            labelSearchUI.f134903n.setText(labelSearchUI.getResources().getString(R.string.g95));
            labelSearchUI.f134909t.setVisibility(0);
            List list2 = labelSearchUI.f134904o.f351149e;
            if (list2 == null || ((LinkedList) list2).size() == 0) {
                labelSearchUI.f134909t.setText(labelSearchUI.getString(R.string.sk));
            } else {
                labelSearchUI.f134909t.setText(labelSearchUI.getString(R.string.sk) + "(" + ((LinkedList) labelSearchUI.f134904o.f351149e).size() + ")");
            }
            c cVar2 = labelSearchUI.f134904o;
            cVar2.f351158q = false;
            cVar2.f351154m = 1;
            List list3 = cVar2.f351149e;
            if (list3 != null) {
                ((LinkedList) list3).clear();
            }
            cVar2.notifyDataSetChanged();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/searchLabel/LabelSearchUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
