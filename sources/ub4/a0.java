package ub4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g1 f371871d;

    public a0(g1 g1Var) {
        this.f371871d = g1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g1.h(this.f371871d, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
