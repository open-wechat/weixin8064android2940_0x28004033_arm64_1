package aa4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f2098d;

    public i(k kVar) {
        this.f2098d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/widget/HaokanPopupWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = this.f2098d;
        kVar.f2103e.a(kVar.f2102d);
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/widget/HaokanPopupWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
