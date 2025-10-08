package ub4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f371894d;

    public d0(g1 g1Var) {
        this.f371894d = g1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g1 g1Var = this.f371894d;
        g1Var.getContentLayout().setVisibility(0);
        g1Var.getEmptyLayout().setVisibility(4);
        di5.l startTransListener = g1Var.getStartTransListener();
        if (startTransListener != null) {
            startTransListener.invoke(0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
