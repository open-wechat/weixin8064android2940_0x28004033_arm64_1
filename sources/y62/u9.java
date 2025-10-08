package y62;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ aa f431898d;

    public u9(aa aaVar) {
        this.f431898d = aaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        cc2.p8 p8Var;
        cc2.l8 l8Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveAnchorHitPromptTipsController$checkTipsLocation$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        com.tencent.mm.plugin.finder.live.viewmodel.t5 t5Var = (com.tencent.mm.plugin.finder.live.viewmodel.t5) d05.z.f207384a.a((MMActivity) context).a(com.tencent.mm.plugin.finder.live.viewmodel.t5.class);
        if (t5Var != null && (p8Var = t5Var.f110961e) != null && (l8Var = p8Var.f22527g) != null) {
            l8Var.b();
        }
        aa aaVar = this.f431898d;
        kotlinx.coroutines.q2 q2Var = aaVar.f430216n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        d72.c0 c0Var = aaVar.f430215m;
        if (c0Var != null) {
            c0Var.c(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorHitPromptTipsController$checkTipsLocation$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
