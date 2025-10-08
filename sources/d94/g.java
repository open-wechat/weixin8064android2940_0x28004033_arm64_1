package d94;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.ting.view.TingAddToListenEducationDialog;
import gf5.vc0;
import java.util.ArrayList;
import pa0.q1;
import rd5.t0;
import rd5.u0;
import vj.d8;

/* loaded from: classes6.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TingAddToListenEducationDialog f209277d;

    public g(TingAddToListenEducationDialog tingAddToListenEducationDialog) {
        this.f209277d = tingAddToListenEducationDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/view/TingAddToListenEducationDialog$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d8 d8Var = (d8) n0.c(d8.class);
        TingAddToListenEducationDialog tingAddToListenEducationDialog = this.f209277d;
        Context context = tingAddToListenEducationDialog.f164850r;
        if (context == null) {
            context = tingAddToListenEducationDialog.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
        }
        ((q1) d8Var).fa(context, vc0.TingScene_ListenLaterNewUserGuideJump);
        u0 u0Var = t0.f344539d;
        f fVar = new f(this.f209277d);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(fVar, 500L, false);
        ie0.a.h(this, "com/tencent/mm/plugin/ting/view/TingAddToListenEducationDialog$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
