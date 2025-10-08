package tm1;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fm1.k f365757d;

    public b(c cVar, fm1.k kVar) {
        this.f365757d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/view/CardAcceptView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zIsChecked = ((CheckBox) view).isChecked();
        fm1.k kVar = this.f365757d;
        if (zIsChecked) {
            kVar.b().f254383w = true;
        } else {
            kVar.b().f254383w = false;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardAcceptView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
