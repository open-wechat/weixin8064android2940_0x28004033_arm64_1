package fo1;

import android.view.View;
import com.tencent.mm.plugin.choosemsgfile.logic.ui.v;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f232315d;

    public q(r rVar) {
        this.f232315d = rVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = (a) view.getTag();
        if (aVar == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        r rVar = this.f232315d;
        boolean z16 = !rVar.f232321h.isChecked();
        if (aVar.i()) {
            rVar.f232321h.setChecked(z16);
            v vVar = ((com.tencent.mm.plugin.choosemsgfile.logic.ui.a) aVar.f232273a).f90145g;
            if (vVar != null) {
                vVar.a(z16, aVar, rVar);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
