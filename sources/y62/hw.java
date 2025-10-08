package y62;

import android.view.View;
import java.util.ArrayList;
import wq4.ye4;

/* loaded from: classes3.dex */
public final class hw implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rw f430862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ye4 f430863e;

    public hw(rw rwVar, ye4 ye4Var) {
        this.f430862d = rwVar;
        this.f430863e = ye4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/ShareDiscountBubbleController$onMoneyOffInfoUpdated$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f430862d.R3(this.f430863e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/ShareDiscountBubbleController$onMoneyOffInfoUpdated$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
