package n10;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f308150d;

    public y(i0 i0Var) {
        this.f308150d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/forward/uic/ForwardMsgPreviewKeyboardUIC$onCreate$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f308150d;
        int i16 = i0Var.f308129t;
        if (i16 == 0 || i16 == 1) {
            i0Var.J3(2);
        } else if (i16 == 2) {
            i0Var.J3(1);
        }
        ie0.a.h(this, "com/tencent/mm/feature/forward/uic/ForwardMsgPreviewKeyboardUIC$onCreate$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
