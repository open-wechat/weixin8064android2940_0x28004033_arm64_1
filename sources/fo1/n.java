package fo1;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.choosemsgfile.logic.ui.v;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f232301d;

    public n(o oVar) {
        this.f232301d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = (a) view.getTag();
        if (aVar == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        o oVar = this.f232301d;
        boolean z16 = !oVar.f232311o.isChecked();
        if (aVar.i()) {
            oVar.f232311o.setChecked(z16);
            v vVar = ((com.tencent.mm.plugin.choosemsgfile.logic.ui.a) aVar.f232273a).f90145g;
            if (vVar != null) {
                vVar.a(z16, aVar, oVar);
            }
            ImageView imageView = oVar.f232310n;
            if (z16) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderGrid$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
