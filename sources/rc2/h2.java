package rc2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import y62.xu;

/* loaded from: classes.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f344209d;

    public h2(j2 j2Var) {
        this.f344209d = j2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveShareBtnWidget$mount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e72.s sVar = e72.d0.f219520z;
        j2 j2Var = this.f344209d;
        sVar.a(2, j2.k(j2Var));
        xu xuVar = (xu) j2Var.f344229e.T0(xu.class);
        if (xuVar != null) {
            xuVar.Q3();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveShareBtnWidget$mount$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
