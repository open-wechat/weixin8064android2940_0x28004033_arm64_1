package uk2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f373866e;

    public v0(h1 h1Var, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f373865d = h1Var;
        this.f373866e = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal$showAddPreviousFailDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f373865d.d();
        this.f373866e.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListInternal$showAddPreviousFailDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
