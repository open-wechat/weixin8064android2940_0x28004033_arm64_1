package rc2;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e1 f344244d;

    /* renamed from: e */
    public final /* synthetic */ jo1 f344245e;

    /* renamed from: f */
    public final /* synthetic */ boolean f344246f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f344247g;

    public l0(e1 e1Var, jo1 jo1Var, boolean z16, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f344244d = e1Var;
        this.f344245e = jo1Var;
        this.f344246f = z16;
        this.f344247g = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveOuterGiftWidget$checkAndShowGuide$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e1 e1Var = this.f344244d;
        e1Var.f344185p = true;
        ViewGroup viewGroup = e1Var.f344176d;
        viewGroup.postDelayed(new a1(viewGroup, e1Var, 1.0f), e1Var.f344189t);
        jo1 jo1Var = this.f344245e;
        e1.l(e1Var, jo1Var, 1, this.f344246f);
        e1.m(e1Var);
        this.f344247g.t();
        String string = jo1Var.getString(0);
        if (string == null) {
            string = "";
        }
        e1Var.p(25, string, -1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveOuterGiftWidget$checkAndShowGuide$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
