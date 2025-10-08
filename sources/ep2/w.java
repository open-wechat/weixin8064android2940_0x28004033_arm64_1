package ep2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a0 f223006d;

    public w(a0 a0Var) {
        this.f223006d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a0 a0Var = this.f223006d;
        View.OnClickListener onClickListener = a0Var.f222947k;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        a0Var.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
