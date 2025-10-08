package tj2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f364967d;

    public a(b bVar) {
        this.f364967d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/question/QAPostActionBarUIC$showCustomActionBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f364967d.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/question/QAPostActionBarUIC$showCustomActionBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
