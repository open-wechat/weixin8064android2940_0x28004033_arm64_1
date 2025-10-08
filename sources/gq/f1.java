package gq;

import android.content.Context;
import android.view.View;
import com.tencent.mm.feature.emoji.api.s5;
import java.util.ArrayList;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class f1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f255199d;

    public f1(i1 i1Var) {
        this.f255199d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/panel/adapter/TitlePanelViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1 i1Var = this.f255199d;
        j0 j0Var = i1Var.f255255d;
        if (j0Var != null) {
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j0Var.a(view, context, i1Var.getAdapterPosition(), i1Var.f255256e);
        }
        s5 s5Var = (s5) bv4.n0.c(s5.class);
        zv4 zv4Var = i1Var.f255222s;
        ((com.tencent.mm.feature.emoji.b0) s5Var).Ba(zv4Var != null ? zv4Var.f416409d : 0);
        ie0.a.h(this, "com/tencent/mm/emoji/panel/adapter/TitlePanelViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
