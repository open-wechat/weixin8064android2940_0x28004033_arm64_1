package rc2;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class k0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f344238d;

    /* renamed from: e */
    public final /* synthetic */ e1 f344239e;

    /* renamed from: f */
    public final /* synthetic */ jo1 f344240f;

    public k0(com.tencent.mm.ui.widget.dialog.i1 i1Var, e1 e1Var, jo1 jo1Var) {
        this.f344238d = i1Var;
        this.f344239e = e1Var;
        this.f344240f = jo1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveOuterGiftWidget$checkAndShowGuide$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f344238d.t();
        e1 e1Var = this.f344239e;
        ViewGroup viewGroup = e1Var.f344176d;
        viewGroup.postDelayed(new a1(viewGroup, e1Var, 1.0f), 0L);
        String string = this.f344240f.getString(0);
        if (string == null) {
            string = "";
        }
        e1Var.p(24, string, -1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveOuterGiftWidget$checkAndShowGuide$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
