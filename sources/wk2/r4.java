package wk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import dz0.pa;
import java.util.ArrayList;
import wq4.f14;

/* loaded from: classes3.dex */
public final class r4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u5 f393059d;

    /* renamed from: e */
    public final /* synthetic */ FinderJumpInfo f393060e;

    public r4(u5 u5Var, FinderJumpInfo finderJumpInfo) {
        this.f393059d = u5Var;
        this.f393060e = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkScoreInfoV2$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j11.w0 w0Var = new j11.w0();
        w0Var.H = h21.f3.TRANSPARENT;
        h21.e3 e3Var = h21.e3.DISABLED;
        w0Var.R = e3Var;
        w0Var.S = e3Var;
        pa paVar = (pa) bv4.n0.c(pa.class);
        Context context = this.f393059d.f393096e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f14 f14Var = new f14();
        Boolean bool = Boolean.TRUE;
        f14Var.set(7, bool);
        f14Var.set(5, bool);
        f14Var.set(1, this.f393060e);
        ((dz0.d2) paVar).fa(context, f14Var, w0Var, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkScoreInfoV2$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
