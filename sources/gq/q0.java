package gq;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class q0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f255254d;

    public q0(r0 r0Var) {
        this.f255254d = r0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/panel/adapter/PanelViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        r0 r0Var = this.f255254d;
        j0 j0Var = r0Var.f255255d;
        if (j0Var != null) {
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j0Var.b(view, context, r0Var.getAdapterPosition(), r0Var.f255256e);
        }
        ie0.a.i(true, this, "com/tencent/mm/emoji/panel/adapter/PanelViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
