package aa4;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f2075d;

    /* renamed from: e */
    public final /* synthetic */ h f2076e;

    public c(h hVar, g gVar) {
        this.f2076e = hVar;
        this.f2075d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f2076e;
        if (((HashSet) hVar.f2091e).isEmpty()) {
            ((HashSet) hVar.f2091e).add(hVar.f2097n);
        }
        this.f2075d.a(hVar.f2091e);
        hVar.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/widget/FeedbackPopupWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
