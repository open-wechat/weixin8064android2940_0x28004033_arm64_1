package cm2;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fm2.d f25201d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f25202e;

    public p(fm2.d dVar, c75.s0 s0Var) {
        this.f25201d = dVar;
        this.f25202e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        String strK0 = this.f25201d.f231773d.K0();
        Context context = this.f25202e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Ye(strK0, context);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
