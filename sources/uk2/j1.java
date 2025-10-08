package uk2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s1 f373766d;

    public j1(s1 s1Var) {
        this.f373766d = s1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f373766d.b(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
