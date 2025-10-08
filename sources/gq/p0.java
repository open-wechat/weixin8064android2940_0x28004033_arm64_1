package gq;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f255252d;

    public p0(r0 r0Var) {
        this.f255252d = r0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/panel/adapter/PanelViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r0 r0Var = this.f255252d;
        j0 j0Var = r0Var.f255255d;
        if (j0Var != null) {
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j0Var.a(view, context, r0Var.getAdapterPosition(), r0Var.f255256e);
        }
        ie0.a.h(this, "com/tencent/mm/emoji/panel/adapter/PanelViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
