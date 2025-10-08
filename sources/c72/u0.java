package c72;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y0 f20165d;

    public u0(y0 y0Var) {
        this.f20165d = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerMaasWidget$showMaasTextInput$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y0 y0Var = this.f20165d;
        y0Var.c(y0Var.f20198f);
        ld2.u.p(y0Var.f20193a, null, null, new t0(y0Var, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerMaasWidget$showMaasTextInput$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
