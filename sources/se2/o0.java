package se2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f355083d;

    public o0(v0 v0Var) {
        this.f355083d = v0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardDoneWidget$initDoneDetailView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v0 v0Var = this.f355083d;
        v0Var.f355132a.x1(1);
        v0Var.f355132a.y1(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardDoneWidget$initDoneDetailView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
