package k55;

import android.view.View;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f286419d;

    public b0(k0 k0Var) {
        this.f286419d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/edittext/SelectableEditTextHelper$init$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f286419d;
        if (k0Var.f286490z) {
            kk.c("SelectableEditTextHelper", "onClick", new Object[0]);
            k0Var.i(true);
        }
        View.OnClickListener onClickListener = k0Var.f286482r;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/edittext/SelectableEditTextHelper$init$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
