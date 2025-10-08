package rg2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v f345814d;

    /* renamed from: e */
    public final /* synthetic */ int f345815e;

    public t(v vVar, int i16) {
        this.f345814d = vVar;
        this.f345815e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$renderTagView$startShow$renderDefault$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f345814d;
        vVar.C3(this.f345815e, vVar.getContext(), null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$renderTagView$startShow$renderDefault$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
