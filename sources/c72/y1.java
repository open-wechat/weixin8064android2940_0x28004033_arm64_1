package c72;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class y1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b2 f20204d;

    public y1(b2 b2Var) {
        this.f20204d = b2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerTextOptionWidget$show$2$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b2 b2Var = this.f20204d;
        b2Var.f("custom_close", true);
        b2Var.f19999a.T3().c("custom_close", null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerTextOptionWidget$show$2$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
