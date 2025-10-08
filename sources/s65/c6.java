package s65;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class c6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f6 f352376d;

    public c6(f6 f6Var) {
        this.f352376d = f6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/VideoCoverDrawingView$getTextEditView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f6 f6Var = this.f352376d;
        f6Var.getTextEditView().clearFocus();
        if (f6Var.getTextEditView().getVisibility() == 0) {
            ((qq4.n) f6Var.getPresenter()).n();
            if (f6Var.getContext() instanceof MMActivity) {
                Context context = f6Var.getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((MMActivity) context).hideVKB();
            }
        } else {
            vj.m6 m6Var = ((qq4.n) f6Var.getPresenter()).f339133e;
            if (m6Var != null) {
                m6Var.g5();
            }
        }
        ie0.a.h(this, "com/tencent/mm/view/VideoCoverDrawingView$getTextEditView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
