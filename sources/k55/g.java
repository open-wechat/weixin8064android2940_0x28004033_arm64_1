package k55;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f286455d;

    public g(i iVar) {
        this.f286455d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/edittext/MyRecycleViewAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view != null || (view.getTag() instanceof t)) {
            t tVar = (t) view.getTag();
            i iVar = this.f286455d;
            iVar.f286461f.a(view, tVar, !TextUtils.isEmpty(iVar.f286460e.f286522c) ? iVar.f286460e.f286522c : "");
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/edittext/MyRecycleViewAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
