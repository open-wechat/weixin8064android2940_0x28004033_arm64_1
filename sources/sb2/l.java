package sb2;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import qb2.d4;
import wq4.cu2;

/* loaded from: classes3.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ cu2 f354510d;

    /* renamed from: e */
    public final /* synthetic */ Context f354511e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f354512f;

    public l(cu2 cu2Var, Context context, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        this.f354510d = cu2Var;
        this.f354511e = context;
        this.f354512f = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemAskProduct$getProductTipsView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        uk2.b2 b2Var = uk2.b2.f373613a;
        cu2 productInfo = this.f354510d;
        kotlin.jvm.internal.o.f(productInfo, "$productInfo");
        j11.w0 w0VarC = b2Var.c(productInfo, 1205, null, "", null, true);
        d4 d4Var = d4.f334257a;
        Context context = this.f354511e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f354512f;
        d4Var.o(context, k0Var.getBuContext(), w0VarC, k0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemAskProduct$getProductTipsView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
